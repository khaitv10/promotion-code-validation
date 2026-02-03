package com.vulcanlabs.promotion_validator.payload;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;

@Getter
@Setter
public class PromotionRequest {
    @NotBlank(message = "Code must not be blank")
    @Pattern(regexp = "^\\s*[a-z]{1,5}\\s*$", message = "Code must be 1-5 lowercase letters")
    private String code;
}
