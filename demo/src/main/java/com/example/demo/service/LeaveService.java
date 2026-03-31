package com.example.demo.service;

import com.example.demo.dto.LeaveRequestDTO;
import com.example.demo.entity.Leave;
import com.example.demo.entity.User;
import com.example.demo.enums.*;
import com.example.demo.repository.LeaveRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LeaveService {
    private final LeaveRepository leaveRepo;
    private final UserRepository userRepo;

    public String applyLeave(LeaveRequestDTO dto)
    {
        User user = userRepo.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found"));
        if (dto.getStartDate().isBefore(java.time.LocalDate.now())){
            return "Backdated leave not allowed";
        }

        boolean overlap = leaveRepo.existsByUserIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(dto.getUserId(), dto.getEndDate(), dto.getStartDate());
        if (overlap)
        {
            return "Leave overlap exists";
        }

        int days = (int) (dto.getEndDate().toEpochDay() - dto.getStartDate().toEpochDay() + 1);
        switch(dto.getLeaveType()){
            case SICK -> {
                if (user.getSick() < days) return "Insufficient sick Leave";
                user.setSick(user.getSick() - days);
            }
            case CASUAL -> {
                if (user.getCasual() < days) return "Insufficient casual Leave";
                user.setCasual(user.getCasual() - days);
            }
            case EARNED -> {
                if (user.getEarned() < days) return "Insufficient earned Leave";
                user.setEarned(user.getEarned() - days);
            }
        }

        Leave leave = new Leave();
        leave.setUser(user);
        leave.setLeaveType(dto.getLeaveType());
        leave.setStartDate(dto.getStartDate());
        leave.setEndDate(dto.getEndDate());
        leave.setReason(dto.getReason());

        leaveRepo.save(leave);
        userRepo.save(user);

        return "Leave applied successfully";
    }
}
