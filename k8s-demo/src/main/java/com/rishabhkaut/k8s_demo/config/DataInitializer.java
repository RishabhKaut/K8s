package com.rishabhkaut.k8s_demo.config;

import com.rishabhkaut.k8s_demo.model.Employee;
import com.rishabhkaut.k8s_demo.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/**
 * Seeds the database with sample product data on first startup.
 * Skips seeding if data already exists (idempotent).
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public void run(String... args) {
        if (employeeRepository.count() > 0) {
            logger.info("Database already has {} employees. Skipping seed.", employeeRepository.count());
            return;
        }

        logger.info("Seeding database with sample products...");

        List<Employee> employees = List.of(
                new Employee(1L,"John","IT"),
                new Employee(2L,"Sam","HR"),
                new Employee(3L,"David","Finance"),
                new Employee(4L,"Peter","Admin"),
                new Employee(5L,"Alex","IT")
        );

        employeeRepository.saveAll(employees);
        logger.info("Successfully seeded {} employees into database.", employees.size());
    }
}