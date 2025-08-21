package com.swifttech.communication.service.impl;

/*
 * @Created At 18/12/2024
 * @Author ashim.gotame
 */

import com.swifttech.communication.entity.CustomerNotificationEntity;
import com.swifttech.communication.payload.request.NotificationFilterRequest;
import com.swifttech.communication.payload.response.CustomerNotificationResponse;
import com.swifttech.communication.payload.response.DatapaginationResponse;
import com.swifttech.communication.repository.CustomerNotificationEntityRepository;
import com.swifttech.communication.service.CustomerNotificationHistoryService;
import com.swifttech.communication.service.specification.CustomerNotificationSpecification;
import com.swifttech.communication.util.Helper;
import com.swifttech.core.builder.ServiceResponseBuilder;
import com.swifttech.core.exception.RemitException;
import com.swifttech.core.model.RemitResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerNotificationServiceImpl implements CustomerNotificationHistoryService {

    private final CustomerNotificationEntityRepository customerNotificationEntityRepository;

    @Override
    public RemitResponse getAllNotification(NotificationFilterRequest notificationFilterRequest) {
        Pageable page = Helper.getPagination(notificationFilterRequest);
        Specification<CustomerNotificationEntity> spec =
                CustomerNotificationSpecification.getNotification(notificationFilterRequest);
        Page<CustomerNotificationEntity> customerNotificationEntities =
                this.customerNotificationEntityRepository.findAll(spec, page);
        List<CustomerNotificationResponse> messages = customerNotificationEntities.getContent()
                .stream()
                .map(e -> new CustomerNotificationResponse(e.getMessage(), e.getIsRead(), e.getId(), e.getCreatedAt()
                        .toString()))
                .toList();
        DatapaginationResponse datapaginationResponse = new DatapaginationResponse();
        datapaginationResponse.setTotalElementCount(customerNotificationEntities.getTotalElements());
        datapaginationResponse.setResult(messages);
        return ServiceResponseBuilder.buildSuccessResponse(datapaginationResponse);
    }

    @Override
    public void readNotification(UUID notificationId) {
        CustomerNotificationEntity customerNotificationEntity =
                customerNotificationEntityRepository.findById(notificationId)
                        .orElseThrow(() -> new RemitException("CUN001"));
        if (Boolean.FALSE.equals(customerNotificationEntity.getIsRead())) {
            customerNotificationEntity.setIsRead(true);
            customerNotificationEntityRepository.save(customerNotificationEntity);
        }
    }

    @Override
    public RemitResponse getUnreadNotificationCount(String customerCode) {
        Integer unreadNotificationCount =
                this.customerNotificationEntityRepository.countByCustomerCodeAndIsRead(customerCode, false);
        return ServiceResponseBuilder.buildSuccessResponse(unreadNotificationCount, "");
    }

}
