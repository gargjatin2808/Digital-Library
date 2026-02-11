package org.jatin.Digital_Library.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    private int bookId;
    private String description;
    private String bookName;
    private double price;
    private String publisher;
    private Author author;
    private BookType bookType;
}
