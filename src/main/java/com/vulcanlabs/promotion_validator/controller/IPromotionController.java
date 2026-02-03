package com.vulcanlabs.promotion_validator.controller;

import com.vulcanlabs.promotion_validator.ApiResponse;
import com.vulcanlabs.promotion_validator.payload.PromotionRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

public interface IPromotionController {
    ResponseEntity<ApiResponse<String>> checkPromotionCode(@RequestBody PromotionRequest request);
}
