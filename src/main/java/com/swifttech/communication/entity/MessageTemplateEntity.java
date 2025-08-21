package com.swifttech.communication.entity;

import com.swifttech.communication.enums.ChannelEnum;
import com.swifttech.communication.enums.LanguageEnum;
import com.swifttech.communication.enums.StatusEnum;
import com.swifttech.communication.enums.TopicEnum;
import com.swifttech.core.entity.BaseAuditEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

/**
 * @author manohar.bhattarai on 5/5/2024
 */
@Entity(name = "message_template")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MessageTemplateEntity extends BaseAuditEntity {

    @Enumerated(EnumType.STRING)
    private ChannelEnum channel;

    @Enumerated(EnumType.STRING)
    private TopicEnum module;

    @Enumerated(EnumType.STRING)
    private LanguageEnum language;

    @Column(columnDefinition = "TEXT")
    private String title;
    @Column(columnDefinition = "TEXT")
    private String subject;
    @Column(columnDefinition = "TEXT")
    private String body;
    @Enumerated(EnumType.STRING)
    private StatusEnum status;
    private String image;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        MessageTemplateEntity that = (MessageTemplateEntity) o;
        return channel == that.channel && module == that.module;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), channel, module);
    }
}
