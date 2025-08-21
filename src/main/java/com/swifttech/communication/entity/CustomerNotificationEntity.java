package com.swifttech.communication.entity;

import com.swifttech.communication.enums.MobileTopicEnum;
import com.swifttech.communication.payload.request.MessageCustomRequest;
import com.swifttech.core.entity.BaseAuditEntity;
import io.hypersistence.utils.hibernate.type.json.JsonBinaryType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Type;

import java.util.Objects;

/*
 * @Created At 17/12/2024
 * @Author ashim.gotame
 */

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "customer_notification_history")
public class CustomerNotificationEntity extends BaseAuditEntity {

    @Column(nullable = false)
    private String customerCode;
    private String messageTitle;
    private String messageBody;
    @Column(nullable = false)
    private Boolean isRead = false;

    @Column(nullable = false)
    @Enumerated(value = EnumType.STRING)
    private MobileTopicEnum mobileTopic;
    @Type(value = JsonBinaryType.class)
    @Column(name = "message", columnDefinition = "jsonb")
    private MessageCustomRequest message;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        CustomerNotificationEntity that = (CustomerNotificationEntity) o;
        return Objects.equals(customerCode, that.customerCode) && Objects.equals(messageTitle, that.messageTitle);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), customerCode, messageTitle);
    }
}
