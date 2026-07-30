package com.ntt.logistics.order.output.client.dto;

public class FleetApiResponse<T> {
    private boolean success;
    private String message;
    private T data;

    public FleetApiResponse() {}

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
}
