package main.java.com.librarysystem.model;

import java.util.HashSet;
import java.util.Set;

public class Member extends User {

    private Set<Account> account = new HashSet<>();

    public Set<Account> getAccount() { return account; }
    public void setAccount(Set<Account> account) { this.account = account; }
}
