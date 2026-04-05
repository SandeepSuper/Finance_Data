package com.zorvyn.finance.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class DashboardSummaryDto {
    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private BigDecimal netBalance;
    private List<CategoryTotalDto> categoryTotals;
    private List<MonthlyTrendDto> monthlyTrends;

    @Data
    public static class CategoryTotalDto {
        private String category;
        private BigDecimal total;
    }

    @Data
    public static class MonthlyTrendDto {
        private int year;
        private int month;
        private BigDecimal total;
    }
}
