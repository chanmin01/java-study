package chapter06.problem01;

public class Library {
    private String name;
    private Book[] books;
    private int bookCount;

    Library(String name) {
        this.name = name;
        this.books = new Book[5];
        this.bookCount = 0;
    }

    void addBook(Book b) {
        if (bookCount == books.length) {
            System.out.println("도서관이 가득 찼습니다.");
        } else {
            books[bookCount] = b;
            bookCount++;
        }
    }

    void addBook(String title, String... authors) {
        String author = authors.length > 0 ? authors[0] : "작자미상";
        Book book = new Book(title, author, 0);
        addBook(book);
    }

    int getTotalPrice() {
        int price = 0;
        for (int i = 0; i < bookCount; i++) {
            price += books[i].price;
        }
        return price;
    }

    void printAll() {
        System.out.println("=== " + name + " 도서관 ===");
        for (int i = 0; i < bookCount; i++) {
            books[i].printInfo();
        }
        System.out.println("총 장서 가격: " + getTotalPrice() + "원");
    }
}
