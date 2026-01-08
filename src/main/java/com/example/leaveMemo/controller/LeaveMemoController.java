package com.example.leaveMemo.controller;

import com.example.leaveMemo.dto.LeaveMemoDto;
import com.example.leaveMemo.service.LeaveMemoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/leave-memos")
public class LeaveMemoController {

    private final LeaveMemoService leaveMemoService;

    public LeaveMemoController(LeaveMemoService leaveMemoService) {
        this.leaveMemoService = leaveMemoService;
    }

    @PostMapping
    public ResponseEntity<LeaveMemoDto> createLeaveMemo(@Valid @RequestBody LeaveMemoDto requestDto) {
        LeaveMemoDto responseDto = leaveMemoService.createLeaveMemo(requestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }

    @GetMapping("/type")
    public ResponseEntity<LeaveMemoDto> getAllLeaveMemosByType(@RequestParam("memoType") String memoType){
        LeaveMemoDto memos = leaveMemoService.getLeaveMemoByType(memoType);
        return ResponseEntity.ok(memos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LeaveMemoDto> updateLeaveMemo(@PathVariable Long id, @Valid @RequestBody LeaveMemoDto requestDto) {
        LeaveMemoDto responseDto = leaveMemoService.updateLeaveMemo(id, requestDto);
        return ResponseEntity.ok(responseDto);
    }

}
