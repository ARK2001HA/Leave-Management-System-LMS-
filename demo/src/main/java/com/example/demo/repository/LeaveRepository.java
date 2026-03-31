package com.example.demo.repository;

import com.example.demo.entity.Leave;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface LeaveRepository extends JpaRepository<Leave,Long> {
    List<Leave> findByUserId(Long userId);

    boolean
    existsByUserIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            Long userId, LocalDate end, LocalDate start
    );
}
