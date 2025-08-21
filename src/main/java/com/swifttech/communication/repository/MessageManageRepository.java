package com.swifttech.communication.repository;

import com.swifttech.communication.entity.MessageManageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * @author manohar.bhattarai on 4/30/2024
 */
@Repository
public interface MessageManageRepository extends JpaRepository<MessageManageEntity, UUID>, JpaSpecificationExecutor<MessageManageEntity> {
    List<MessageManageEntity> findAllByScheduleTimeAfterAndScheduleIsTrue(LocalDateTime now);

}
