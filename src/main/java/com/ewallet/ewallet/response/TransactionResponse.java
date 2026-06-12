package com.ewallet.ewallet.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class TransactionResponse {
    private String transactionId;
    private String status;
    private String message;
    private Long fromAccount;
    private Long toAccount;
    private Double amount;
    private LocalDateTime timestamp;
}
