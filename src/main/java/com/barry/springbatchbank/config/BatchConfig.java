package com.barry.springbatchbank.config;

import com.barry.springbatchbank.entities.BankTransaction;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;


@Configuration
@EnableBatchProcessing
public class BatchConfig {

    @Value("${input-file}")
    private Resource resource;

    @Bean
    public Job job(JobBuilderFactory jobBuilderFactory, Step step) {
        return jobBuilderFactory.get("LOAD-CSV-FILE")
                .start(step)
                .build();
    }

    @Bean
    public Step step(StepBuilderFactory stepBuilderFactory,
                        ItemReader<BankTransaction> reader,
                        ItemProcessor<BankTransaction, BankTransaction> processor,
                        ItemWriter<BankTransaction> writer) {
        return stepBuilderFactory.get("ETL-Transaction-File-Load")
                .<BankTransaction, BankTransaction>chunk(100)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public FlatFileItemReader<BankTransaction> flatFileReader() {
        FlatFileItemReader<BankTransaction> reader = new FlatFileItemReader<>();
        reader.setName("BANK-FILE-READER");
        reader.setLinesToSkip(1);
        reader.setResource(resource);
        reader.setLineMapper(lineMapper());
        return reader;
    }


    @Bean
    public LineMapper<BankTransaction> lineMapper() {
        DefaultLineMapper<BankTransaction> lineMapper = new DefaultLineMapper<>();
        DelimitedLineTokenizer tokenizer = new DelimitedLineTokenizer();
        tokenizer.setDelimiter(",");
        tokenizer.setStrict(false);
        tokenizer.setNames("id", "accountId", "strTransactionDate", "transactionType", "transactionAmount");
        BeanWrapperFieldSetMapper<BankTransaction> mapper = new BeanWrapperFieldSetMapper<>();
        mapper.setTargetType(BankTransaction.class);
        lineMapper.setLineTokenizer(tokenizer);
        lineMapper.setFieldSetMapper(mapper);
        return lineMapper;
    }

}
