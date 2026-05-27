package com.barry.springbatchbank.config;

import com.barry.springbatchbank.repositories.BankTransactionRepository;
import com.barry.springbatchbank.entities.BankTransaction;
import lombok.extern.log4j.Log4j2;
import org.springframework.lang.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.List;

@Component
@RequiredArgsConstructor
@Log4j2
public class BankTransactionWriter implements ItemWriter<BankTransaction> {

    private final BankTransactionRepository bankTransactionRepository;
    private final EntityManager entityManager;

    @Override
    public void write(@NonNull List<? extends BankTransaction> bankTransactions)  {
        log.info("Writing chunk of {} items", bankTransactions.size());
        bankTransactionRepository.saveAllAndFlush(bankTransactions);
        entityManager.flush();
        entityManager.clear();
        log.debug("Chunk persisted successfully");
    }
}
