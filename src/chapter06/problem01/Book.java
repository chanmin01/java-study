package chapter06.problem01;

public class Book {
    static int totalBooks = 0;
    private String title;
    private String author;
    public int price;

    {
        totalBooks++;
    }

    Book() {
        this("제목없음", "작자미상", 0);
    }

    Book(String title) {
        this(title, "작자미상", 0);
    }

    Book(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    Book(Book book) {
        this(book.title, book.author, book.price);
    }

    public void printInfo() {
        System.out.println("[제목: " + this.title +
                " | 저자: " + this.author + " | 가격: " + this.price + "원]");
    }

}
