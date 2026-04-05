package com.zorvyn.finance.controller;

import com.zorvyn.finance.dto.FinanceRecordDto;
import com.zorvyn.finance.entity.RecordType;
import com.zorvyn.finance.service.FinanceService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/records")
public class FinanceController {
    @Autowired
    private FinanceService financeService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'VIEWER')")
    public ResponseEntity<Page<FinanceRecordDto>> getRecords(
            @RequestParam(required = false) RecordType type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate,
            @org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        return ResponseEntity.ok(financeService.getRecords(type, category, startDate, endDate, pageable));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FinanceRecordDto> createRecord(
            @Valid @RequestBody FinanceRecordDto dto, 
            Authentication authentication) {
        return ResponseEntity.ok(financeService.createRecord(dto, authentication.getName()));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FinanceRecordDto> updateRecord(
            @PathVariable Long id, 
            @Valid @RequestBody FinanceRecordDto dto) {
        return ResponseEntity.ok(financeService.updateRecord(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteRecord(@PathVariable Long id) {
        financeService.deleteRecord(id);
        return ResponseEntity.ok().build();
    }
}
