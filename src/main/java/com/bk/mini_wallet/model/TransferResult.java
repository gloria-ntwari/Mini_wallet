package com.bk.mini_wallet.model;

public class TransferResult {
    private final String id;
    private final boolean success;
    private final String message;
    private final long fee;

    public TransferResult(String id, boolean success, String message, long fee) {
        this.id = id;
        this.success = success;
        this.message = message;
        this.fee = fee;
    }

    public String getId() { return id; }
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public long getFee() { return fee; }
}
