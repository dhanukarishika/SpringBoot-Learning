package com.bridgelabz.springassignments;

import com.bridgelabz.springassignments.di.EmployeeBean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringAssignmentsApplication {
    private static final Logger logger = LoggerFactory.getLogger(SpringAssignmentsApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(SpringAssignmentsApplication.class, args);
    }

    // Spring supplies the EmployeeBean from its IoC container.
    @Bean
    CommandLineRunner showDependencyInjection(EmployeeBean employeeBean) {
        return args -> {
            employeeBean.setId(101);
            employeeBean.setName("Rishika Dhanuka");
            logger.info("Dependency Injection Demo: {}", employeeBean.showEmployeeDetails());
        };
    }
}
