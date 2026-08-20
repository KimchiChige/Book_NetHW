public class Main {
    public static void main(String[] args) {
        Book book = new Book("Война и мир", 1869, "Лев Толстой", 501);
        System.out.println("Название книги: " + book.title);
        System.out.println(book.isBig());
        System.out.println(book.matches("Толстой"));
        System.out.println(book.estimatePrice());
    }
}
