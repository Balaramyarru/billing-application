package com.fireworks.billing.utill;


import com.fasterxml.jackson.annotation.JsonAutoDetect;

@JsonAutoDetect
public class CommonResponse<T> {

    private String code;
    private T data;
    private String message;

    public CommonResponse() {
        super();
    }

    public CommonResponse(String code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "CommonResponse [code=" + code + ", data=" + data + ", message=" + message + "]";
    }
}
