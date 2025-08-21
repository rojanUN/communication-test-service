package com.swifttech.core.model;

import lombok.*;
@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public final class RemitResponse extends Response {
    private Object data;
    private String debugMessage;

}
