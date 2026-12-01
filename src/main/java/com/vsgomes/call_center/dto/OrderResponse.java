package com.vsgomes.call_center.dto;

import com.vsgomes.call_center.model.Request;
import com.vsgomes.call_center.model.RequestType;

public record OrderResponse(
        RequestType type,
        String description,
        boolean handled,
        String handledBy
) {

    public static OrderResponse from(final Request request) {
        return new OrderResponse(
                request.getRequestType(),
                request.getRequestDescription(),
                request.isHandled(),
                request.getHandledBy()
        );
    }
}
