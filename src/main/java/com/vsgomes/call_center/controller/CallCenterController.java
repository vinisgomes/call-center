package com.vsgomes.call_center.controller;

import com.vsgomes.call_center.dto.OrderRequest;
import com.vsgomes.call_center.dto.OrderResponse;
import com.vsgomes.call_center.model.Request;
import com.vsgomes.call_center.service.CallCenter;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/support")
@RequiredArgsConstructor
public class CallCenterController {

    private final CallCenter callCenter;

    @PostMapping
    public ResponseEntity<OrderResponse> makeOrder(@RequestBody final OrderRequest orderRequest) {
        if (orderRequest.type() == null
                || orderRequest.description() == null
                || orderRequest.description().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        final Request request = new Request(orderRequest.type(), orderRequest.description());
        final Request processed = callCenter.makeRequest(request);
        return ResponseEntity.ok(OrderResponse.from(processed));
    }

    @GetMapping("/chain")
    public ResponseEntity<List<String>> getChain() {
        return ResponseEntity.ok(callCenter.getChainOrder());
    }
}
