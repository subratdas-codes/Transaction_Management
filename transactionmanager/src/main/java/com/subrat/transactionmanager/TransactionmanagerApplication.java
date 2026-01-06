package com.subrat.transactionmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.subrat.transactionmanager.entity")
@EnableJpaRepositories("com.subrat.transactionmanager.repository")
public class TransactionmanagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TransactionmanagerApplication.class, args);
    }
}
