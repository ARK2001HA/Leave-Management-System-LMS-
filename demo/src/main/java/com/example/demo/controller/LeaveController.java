package com.example.demo.controller;

import com.example.demo.dto.LeaveRequestDTO;
import com.example.demo.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leave")
@RequiredArgsConstructor
public class LeaveController {
    private final LeaveService leaveService;

    @PostMapping("/apply")
    public String applyLeave(@RequestBody LeaveRequestDTO dto){
        return leaveService.applyLeave(dto);
    }
}
