package com.vsgomes.call_center.handler;

import com.vsgomes.call_center.model.Request;
import com.vsgomes.call_center.model.RequestType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Order(3)
public class Technical implements RequestHandler {

    @Override
    public boolean canHandleRequest(final Request req) {
        return req.getRequestType() == RequestType.TECHNICAL;
    }

    @Override
    public void handle(final Request req) {
        req.markHandled(name());
        log.info("{} handling request \"{}\"", name(), req);
    }

    @Override
    public String name() {
        return "Technical";
    }
}
