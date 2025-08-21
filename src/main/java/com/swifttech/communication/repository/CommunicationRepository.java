package com.swifttech.communication.repository;

import com.swifttech.communication.entity.CommunicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/*
 * @Created At 04/03/2024
 * @Author suroj.awal
 */
@Repository
public interface CommunicationRepository extends JpaRepository<CommunicationEntity, UUID>, JpaSpecificationExecutor<CommunicationEntity> {

}
