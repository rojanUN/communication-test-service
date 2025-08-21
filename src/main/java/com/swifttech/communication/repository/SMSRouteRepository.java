package com.swifttech.communication.repository;

import com.swifttech.communication.entity.SMSRouteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * @author manohar.bhattarai on 5/5/2024
 */
public interface SMSRouteRepository extends JpaRepository<SMSRouteEntity, UUID> {

    SMSRouteEntity findBySmsProvider(UUID smsProvider);

    SMSRouteEntity findByPriority(Integer priority);

}
