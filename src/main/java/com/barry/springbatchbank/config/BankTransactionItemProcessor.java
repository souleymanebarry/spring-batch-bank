package com.barry.springbatchbank.config;

import com.barry.springbatchbank.entities.BankTransaction;
import lombok.extern.log4j.Log4j2;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static java.time.format.DateTimeFormatter.ofPattern;

@Component
@Log4j2
public class BankTransactionItemProcessor implements ItemProcessor<BankTransaction, BankTransaction> {

    private static final DateTimeFormatter FORMATTER = ofPattern("dd/MM/yyyy-HH:mm");

    @Nullable
    @Override
    public BankTransaction process(@NonNull BankTransaction bankTransaction) {
        try {
        bankTransaction.setTransactionDate(LocalDateTime.parse(bankTransaction.getStrTransactionDate(), FORMATTER));
          log.debug("Processed transaction id={}", bankTransaction.getId());
          return bankTransaction;
        } catch (Exception e) {
            log.warn("Skipping invalid record id={} date={}",
                    bankTransaction.getId(),
                    bankTransaction.getStrTransactionDate());

            return null; // Spring Batch ignore automatiquement
        }

    }
}
