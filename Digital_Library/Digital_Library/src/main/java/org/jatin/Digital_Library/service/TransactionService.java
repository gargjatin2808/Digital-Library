package org.jatin.Digital_Library.service;

import org.jatin.Digital_Library.Request.BookTransactionRequest;
import org.jatin.Digital_Library.model.Book;
import org.jatin.Digital_Library.model.Transaction;
import org.jatin.Digital_Library.repository.BookRepository;
import org.jatin.Digital_Library.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;

public class TransactionService {

    @Autowired
    TransactionRepository transactionRepository;

    @Autowired
    BookRepository bookRepository;

    public Transaction createTransaction(BookTransactionRequest bookTransactionRequest){
        int row = transactionRepository.issueBookToStudent(request);
        if(row<=0){
            return null;
        }

        Book book = bookRepository.findBookById(request.getBookId());
        Transaction transaction = new Transaction();
        transaction.setBook(book);
        return transaction;
    }
}
