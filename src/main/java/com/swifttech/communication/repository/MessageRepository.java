package com.swifttech.communication.repository;

import com.swifttech.communication.entity.MessageEntity;
import com.swifttech.communication.enums.ChannelEnum;
import com.swifttech.communication.enums.LanguageEnum;
import com.swifttech.communication.enums.TopicEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/*
 * @Created At 04/03/2024
 * @Author suroj.awal
 */
@Repository
public interface MessageRepository extends JpaRepository<MessageEntity, UUID> {

    MessageEntity findByTopic(TopicEnum topic);
    MessageEntity findByTopicAndLanguage(TopicEnum topic, LanguageEnum language);
    MessageEntity findByTopicAndLanguageAndChannel(TopicEnum topic, LanguageEnum language, ChannelEnum channel);

}
