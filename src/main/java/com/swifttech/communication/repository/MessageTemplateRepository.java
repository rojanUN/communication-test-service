package com.swifttech.communication.repository;

import com.swifttech.communication.entity.MessageTemplateEntity;
import com.swifttech.communication.enums.ChannelEnum;
import com.swifttech.communication.enums.LanguageEnum;
import com.swifttech.communication.enums.TopicEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

/**
 * @author manohar.bhattarai on 5/5/2024
 */
public interface MessageTemplateRepository extends JpaRepository<MessageTemplateEntity, UUID>, JpaSpecificationExecutor<MessageTemplateEntity> {

    MessageTemplateEntity findByChannelAndModuleAndLanguage(ChannelEnum channel, TopicEnum topic, LanguageEnum language);
    MessageTemplateEntity findByChannelAndModuleAndLanguageAndIdNot(ChannelEnum channel, TopicEnum topic, LanguageEnum language, UUID id);

}
