package main.java.com.librarysystem.model;

public class Librarian extends User {

    public void createAccount(Account account) {
        System.out.println("Account created: " + account.getAccountNumber());
    }

    public void check(Account account) {
        System.out.println("Checking account: " + account.getAccountNumber());
    }

    public void delete(Account account) {
        System.out.println("Deleted account: " + account.getAccountNumber());
    }
}
