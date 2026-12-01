package com.vsgomes.call_center.handler;

import com.vsgomes.call_center.model.Request;

public interface RequestHandler {

    boolean canHandleRequest(Request req);

    void handle(Request req);

    String name();
}
