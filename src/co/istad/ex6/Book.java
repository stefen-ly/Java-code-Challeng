package co.istad.ex6;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Book {
    String bookCode;
    String title;
    int quantity;
    LocalDate publishDate;

    public Book(String bookCode, String title, int quantity, LocalDate publishDate) {
        this.bookCode = bookCode;
        this.title = title;
        this.quantity = quantity;
        this.publishDate = publishDate;
    }

    public boolean isAvailable(){
        return quantity > 0;
    }

    public long calculatePublishDate(){
        return ChronoUnit.DAYS.between(publishDate, LocalDate.now());
    }

    public void display(){
        long days = calculatePublishDate();
        if(isAvailable()){
            System.out.println("Book Code: " + bookCode);
            System.out.println("Title: " + title);
            System.out.println("Quantity: " + quantity);
            System.out.println("Publish Date: " + publishDate);
            if (days > 0){
                System.out.println("Published " + days + " days ago.");
            }
            else{
                System.out.println("Published today!");
            }
        }
        System.out.println("--------------------------------");
    }
}
