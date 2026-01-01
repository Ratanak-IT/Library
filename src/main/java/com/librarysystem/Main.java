package main.java.com.librarysystem;

import main.java.com.librarysystem.model.Book;
import main.java.com.librarysystem.model.Member;
import main.java.com.librarysystem.service.LibraryServiceImpl;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        LibraryServiceImpl lib = new LibraryServiceImpl();
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Welcome to the Library System =====");
        lib.showBook();

        do{
            System.out.println("\n===== LIBRARY SYSTEM MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Show All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Create Member");
            System.out.println("6. Show Members");
            System.out.println("7. Loan Book");
            System.out.println("8. Return Book");
            System.out.println("9. Delete Book (Admin)");
            System.out.println("10. Delete Member (Admin)");
            System.out.println("11. Show Borrowed Books");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                case 1:
                    Book b = new Book();

                    System.out.print("Title: ");
                    b.setTitle(sc.nextLine());

                    System.out.print("Author: ");
                    b.setAuthor(sc.nextLine());

                    System.out.print("Category: ");
                    b.setCategory(sc.nextLine());

                    System.out.print("Quantity: ");
                    b.setQty(sc.nextInt());
                    sc.nextLine();

                    lib.addBook(b);
                    break;

                case 2:
                    lib.showBook();
                    break;

                case 3:
                    System.out.print("Enter book ID: ");
                    int searchId = sc.nextInt();
                    sc.nextLine();
                    lib.search(searchId);
                    break;

                case 4:
                    System.out.print("Book ID: ");
                    int bid = Integer.parseInt(sc.nextLine());

                    System.out.print("New Title: ");
                    String t = sc.nextLine();

                    System.out.print("New Author: ");
                    String a = sc.nextLine();

                    System.out.print("New Qty: ");
                    int q = Integer.parseInt(sc.nextLine());
                    lib.update(bid, t, q, a);
                    break;

                case 5:
                    Member m = new Member();
                    System.out.print("Member Name: ");
                    m.setName(sc.nextLine());
                    System.out.print("Member Email: ");
                    m.setEmail(sc.nextLine());
                    lib.create(m);
                    break;

                case 6:
                    lib.showMembers();
                    break;

                case 7:
                    System.out.print("Member ID: ");
                    int mid = sc.nextInt();

                    System.out.print("Book ID: ");
                    int lbid = sc.nextInt();
                    sc.nextLine();

                    lib.loan(mid, lbid);
                    break;

                case 8:
                    System.out.print("Member ID: ");
                    int id = sc.nextInt();

                    System.out.print("Book ID: ");
                    int rb = sc.nextInt();
                    sc.nextLine();

                    lib.returnBook(id, rb);
                    break;

                case 9:
                    System.out.print("Book ID: ");
                    int delBid = sc.nextInt();
                    sc.nextLine();
                    lib.deleteBook(delBid);
                    break;

                case 10:
                    System.out.print("Member ID: ");
                    int delMid = sc.nextInt();
                    sc.nextLine();
                    lib.deleteMember(delMid);
                    break;

                case 11:
                    lib.showBorrowedBooks();
                    break;


                case 0:
                    System.out.println("Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid option, try again.");
            }
        }while (true);
    }
}
