package org.jatin.Digital_Library.service;


import org.jatin.Digital_Library.Request.BookCreationRequest;
import org.jatin.Digital_Library.model.Author;
import org.jatin.Digital_Library.model.Book;
import org.jatin.Digital_Library.repository.AuthorRepository;
import org.jatin.Digital_Library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    BookRepository bookRepository;

    @Autowired
    AuthorRepository authorRepository;

    public Book createBookInDatabase(BookCreationRequest bookCreationRequest){

        Book book = Book.builder().bookId(bookCreationRequest.getBookId().bookName(bookCreationRequest.getBookName()))
                .price(bookCreationRequest.getBookPrice()).bookType(bookCreationRequest.getBookType())
                .publisher(bookCreationRequest.getPublisher()).description(bookCreationRequest.getDescription()).build();


        Author author = Author.builder().name(bookCreationRequest.getAuthorName().email(bookCreationRequest.getAuthorEmail())
                .mobileNo(bookCreationRequest.getAuthorMobile()).build();


        int bookUpdated = 0;
        boolean authorExists = false;
        try{
            Author dbAuthor = authorRepository.checkAuthor(author.getEmail(), author.getMobileNo());
            if(dbAuthor==null || dbAuthor.getName()==null || dbAuthor.getName().isEmpty()){

                int rows = authorRepository.createAuthor(author);

            }
            authorExists = true;
        }
        catch (Exception e){
            System.out.println(e);
            System.out.println("Going to create the author");
            authorExists = false;
        }

        try{
            if(!authorExists){
                int rows = authorRepository.createAuthor(author);

            }

            bookUpdated = bookRepository.createBookInDatabase(book);
        }
        catch(Exception e){
            System.out.println(e);
        }
        if(bookUpdated==0){
            return null;
        }
    return  book;
    }
}
