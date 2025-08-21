package com.swifttech.communication.repository;

import com.swifttech.communication.entity.MessageDetailEntity;
import com.swifttech.communication.entity.MessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/*
 * @Created At 04/03/2024
 * @Author suroj.awal
 */
@Repository
public interface MessageDetailRepository extends JpaRepository<MessageDetailEntity, UUID> {

    MessageDetailEntity findByMessage(MessageEntity message);

}
