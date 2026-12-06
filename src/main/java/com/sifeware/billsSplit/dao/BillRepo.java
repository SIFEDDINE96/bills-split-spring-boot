package com.sifeware.billsSplit.dao;

import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sifeware.billsSplit.model.Bill;

import java.util.List;
import java.util.Optional;

public interface BillRepo extends JpaRepository<Bill, Long> {
    @NullMarked
    Optional<Bill> findById(Long id);

    @Query("SELECT b.ownerId, SUM(b.amount) FROM Bill b WHERE b.status = 'Paid' GROUP BY b.ownerId")
    List<Object[]> sumPaidAmountGroupedByOwner();
}
