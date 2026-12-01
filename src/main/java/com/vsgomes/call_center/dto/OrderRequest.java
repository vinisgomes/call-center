package com.vsgomes.call_center.dto;

import com.vsgomes.call_center.model.RequestType;

public record OrderRequest(RequestType type, String description) {
}
