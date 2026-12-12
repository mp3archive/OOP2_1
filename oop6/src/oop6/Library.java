package oop6;

public class Library {
    public static void main(String[] args) {
        Book b1 = new Book("Der Hobbit", "J.R.R. Tolkien", 1937);
        Book b2 = new Book("1984", "George Orwell", 1949);
        Book b3 = new Book("Frankenstein", "Mary Shelley", 1818);

        System.out.println("--- Bücher in der Bibliothek ---");
        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);

        System.out.println("\n--- Statistiken ---");
        System.out.println("Gesamtanzahl der Bücher: " + Book.getTotalBooks());
        System.out.println("Älstes Erscheinungsjahr: " + Book.getOldestPublicationYear());
    }
}