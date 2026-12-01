package com.vsgomes.call_center.runner;

import com.vsgomes.call_center.model.Request;
import com.vsgomes.call_center.model.RequestType;
import com.vsgomes.call_center.service.CallCenter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class CallCenterDemoRunner implements CommandLineRunner {

    private final CallCenter callCenter;

    @Override
    public void run(final String... args) {
        log.info("Registered chain of responsibility: {}", callCenter.getChainOrder());
        callCenter.makeRequest(new Request(RequestType.SELF_SERVICE, "Self-service support"));
        callCenter.makeRequest(new Request(RequestType.GENERAL, "General support"));
        callCenter.makeRequest(new Request(RequestType.TECHNICAL, "Technical support"));
        callCenter.makeRequest(new Request(RequestType.EXPERT, "Expert support"));
        callCenter.makeRequest(new Request(RequestType.THIRD_PARTY, "Third-party support"));
    }
}
