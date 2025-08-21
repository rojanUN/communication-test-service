package com.swifttech.communication.entity;

import com.swifttech.communication.enums.LanguageEnum;
import com.swifttech.communication.record.MessageRecord;
import com.swifttech.core.entity.BaseAuditEntity;
import io.hypersistence.utils.hibernate.type.json.JsonBinaryType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Type;

import java.util.Objects;

/*
 * @Created At 03/03/2024
 * @Author suroj.awal
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "message_detail")
@Builder
public class MessageDetailEntity extends BaseAuditEntity {

    @Enumerated(EnumType.STRING)
    private LanguageEnum language;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "message_id")
    private MessageEntity message;

    @Type(value = JsonBinaryType.class)
    @Column(name = "details", columnDefinition = "jsonb")
    private MessageRecord details;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        MessageDetailEntity that = (MessageDetailEntity) o;
        return language == that.language && Objects.equals(message, that.message) && Objects.equals(details, that.details);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), language);
    }
}
