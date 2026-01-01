package main.java.com.librarysystem.service;

import main.java.com.librarysystem.model.Account;
import main.java.com.librarysystem.model.Book;
import main.java.com.librarysystem.model.Member;

import java.util.*;

public class LibraryServiceImpl implements LibraryService {

    private final Map<Integer, Book> books = new HashMap<>();
    private final Map<Integer, Member> members = new HashMap<>();
    private final Map<Integer, List<Integer>> borrowed = new HashMap<>();

    private int generateBookId() {
        int newId = books.size() + 1;
        while (books.containsKey(newId)) {
            newId++;
        }
        return newId;
    }
    private int generateMemberId() {
        int newId = members.size() + 1;
        while (members.containsKey(newId)) {
            newId++;
        }
        return newId;
    }



    public void addDefaultBooks() {
        String[][] defaultBooks = {
                {"Java Programming", "James Gosling", "Programming", "5"},
                {"Clean Code", "Robert Martin", "Software", "4"},
                {"Database Systems", "C.J. Date", "Database", "6"},
                {"Algorithms", "Robert Sedgewick", "Computer Science", "3"},
                {"Design Patterns", "Gang of Four", "Software", "2"},
                {"Operating Systems", "Abraham Silberschatz", "CS", "3"}
        };

        for (String[] data : defaultBooks) {
            Book b = new Book();
            b.setTitle(data[0]);
            b.setAuthor(data[1]);
            b.setCategory(data[2]);
            b.setQty(Integer.parseInt(data[3]));
            addBook(b);
        }
    }

    @Override
    public void search(int bookId) {
        Book b = books.get(bookId);

        if (b != null) {

            System.out.printf("%-5s %-25s %-20s %-15s %-5s%n",
                    "ID", "Title", "Author", "Category", "Qty");
            System.out.println("-----------------------------------------------------------------");

            System.out.printf("%-5d %-25s %-20s %-15s %-5d%n",
                    b.getId(), b.getTitle(), b.getAuthor(), b.getCategory(), b.getQty());
        } else {
            System.out.println("Book not found");
        }
    }


    @Override
    public void update(int bookId, String title, int qty, String author) {
        Book b = books.get(bookId);
        if (b != null) {
            b.setTitle(title);
            b.setQty(qty);
            b.setAuthor(author);
            System.out.println("Book updated");
        } else {
            System.out.println("Book not found");
        }
    }

    @Override
    public void deleteBook(int bookId) {
        books.remove(bookId);
        System.out.println("Book deleted");
    }

    @Override
    public void showBook() {
        System.out.printf("%-5s %-25s %-20s %-15s %-5s%n",
                "ID", "Title", "Author", "Category", "Qty");
        System.out.println("-----------------------------------------------------------------");

        books.values().forEach(b ->
                System.out.printf("%-5d %-25s %-20s %-15s %-5d%n",
                        b.getId(), b.getTitle(), b.getAuthor(), b.getCategory(), b.getQty())
        );
    }

    public void addBook(Book book) {
        int id = generateBookId();
        book.setId(id);
        books.put(id, book);
    }


    @Override
    public void create(Member member) {
        int id = generateMemberId();
        member.setId(id);
        members.put(id, member);
        System.out.println("Member created: " + member.getName() + " — ID: " + id);
    }

    @Override
    public void deleteMember(int memberId) {
        members.remove(memberId);
        System.out.println("Member deleted");
    }

    @Override
    public void loan(int memberId, int bookId) {
        Book b = books.get(bookId);
        if (b != null && b.getQty() > 0) {
            b.setQty(b.getQty() - 1);
            borrowed.computeIfAbsent(memberId, k -> new ArrayList<>()).add(bookId);
            System.out.println("Book loaned");
        } else {
            System.out.println("Book unavailable");
        }
    }

    @Override
    public void returnBook(int memberId, int bookId) {
        List<Integer> list = borrowed.get(memberId);
        if (list != null && list.remove((Integer) bookId)) {
            books.get(bookId).setQty(books.get(bookId).getQty() + 1);
            System.out.println("Book returned");
        } else {
            System.out.println("Nothing to return");
        }
    }
    public void showBorrowedBooks() {
        System.out.printf("%-5s %-20s %-25s %-30s%n",
                "ID", "Member Name", "Email", "Borrowed Books");
        System.out.println("-------------------------------------------------------------------------------");

        if (borrowed.isEmpty()) {
            System.out.println("No books have been borrowed yet.");
            return;
        }

        borrowed.forEach((memberId, bookIds) -> {
            Member member = members.get(memberId);
            if (member != null) {
                String booksBorrowed = bookIds.isEmpty() ? "-"
                        : bookIds.stream()
                        .map(id -> {
                            Book b = books.get(id);
                            return b != null ? b.getTitle() : "Unknown";
                        })
                        .reduce((a, b) -> a + ", " + b)
                        .orElse("-");

                System.out.printf("%-5d %-20s %-25s %-30s%n",
                        member.getId(),
                        member.getName(),
                        member.getEmail() == null ? "-" : member.getEmail(),
                        booksBorrowed);
            }
        });
    }


    public void showMembers() {

        System.out.printf("%-5s %-25s %-20s%n",
                "ID", "Name", "Email");
        System.out.println("----------------------------------------");


        members.values().forEach(member -> {

            String accountNumbers = member.getAccount().isEmpty() ? "-"
                    : member.getAccount().stream()
                    .map(Account::getAccountNumber)
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("-");

            System.out.printf("%-5d %-25s %-20s%n",
                    member.getId(),
                    member.getName(),
                    member.getEmail() == null ? "-" : member.getEmail()
            );
        });
    }

}
