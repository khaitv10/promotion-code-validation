package com.vulcanlabs.promotion_validator.controller;

import com.vulcanlabs.promotion_validator.ApiResponse;
import com.vulcanlabs.promotion_validator.service.IPromotionService;
import com.vulcanlabs.promotion_validator.payload.PromotionRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/promotion")
@Slf4j
@RequiredArgsConstructor
public class PromotionController implements IPromotionController{

    private final IPromotionService promotionService;

    @PostMapping("/validate")
    public ResponseEntity<ApiResponse<String>> checkPromotionCode(@Valid @RequestBody PromotionRequest request) {
        log.info("check promotion code: {}", request.getCode());
        ApiResponse<String> checkPromotionCodeResponse = promotionService.isEligible(request.getCode().trim());
        return new ResponseEntity<>(checkPromotionCodeResponse, HttpStatus.OK);
    }
}

