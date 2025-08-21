package com.swifttech.communication.repository;

import com.swifttech.communication.entity.OTPEntity;
import com.swifttech.communication.enums.OTPStatusEnum;
import com.swifttech.communication.enums.TopicEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/*
 * @Created At 04/03/2024
 * @Author suroj.awal
 */
@Repository
public interface OTPRepository extends JpaRepository<OTPEntity, String> {

    OTPEntity findByUsername(String username);

    OTPEntity findByUsernameAndTopic(String email, String topic);


    OTPEntity findByUsernameAndTopicAndStatus(String username, TopicEnum topic, OTPStatusEnum status);

    OTPEntity findFirstByUsernameAndTopicOrderByCreatedAtDesc(String username, TopicEnum topic);
}
