package com.bluewhale.financialcycle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing // JPA Auditing 활성화
@SpringBootApplication
public class FinancialCycleApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinancialCycleApplication.class, args);
    }

}
