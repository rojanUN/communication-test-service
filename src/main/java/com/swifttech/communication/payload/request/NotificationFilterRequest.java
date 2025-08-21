package com.swifttech.communication.payload.request;

/*
 * @Created At 18/12/2024
 * @Author ashim.gotame
 */

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationFilterRequest extends PaginationRequest {
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    @NotNull(message = "Customer code must not be null")
    private String customerCode;
    private Boolean isRead;

}
