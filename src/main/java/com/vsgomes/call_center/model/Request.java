package com.vsgomes.call_center.model;

import java.util.Objects;
import lombok.Getter;

@Getter
public class Request {

    private final RequestType requestType;
    private final String requestDescription;
    private boolean handled;
    private String handledBy;

    public Request(final RequestType requestType, final String requestDescription) {
        this.requestType = Objects.requireNonNull(requestType, "requestType must not be null");
        this.requestDescription = Objects.requireNonNull(requestDescription, "requestDescription must not be null");
    }

    public void markHandled(final String handlerName) {
        this.handled = true;
        this.handledBy = handlerName;
    }

    @Override
    public String toString() {
        return getRequestDescription();
    }

    public String getRequestDescription() {
        return requestDescription;
    }

    public RequestType getRequestType() {
        return requestType;
    }
}
