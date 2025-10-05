package main;

import model.Book;

public class Main {
    public static void main(String[] args) {
        Book[] books = {
                new Book(1, "Місто", "Валер'ян Підмогильний", "А-БА-БА-ГА-ЛА-МА-ГА", 2020, 320, 250.0),
                new Book(2, "Тигролови", "Іван Багряний", "Фоліо", 2019, 280, 230.0),
                new Book(3, "Кайдашева сім’я", "Іван Нечуй-Левицький", "Фоліо", 2015, 200, 180.0),
                new Book(4, "Захар Беркут", "Іван Франко", "Основи", 2021, 260, 210.0),
                new Book(5, "Перехресні стежки", "Іван Франко", "Фоліо", 2023, 350, 290.0)
        };

        System.out.println("a) Книги заданого автора:");
        printBooksByAuthor(books, "Іван Франко");

        System.out.println("\nb) Книги заданого видавництва:");
        printBooksByPublisher(books, "Фоліо");

        System.out.println("\nc) Книги, видані після заданого року:");
        printBooksAfterYear(books, 2018);
    }

    // a) список книг заданого автора
    public static void printBooksByAuthor(Book[] books, String author) {
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(b);
            }
        }
    }

    // b) список книг заданого видавництва
    public static void printBooksByPublisher(Book[] books, String publisher) {
        for (Book b : books) {
            if (b.getPublisher().equalsIgnoreCase(publisher)) {
                System.out.println(b);
            }
        }
    }

    // c) список книг, що випущені після заданого року
    public static void printBooksAfterYear(Book[] books, int year) {
        for (Book b : books) {
            if (b.getYear() > year) {
                System.out.println(b);
            }
        }
    }
}
