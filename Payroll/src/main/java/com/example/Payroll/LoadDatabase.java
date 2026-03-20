package com.example.Payroll;

import com.example.Payroll.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoadDatabase {

    private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);

    CommandLineRunner initDatabase(EmployeeRepository repository) {
        return argd -> {
            log.info("Preloading" + repository.save(new Employee("Abc xyz", "bdjdj")));
            log.info("Preloading" + repository.save(new Employee("T1jwk", "yeueuei")));

        };
    }
}
