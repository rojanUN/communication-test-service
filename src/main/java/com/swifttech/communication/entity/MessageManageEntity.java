package com.swifttech.communication.entity;

import com.swifttech.communication.enums.ChannelEnum;
import com.swifttech.communication.enums.ChannelMode;
import com.swifttech.communication.enums.CustomerTypeEnum;
import com.swifttech.communication.enums.StatusEnum;
import com.swifttech.communication.payload.request.CustomerIdRequest;
import com.swifttech.communication.payload.request.SpecificCustomerDetail;
import com.swifttech.core.entity.BaseAuditEntity;
import io.hypersistence.utils.hibernate.type.json.JsonBinaryType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import org.hibernate.annotations.Type;
import org.hibernate.envers.Audited;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * @author manohar.bhattarai on 4/29/2024
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Audited
@Entity(name = "message_manage")
public class MessageManageEntity extends BaseAuditEntity {


    private boolean schedule;
    @Enumerated(EnumType.STRING)
    private ChannelEnum channel;

    @Enumerated(EnumType.STRING)
    private ChannelMode mode;

    @Type(value = JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private CustomerIdRequest customer;

    private String title;
    @Column(columnDefinition = "TEXT")
    private String message;
    private String image;

    private LocalDateTime scheduleTime;

    @Enumerated(EnumType.STRING)
    private CustomerTypeEnum customerType;

    @Type(value = JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private SpecificCustomerDetail customerDetail;

    @Type(value = JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private List<String> mobile;

    @Type(value = JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private List<String> fcmToken;

    private int successCount;
    private int failureCount;

    @Enumerated(EnumType.STRING)
    private StatusEnum status;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        MessageManageEntity that = (MessageManageEntity) o;
        return Objects.equals(title, that.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), title);
    }
}
