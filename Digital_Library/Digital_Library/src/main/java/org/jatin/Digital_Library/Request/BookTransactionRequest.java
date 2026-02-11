package org.jatin.Digital_Library.Request;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookTransactionRequest {

    int studentId;
    int bookId;
    String amount;
    String requestType;
}
