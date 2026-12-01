package com.vsgomes.call_center.service;

import com.vsgomes.call_center.handler.RequestHandler;
import com.vsgomes.call_center.model.Request;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CallCenter {

    private final List<RequestHandler> handlers;

    public Request makeRequest(final Request req) {
        handlers.stream()
                .filter(handler -> handler.canHandleRequest(req))
                .findFirst()
                .ifPresentOrElse(
                        handler -> handler.handle(req),
                        () -> log.warn("No handler found for request \"{}\" ({})", req, req.getRequestType())
                );
        return req;
    }

    public List<String> getChainOrder() {
        return handlers.stream()
                .map(RequestHandler::name)
                .toList();
    }
}
