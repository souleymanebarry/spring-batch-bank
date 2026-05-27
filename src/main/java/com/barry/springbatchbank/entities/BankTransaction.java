package com.barry.springbatchbank.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder @ToString
@Entity
public class BankTransaction {

    @Id
    private Long id;
    private Long accountId;
    private LocalDateTime transactionDate;
    @Transient
    private String strTransactionDate;
    private String transactionType;
    private Double transactionAmount;
}
