package org.jatin.Digital_Library.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Author {
    private int id;
    private String name;
    private String email;
    private String mobileNo;
    List<Book> books;
}
