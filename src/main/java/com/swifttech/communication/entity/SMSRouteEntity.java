package com.swifttech.communication.entity;

import com.swifttech.communication.enums.StatusEnum;
import com.swifttech.core.entity.BaseAuditEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;
import java.util.UUID;

/**
 * @author manohar.bhattarai on 5/5/2024
 */
@Entity(name = "sms_route")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SMSRouteEntity extends BaseAuditEntity {

    private UUID smsProvider;
    private int priority;
    @Enumerated(EnumType.STRING)
    private StatusEnum status;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        SMSRouteEntity that = (SMSRouteEntity) o;
        return Objects.equals(smsProvider, that.smsProvider);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), smsProvider);
    }
}
