package com.swifttech.communication.service.specification;

/*
 * @Created At 18/12/2024
 * @Author ashim.gotame
 */

import com.swifttech.communication.entity.CustomerNotificationEntity;
import com.swifttech.communication.payload.request.NotificationFilterRequest;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class CustomerNotificationSpecification {

    private CustomerNotificationSpecification() {

    }

    public static Specification<CustomerNotificationEntity> getNotification(
            NotificationFilterRequest notificationFilterRequest) {
        return ((root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(
                    criteriaBuilder.equal(root.get("customerCode"), notificationFilterRequest.getCustomerCode()));
            if (notificationFilterRequest.getFromDate() != null && notificationFilterRequest.getToDate() != null) {
                predicates.add(criteriaBuilder.between(root.get("createdDate"), notificationFilterRequest.getFromDate(),
                        notificationFilterRequest.getToDate()));
            }
            if (notificationFilterRequest.getIsRead() != null) {
                predicates.add(criteriaBuilder.equal(root.get("isRead"), notificationFilterRequest.getIsRead()));
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        });
    }

}
