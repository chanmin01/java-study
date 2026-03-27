package chapter06.problem01;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library("한빛");

        lib.addBook(new Book());
        lib.addBook(new Book("자바의 정석"));
        lib.addBook(new Book("클린코드", "로버트 마틴", 33000));

        Book original = new Book("파이썬", "귀도", 20000);
        Book copy = new Book(original);
        original.price = 99999;

        lib.addBook(copy);
        lib.addBook("스프링", "김영한");

        lib.printAll();
        System.out.println("총 생성된 책 수: " + Book.totalBooks);

    }
}
