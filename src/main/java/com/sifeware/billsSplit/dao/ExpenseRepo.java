package com.sifeware.billsSplit.dao;

import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sifeware.billsSplit.model.CategoryTotal;
import com.sifeware.billsSplit.model.Expense;

import java.util.List;
import java.util.Optional;

public interface ExpenseRepo extends JpaRepository<Expense, Long> {
    @NullMarked
    Optional<Expense> findById(Long id);

    @Query(value = """
        SELECT e.category AS category, SUM(e.amount) AS totalAmountPerCategory
        FROM expense e
        WHERE e.owner_id = :ownerId
        AND e.status = 'Paid'
        GROUP BY e.category
        """, nativeQuery = true)
    List<CategoryTotal> findCategoryTotalsByOwnerId(@Param("ownerId") Long ownerId);
}
