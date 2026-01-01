package main.java.com.librarysystem.service;

import main.java.com.librarysystem.model.Member;

public interface LibraryService {

    void search(int bookId);
    void create(Member member);
    void update(int bookId, String title, int qty, String author);
    void deleteBook(int bookId);
    void deleteMember(int memberId);
    void loan(int memberId, int bookId);
    void returnBook(int memberId, int bookId);
    void showBook();
}
