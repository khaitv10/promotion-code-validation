package com.vulcanlabs.promotion_validator.service;

import com.vulcanlabs.promotion_validator.ApiResponse;
import com.vulcanlabs.promotion_validator.ResponseCode;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

@Service
@Slf4j
public class PromotionService implements IPromotionService{

    @Value("${promotion.file.campaign}")
    private String campaignFile;

    @Value("${promotion.file.membership}")
    private String membershipFile;

    @Override
    public ApiResponse<String> isEligible(String codeReq) {
        try {
            String code = codeReq.trim();
            boolean inCampaignFile = existsInFile(campaignFile, code);
            if (!inCampaignFile) {
                return new ApiResponse<>(ResponseCode.PROMOTION_CODE_NOT_FOUND, code);
            }

            boolean inMembershipFile = existsInFile(membershipFile, code);
            if (!inMembershipFile) {
                return new ApiResponse<>(ResponseCode.PROMOTION_CODE_NOT_FOUND, code);
            }

            return new ApiResponse<>(ResponseCode.PROMOTION_CODE_VALID, code);

        } catch (IOException e) {
            log.error("Ex: {}", e.getMessage(), e);
            return new ApiResponse<>(ResponseCode.INTERNAL_ERROR, null);
        }
    }


    private boolean existsInFile(String filename, String codeReq) throws IOException {
        String code = codeReq.trim();
        ClassPathResource resource = new ClassPathResource(filename);

        try (BufferedReader br = new BufferedReader(new InputStreamReader(resource.getInputStream()))) {
            String line;

            while ((line = br.readLine()) != null) {
                if (line.trim().equals(code)) {
                    return true;
                }
            }
        }
        return false;
    }

}

