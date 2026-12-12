package oop6;

public class Book {
    private String title;
    private String author;
    private int publicationYear;

    private static int totalBooks = 0;
    private static int oldestPublicationYear = Integer.MAX_VALUE;

    public Book(String title, String author, int publicationYear) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;

        totalBooks++;
        if (publicationYear < oldestPublicationYear) {
            oldestPublicationYear = publicationYear;
        }
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author + ", Publication Year: " + publicationYear;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
        if (publicationYear < oldestPublicationYear) {
            oldestPublicationYear = publicationYear;
        }
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    public static int getOldestPublicationYear() {
        return oldestPublicationYear;
    }

    public static void resetStatistics() {
        totalBooks = 0;
        oldestPublicationYear = Integer.MAX_VALUE;
    }
}