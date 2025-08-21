package com.swifttech.communication.service.impl;

import com.swifttech.communication.communication.MasterServiceCommunication;
import com.swifttech.communication.entity.SMSRouteEntity;
import com.swifttech.communication.mapper.SMSRouteMapper;
import com.swifttech.communication.payload.request.ChangeStatusRequest;
import com.swifttech.communication.payload.request.OrderRequest;
import com.swifttech.communication.payload.request.SMSRouteRequest;
import com.swifttech.communication.payload.response.MasterCategoryItemResponse;
import com.swifttech.communication.payload.response.SMSProvidersResponse;
import com.swifttech.communication.repository.SMSRouteRepository;
import com.swifttech.communication.service.SMSRouteService;
import com.swifttech.core.exception.RemitException;
import com.swifttech.core.model.RemitResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Service;

import java.lang.reflect.Type;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author manohar.bhattarai on 5/5/2024
 */
@Slf4j
@AllArgsConstructor
@Service
public class SMSRouteServiceImpl implements SMSRouteService {

    private final SMSRouteRepository smsRouteRepository;
    private final MasterServiceCommunication masterServiceCommunication;

    @Override
    public void createSMSRoute(SMSRouteRequest smsRouteRequest) {
        SMSRouteEntity smsRoute = SMSRouteMapper.INSTANCE.toEntity(smsRouteRequest);
        if (smsRouteRepository.findBySmsProvider(smsRouteRequest.getSmsProvider().getItemId()) != null) {
            throw new RemitException("SMS003");
        }
        masterServiceCommunication.getCategoryItemListByCategoryItemIds(smsRouteRequest.getSmsProvider());
        smsRouteRepository.save(smsRoute);
    }

    @Override
    public void updateSMSRouteOrder(List<OrderRequest> request) {
        List<SMSRouteEntity> smsRouteList = new ArrayList<>();
        for (OrderRequest order : request) {
            SMSRouteEntity smsRouteEntity = smsRouteRepository.findById(order.getSmsRouteId())
                    .orElseThrow(() -> new RemitException("SMS001"));
            smsRouteEntity.setPriority(order.getPriority());
            smsRouteList.add(smsRouteEntity);
        }
        smsRouteRepository.saveAll(smsRouteList);
    }

    @Override
    public List<SMSProvidersResponse> getAllSMSRoutes() {
        List<SMSRouteEntity> smsRouteList = smsRouteRepository.findAll();
        List<UUID> itemId = new ArrayList<>();
        for (SMSRouteEntity smsRoute : smsRouteList) {
            itemId.add(smsRoute.getSmsProvider());
        }
        RemitResponse providerResponse = masterServiceCommunication.getItemDetailByIds(itemId);
        Type listType = new TypeToken<List<MasterCategoryItemResponse>>() {
        }.getType();
        List<MasterCategoryItemResponse> itemResponse = new ModelMapper().map(providerResponse.getData(), listType);
        Map<UUID, MasterCategoryItemResponse> data = itemResponse.stream()
                .collect(Collectors.toMap(MasterCategoryItemResponse::getId, Function.identity()));
        return smsRouteList.stream().map(m -> {
            SMSProvidersResponse response = new ModelMapper().map(m, SMSProvidersResponse.class);
            response.setSmsProvider(data.get(m.getSmsProvider()));
            return response;
        }).sorted(Comparator.comparing(SMSProvidersResponse::getPriority)).toList();

    }


    @Override
    public void changeStatus(ChangeStatusRequest request) {
        SMSRouteEntity smsRouteEntity = smsRouteRepository.findById(request.getId())
                .orElseThrow(() -> new RemitException("COMM003"));
        smsRouteEntity.setStatus(request.getStatus());
        smsRouteRepository.save(smsRouteEntity);
    }

}
