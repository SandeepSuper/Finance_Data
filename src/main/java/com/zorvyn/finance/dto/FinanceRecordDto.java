package com.zorvyn.finance.dto;

import com.zorvyn.finance.entity.RecordType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class FinanceRecordDto {
    private Long id;

    @NotNull
    private BigDecimal amount;

    @NotNull
    private RecordType type;

    @NotNull
    private String category;

    @NotNull
    private LocalDate date;

    private String description;
    private String createdBy;
}
