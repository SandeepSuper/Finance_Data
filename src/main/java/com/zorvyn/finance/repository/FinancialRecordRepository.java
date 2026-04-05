package com.zorvyn.finance.repository;

import com.zorvyn.finance.entity.FinancialRecord;
import com.zorvyn.finance.entity.RecordType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long>, JpaSpecificationExecutor<FinancialRecord> {
    
    @Query("SELECT COALESCE(SUM(f.amount), 0) FROM FinancialRecord f WHERE f.type = :type")
    BigDecimal sumAmountByType(@Param("type") RecordType type);

    @Query("SELECT f.category, SUM(f.amount) FROM FinancialRecord f GROUP BY f.category")
    List<Object[]> sumAmountByCategory();

    @Query("SELECT EXTRACT(YEAR FROM f.date) as yr, EXTRACT(MONTH FROM f.date) as mth, SUM(f.amount) FROM FinancialRecord f WHERE f.type = :type GROUP BY EXTRACT(YEAR FROM f.date), EXTRACT(MONTH FROM f.date) ORDER BY yr, mth")
    List<Object[]> monthlyTrendByType(@Param("type") RecordType type);
}
