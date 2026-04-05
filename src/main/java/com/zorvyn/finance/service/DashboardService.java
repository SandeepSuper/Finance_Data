package com.zorvyn.finance.service;

import com.zorvyn.finance.dto.DashboardSummaryDto;
import com.zorvyn.finance.entity.RecordType;
import com.zorvyn.finance.repository.FinancialRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    @Autowired
    private FinancialRecordRepository recordRepository;

    public DashboardSummaryDto getSummary() {
        BigDecimal totalIncome = recordRepository.sumAmountByType(RecordType.INCOME);
        if(totalIncome == null) totalIncome = BigDecimal.ZERO;
        
        BigDecimal totalExpense = recordRepository.sumAmountByType(RecordType.EXPENSE);
        if(totalExpense == null) totalExpense = BigDecimal.ZERO;
        
        BigDecimal netBalance = totalIncome.subtract(totalExpense);

        List<Object[]> catData = recordRepository.sumAmountByCategory();
        List<DashboardSummaryDto.CategoryTotalDto> categoryTotals = catData.stream().map(o -> {
            DashboardSummaryDto.CategoryTotalDto dto = new DashboardSummaryDto.CategoryTotalDto();
            dto.setCategory((String) o[0]);
            dto.setTotal((BigDecimal) o[1]);
            return dto;
        }).collect(Collectors.toList());

        List<Object[]> monthData = recordRepository.monthlyTrendByType(RecordType.EXPENSE);
        List<DashboardSummaryDto.MonthlyTrendDto> monthlyTrends = monthData.stream().map(Math -> {
            DashboardSummaryDto.MonthlyTrendDto dto = new DashboardSummaryDto.MonthlyTrendDto();
            dto.setYear(((Number) Math[0]).intValue());
            dto.setMonth(((Number) Math[1]).intValue());
            dto.setTotal((BigDecimal) Math[2]);
            return dto;
        }).collect(Collectors.toList());

        DashboardSummaryDto summary = new DashboardSummaryDto();
        summary.setTotalIncome(totalIncome);
        summary.setTotalExpense(totalExpense);
        summary.setNetBalance(netBalance);
        summary.setCategoryTotals(categoryTotals);
        summary.setMonthlyTrends(monthlyTrends);
        return summary;
    }
}
