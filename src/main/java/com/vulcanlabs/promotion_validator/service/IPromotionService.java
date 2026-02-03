package com.vulcanlabs.promotion_validator.service;


import com.vulcanlabs.promotion_validator.ApiResponse;

public interface IPromotionService {
    ApiResponse<String> isEligible(String code);
}
