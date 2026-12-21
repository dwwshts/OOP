package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // constructors
        Library library = new Library("Central Library", 1931, true);
        Member member1 = new Member();
        Member member2 = new Member("Alice", 20, true);
        Book book1 = new Book();
        Book book2 = new Book("Java", 45.5, 1);

        // scanner
        System.out.print("Enter book title: ");
        String title = scanner.next();
        System.out.print("Enter book price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter book copies: ");
        int copies = scanner.nextInt();
        Book book3 = new Book(title, price, copies);

        library.printInfo();
        member1.printInfo();
        member2.printInfo();
        book1.printInfo();
        book2.printInfo();
        book3.printInfo();

        // getters and setters
        System.out.println("Before: " + member2.getName() + ", " + member2.getAge());
        member2.setName("Bob");
        member2.setAge(-5);
        member2.setAge(25);
        System.out.println("After: " + member2.getName() + ", " + member2.getAge());

        // methods
        System.out.println("Library age: " + library.getAge());
        library.changeStatus();
        library.printInfo();
        System.out.println("Is adult: " + member2.isAdult());
        member2.borrowBook(book2);
        member2.borrowBook(book2);
        book2.printInfo();

        // array
        Book[] books = {book1, book2, book3};
        for (int i = 0; i < books.length; i++) {
            books[i].printInfo();
        }

        // static
        System.out.println("Total books: " + Book.getTotalBooks());

        scanner.close();
    }
}
