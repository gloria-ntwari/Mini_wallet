//Moving amount from one account to another
package com.bk.mini_wallet.model;

public class TransferRequest {

    private final String id;
    private final String from;
    private final String to;
    private final long amount;

    public TransferRequest(String id, String from, String to, long amount) {
        this.id = id;
        this.from = from;
        this.to = to;
        this.amount = amount;
    }
    public String getId() {return id;}
    public String getFrom() {return from;}
    public String getTo() {return to;}
    public long getAmount() {return amount;}

}
