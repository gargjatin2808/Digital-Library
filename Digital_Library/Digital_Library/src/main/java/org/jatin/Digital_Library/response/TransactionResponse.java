package org.jatin.Digital_Library.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor@NoArgsConstructor
public class TransactionResponse {

    private String transactionType;
    private String bookName;
}
