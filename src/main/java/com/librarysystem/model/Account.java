package main.java.com.librarysystem.model;

import java.util.Date;

public class Account {
    private String accountNumber;
    private Date expired;
    private Date createdDate = new Date();

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String number) { this.accountNumber = number; }

    public Date getExpired() { return expired; }
    public void setExpired(Date expired) { this.expired = expired; }

    public Date getCreatedDate() { return createdDate; }
}
