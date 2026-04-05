package com.zorvyn.finance.config;

import com.zorvyn.finance.entity.FinancialRecord;
import com.zorvyn.finance.entity.RecordType;
import com.zorvyn.finance.entity.Role;
import com.zorvyn.finance.entity.User;
import com.zorvyn.finance.repository.FinancialRecordRepository;
import com.zorvyn.finance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    UserRepository userRepository;

    @Autowired
    FinancialRecordRepository recordRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User admin = User.builder().name("Admin User").email("admin@fin.com").password(passwordEncoder.encode("admin123")).role(Role.ADMIN).active(true).build();
            User analyst = User.builder().name("Analyst User").email("analyst@fin.com").password(passwordEncoder.encode("analyst123")).role(Role.ANALYST).active(true).build();
            User viewer = User.builder().name("Viewer User").email("viewer@fin.com").password(passwordEncoder.encode("viewer123")).role(Role.VIEWER).active(true).build();
            
            userRepository.save(admin);
            userRepository.save(analyst);
            userRepository.save(viewer);

            FinancialRecord r1 = FinancialRecord.builder().amount(new BigDecimal("5000.00")).type(RecordType.INCOME).category("Salary").date(LocalDate.now().minusDays(5)).description("Monthly Salary").createdBy(admin).build();
            FinancialRecord r2 = FinancialRecord.builder().amount(new BigDecimal("150.00")).type(RecordType.EXPENSE).category("Groceries").date(LocalDate.now().minusDays(2)).description("Walmart").createdBy(admin).build();
            FinancialRecord r3 = FinancialRecord.builder().amount(new BigDecimal("1000.00")).type(RecordType.INCOME).category("Bonus").date(LocalDate.now().minusDays(15)).description("Performance Bonus").createdBy(admin).build();
            FinancialRecord r4 = FinancialRecord.builder().amount(new BigDecimal("60.00")).type(RecordType.EXPENSE).category("Utilities").date(LocalDate.now()).description("Internet Bill").createdBy(admin).build();

            recordRepository.save(r1);
            recordRepository.save(r2);
            recordRepository.save(r3);
            recordRepository.save(r4);
        }
    }
}
