package com.vulcanlabs.promotion_validator;

import lombok.Getter;

@Getter
public enum ResponseCode {

    SUCCESS(0,"Success"),
    FAILED(1,"Failed"),
    PROMOTION_CODE_NOT_FOUND(2, "Promotion code not found"),
    PROMOTION_CODE_VALID(3, "Promotion code is valid"),

    INTERNAL_ERROR(99, "Internal server error");


    ;




    private final int code;
    private final String message;

    ResponseCode(int code, String message){
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }
    public String getMessage() {
        return message;
    }
}
