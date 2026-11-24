package com.hostel;

import com.hostel.dto.HostelStudentDTO;
import com.hostel.repository.HostelRepository;
import com.hostel.service.HostelService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDate;

@SpringBootApplication
public class HostelApplication {
    public static void main(String[] args) {
        SpringApplication.run(HostelApplication.class, args);
    }

    /** Seeds a few rows into the database on first start only. */
    @Bean
    CommandLineRunner seed(HostelRepository repo, HostelService service) {
        return args -> {
            if (repo.count() > 0) return;
            service.create(new HostelStudentDTO(null, "Ramesh Kumar", "A-101", LocalDate.of(2026, 6, 10), new BigDecimal("60000"), null));
            service.create(new HostelStudentDTO(null, "Sneha Rao", "A-102", LocalDate.of(2026, 6, 12), new BigDecimal("35000"), null));
            service.create(new HostelStudentDTO(null, "Arjun Shetty", "B-201", LocalDate.of(2026, 7, 1), new BigDecimal("20000"), null));
            service.create(new HostelStudentDTO(null, "Divya Nayak", "A-101", LocalDate.of(2026, 7, 15), new BigDecimal("45000"), null));
            service.create(new HostelStudentDTO(null, "Kiran Bhat", "B-202", LocalDate.of(2026, 8, 5), new BigDecimal("55000"), null));
        };
    }
}
