package com.swifttech.communication.repository;

import com.swifttech.communication.entity.CustomerNotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CustomerNotificationEntityRepository extends JpaRepository<CustomerNotificationEntity, UUID>, JpaSpecificationExecutor<CustomerNotificationEntity> {

    Integer countByCustomerCodeAndIsRead(String customerCode, Boolean isRead);

}
