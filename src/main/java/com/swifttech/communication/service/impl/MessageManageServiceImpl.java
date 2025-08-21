package com.swifttech.communication.service.impl;

/*
 * @Created At 14/06/2024
 * @Author binod.nakhan
 */

import com.swifttech.communication.communication.CustomerCommunication;
import com.swifttech.communication.communication.MasterServiceCommunication;
import com.swifttech.communication.entity.MessageManageEntity;
import com.swifttech.communication.enums.*;
import com.swifttech.communication.mapper.MessageManageMapper;
import com.swifttech.communication.payload.request.*;
import com.swifttech.communication.payload.response.*;
import com.swifttech.communication.record.SmsRecord;
import com.swifttech.communication.repository.MessageManageRepository;
import com.swifttech.communication.service.MessageManageService;
import com.swifttech.communication.service.SmsService;
import com.swifttech.communication.specification.MessageManageSpecification;
import com.swifttech.communication.util.Helper;
import com.swifttech.core.exception.RemitException;
import com.swifttech.core.model.RemitResponse;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class MessageManageServiceImpl implements MessageManageService {

    private final MasterServiceCommunication masterServiceCommunication;
    private final CustomerCommunication customerCommunication;
    private final MessageManageRepository messageManageRepository;
    private final SmsService smsService;
    private final Helper helper;

    @Override
    public void createMessageManage(MessageManageRequest request) throws IOException, ClassNotFoundException {
        MessageManageEntity messageManage = MessageManageMapper.INSTANCE.toEntity(request);
        RemitResponse customerResponse;
        Type listType = new TypeToken<List<String>>() {
        }.getType();
        if (request.getCustomerType() != null && request.getCustomerType().equals(CustomerTypeEnum.SPECIFIED_CUSTOMER) && request.getMode().equals(ChannelMode.BROADCAST)) {
            RemitResponse countryResponse = masterServiceCommunication.countryDetail(request.getCustomerDetail().getCountry());
            RemitResponse genderResponse = masterServiceCommunication.getGender(request.getCustomerDetail().getGender());
            if (countryResponse.isSuccess() && genderResponse.isSuccess()) {
                SpecificCustomerDetail customerDetail = SpecificCustomerDetail.builder()
                        .country(request.getCustomerDetail().getCountry())
                        .platform(request.getCustomerDetail().getPlatform())
                        .gender(request.getCustomerDetail().getGender())
                        .build();
                messageManage.setCustomerDetail(customerDetail);
            }
            SpecifiedCustomerRequest specifiedCustomerRequest = SpecifiedCustomerRequest.builder()
                    .genders(List.of(request.getCustomerDetail().getGender().getItemId()))
                    .nationalities(List.of(request.getCustomerDetail().getCountry()))
                    .build();
            customerResponse = customerCommunication.getSpecifiedCustomer(specifiedCustomerRequest);
            if (customerResponse.getData() == null) {
                throw new RemitException(ErrorCodeEnum.CUS001.name());
            }

        } else if (request.getCustomerType() != null && request.getCustomerType().equals(CustomerTypeEnum.ALL_CUSTOMER) && request.getMode().equals(ChannelMode.BROADCAST)) {
            customerResponse = customerCommunication.getAllCustomer();
            if (customerResponse.getData() == null) {
                throw new RemitException(ErrorCodeEnum.CUS001.name());
            }
        } else {
            customerResponse = customerCommunication.getMobileNumbersFromCodes(request.getCustomer());
            if (customerResponse.getData() == null) {
                throw new RemitException(ErrorCodeEnum.CUS001.name());
            }
        }
        List<String> mobile = new ModelMapper().map(customerResponse.getData(), listType);
        messageManage.setMobile(mobile);
        messageManageRepository.save(messageManage);

        if (!messageManage.isSchedule() && messageManage.getStatus().equals(StatusEnum.ACTIVE)) {
            SmsRecord smsRecord = new SmsRecord(messageManage.getMessage());
            SmsResponse smsResponse = smsService.sendBulkSMS(mobile, smsRecord);
            if (smsResponse.getResponseCode() != null && smsResponse.getResponseCode() == 100) {
                messageManage.setStatus(StatusEnum.DELIVER);
                messageManageRepository.save(messageManage);
            }
        }


    }

    @Override
    public void updateMessageManage(MessageManageRequest request) {
        MessageManageEntity messageManage = messageManageRepository.findById(request.getMessageId()).orElseThrow(() -> new RemitException(ErrorCodeEnum.MM001.name()));
        messageManage = MessageManageMapper.INSTANCE.toEntity(request, messageManage);
        RemitResponse customerResponse;
        Type listType = new TypeToken<List<String>>() {
        }.getType();
        if (request.getCustomerType() != null && request.getCustomerType().equals(CustomerTypeEnum.SPECIFIED_CUSTOMER) && request.getMode().equals(ChannelMode.BROADCAST)) {
            RemitResponse countryResponse = masterServiceCommunication.countryDetail(request.getCustomerDetail().getCountry());
            RemitResponse genderResponse = masterServiceCommunication.getGender(request.getCustomerDetail().getGender());
            if (countryResponse.isSuccess() && genderResponse.isSuccess()) {
                SpecificCustomerDetail customerDetail = SpecificCustomerDetail.builder()
                        .country(request.getCustomerDetail().getCountry())
                        .platform(request.getCustomerDetail().getPlatform())
                        .gender(request.getCustomerDetail().getGender())
                        .build();
                messageManage.setCustomerDetail(customerDetail);
            }
            SpecifiedCustomerRequest specifiedCustomerRequest = SpecifiedCustomerRequest.builder()
                    .genders(List.of(request.getCustomerDetail().getGender().getItemId()))
                    .nationalities(List.of(request.getCustomerDetail().getCountry()))
                    .build();
            customerResponse = customerCommunication.getSpecifiedCustomer(specifiedCustomerRequest);
            if (customerResponse.getData() == null) {
                throw new RemitException(ErrorCodeEnum.CUS001.name());
            }

        } else if (request.getCustomerType() != null && request.getCustomerType().equals(CustomerTypeEnum.ALL_CUSTOMER) && request.getMode().equals(ChannelMode.BROADCAST)) {
            customerResponse = customerCommunication.getAllCustomer();
        } else {
            customerResponse = customerCommunication.getMobileNumbersFromCodes(request.getCustomer());
        }
        List<String> mobile = new ModelMapper().map(customerResponse.getData(), listType);
        messageManage.setMobile(mobile);
        messageManageRepository.save(messageManage);
    }

    @Override
    public DatapaginationResponse getAllMessages(MessageDataRequest request) {
        Pageable pageable = PageRequest.of(request.getPageNo(), request.getPageSize(),
                Sort.by(Objects.equals(request.getDirection(), "asc") ? Sort.Direction.ASC : Sort.Direction.DESC,
                        request.getSortBy() == null ? "createdAt" : request.getSortBy()));
        Specification<MessageManageEntity> specification = MessageManageSpecification.messageManage(request);
        Page<MessageManageEntity> messageManagePage = messageManageRepository.findAll(specification, pageable);
        List<MessageManageEntity> messageManageList = messageManagePage.getContent();
        List<MessageManageEntity> filteredList = messageManageList.stream()
                .filter(m -> m.getCustomerDetail() != null)
                .toList();
        List<UUID> countryIds = filteredList.stream()
                .map(m -> m.getCustomerDetail().getCountry())
                .filter(Objects::nonNull)
                .toList();
        List<GeneralRequest> genderIds = filteredList.stream()
                .map(m -> m.getCustomerDetail().getGender())
                .filter(Objects::nonNull)
                .toList();

        CountryListRequest countryListRequest = new CountryListRequest();
        countryListRequest.setCountryIds(countryIds);
        RemitResponse countryResponse = masterServiceCommunication.getCountriesByIds(countryListRequest);
        Type countryListType = new TypeToken<List<CountryResponse>>() {
        }.getType();
        List<CountryResponse> countryList = new ModelMapper().map(countryResponse.getData(), countryListType);
        RemitResponse genders = masterServiceCommunication.getGender(genderIds);
        Type genderType = new TypeToken<List<MasterCategoryItemResponse>>() {
        }.getType();
        List<MasterCategoryItemResponse> genderList = new ModelMapper().map(genders.getData(), genderType);

        Map<UUID, List<CountryResponse>> countryMap = countryList.stream()
                .collect(Collectors.groupingBy(CountryResponse::getId));
        Map<UUID, List<MasterCategoryItemResponse>> genderMap = genderList.stream()
                .collect(Collectors.groupingBy(MasterCategoryItemResponse::getId));

        String systemDateFormat = helper.extractSystemDateFormat();
        List<UUID> userIds = messageManageList.stream()
                .flatMap(message -> Stream.of(message.getCreatedBy(), message.getModifiedBy()))
                .filter(Objects::nonNull)
                .toList();
        Map<UUID, String> userMap = helper.getUsernames(userIds);

        Map<UUID, DateFormatResponse> dateMap = messageManageList.stream()
                .collect(Collectors.toMap(MessageManageEntity::getId, message ->
                        helper.getFormattedDate(message.getCreatedAt(), message.getLastModifiedAt(),
                                systemDateFormat)));

        List<MessageManageResponse> messageManageResponse = messageManageList.stream().map(m -> {
            MessageManageResponse messageManage = new ModelMapper().map(m, MessageManageResponse.class);
            if (m.getScheduleTime() != null) {
                String formattedSchedule = helper.formatDateTime(m.getScheduleTime(), systemDateFormat);
                messageManage.setScheduleTime(formattedSchedule);
            }
            DateFormatResponse dateFormatResponse = dateMap.get(messageManage.getId());
            messageManage.setCreatedAt(dateFormatResponse.getCreatedAt());
            messageManage.setUpdatedAt(dateFormatResponse.getLastModifiedAt());
            messageManage.setCreatedBy(userMap.get(m.getCreatedBy()));
            messageManage.setUpdatedBy(userMap.get(m.getModifiedBy()));
            if (m.getCustomerDetail() != null) {
                UUID countryId = m.getCustomerDetail().getCountry();
                GeneralRequest genderId = m.getCustomerDetail().getGender();
                List<MasterCategoryItemResponse> gender = genderMap.get(genderId.getItemId());
                List<CountryResponse> country = countryMap.get(countryId);

                if (country != null && gender != null) {
                    SpecificCustomerResponse specificCustomerResponse = SpecificCustomerResponse.builder()
                            .country(country.getFirst())
                            .gender(gender.getFirst())
                            .platform(m.getCustomerDetail().getPlatform())
                            .build();

                    messageManage.setCustomerDetail(specificCustomerResponse);
                }
            }

            return messageManage;
        }).toList();

        return DatapaginationResponse.builder()
                .totalElementCount(messageManagePage.getTotalElements())
                .result(messageManageResponse)
                .build();
    }

    @Override
    public void changeStatus(ChangeStatusRequest request) {
        MessageManageEntity messageManage = messageManageRepository.findById(request.getId()).orElseThrow(() -> new RemitException(ErrorCodeEnum.MM001.name()));
        messageManage.setStatus(request.getStatus());
        messageManageRepository.save(messageManage);
    }

    @Override
    public MessageManageResponse getMessageManageById(UUID id) {
        MessageManageEntity messageManage = messageManageRepository.findById(id).orElseThrow(() -> new RemitException(ErrorCodeEnum.MM001.name()));
        MessageManageResponse messageManageResponse = new ModelMapper().map(messageManage, MessageManageResponse.class);
        if (messageManage.getCustomerDetail() != null) {
            RemitResponse countryResponse = masterServiceCommunication.countryDetail(messageManage.getCustomerDetail().getCountry());
            RemitResponse genderResponse = masterServiceCommunication.getGender(messageManage.getCustomerDetail().getGender());
            if (countryResponse.isSuccess() && genderResponse.isSuccess()) {
                CountryResponse country = new ModelMapper().map(countryResponse.getData(), CountryResponse.class);
                MasterCategoryItemResponse gender = new ModelMapper().map(genderResponse.getData(), MasterCategoryItemResponse.class);
                SpecificCustomerResponse specificCustomerResponse = SpecificCustomerResponse.builder()
                        .country(country)
                        .gender(gender)
                        .platform(messageManage.getCustomerDetail().getPlatform())
                        .build();
                messageManageResponse.setCustomerDetail(specificCustomerResponse);
            }
        }
        return messageManageResponse;
    }
}
