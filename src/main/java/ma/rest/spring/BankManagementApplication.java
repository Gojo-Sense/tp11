package ma.rest.spring;

import ma.rest.spring.entities.Account;
import ma.rest.spring.entities.AccountType;
import ma.rest.spring.repositories.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;


import java.util.Date;

@SpringBootApplication
public class BankManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(BankManagementApplication.class, args);
    }

    @Bean
    CommandLineRunner start(AccountRepository accountRepository, RepositoryRestConfiguration restConfiguration) {
        return args -> {
            restConfiguration.exposeIdsFor(Account.class);
            // Initialize accounts
            accountRepository.save(new Account(null, Math.random()*9000, new Date(), AccountType.SAVINGS));
            accountRepository.save(new Account(null, Math.random()*9000, new Date(), AccountType.CHECKING));
            accountRepository.save(new Account(null, Math.random()*9000, new Date(), AccountType.SAVINGS));
        };
    }
}