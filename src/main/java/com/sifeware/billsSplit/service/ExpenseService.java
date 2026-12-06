package com.sifeware.billsSplit.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sifeware.billsSplit.dao.ExpenseRepo;
import com.sifeware.billsSplit.dao.UserRepo;
import com.sifeware.billsSplit.dto.CategoryTotalDTO;
import com.sifeware.billsSplit.dto.ExpenseAddDTO;
import com.sifeware.billsSplit.model.Expense;
import com.sifeware.billsSplit.model.User;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpenseRepo expenseRepo ;
    private final UserRepo userRepo;

    public ExpenseService(ExpenseRepo expenseRepo, UserRepo userRepo) {
        this.expenseRepo = expenseRepo;
        this.userRepo = userRepo;
    }

    public List<Expense> getAllExpenses() {
        return expenseRepo.findAll();
    }

    public Expense getExpenseById(Long id) {
        return expenseRepo.findById(id).orElseThrow();
    }

    public Expense saveExpense(ExpenseAddDTO expenseAddDto) {
        Optional<User> owner = userRepo.findById(expenseAddDto.getOwnerId());

        if (owner.isPresent()) {
            Expense expense = Expense.builder()
                    .description(expenseAddDto.getDescription())
                    .amount(expenseAddDto.getAmount())
                    .category(expenseAddDto.getCategory())
                    .date(expenseAddDto.getDate())
                    .status(expenseAddDto.getStatus())
                    .ownerId(expenseAddDto.getOwnerId())
                    .build();
            return expenseRepo.save(expense);
        } else {
            throw new RuntimeException("User not found");
        }
    }

    @Transactional
    public Expense updateExpense(Long id, ExpenseAddDTO expenseAddDto) {
        Expense expense = expenseRepo.findById(id).orElseThrow(() -> new IllegalStateException("The bill with the id : " + id + " does not exist"));

        expense.setDescription(expenseAddDto.getDescription());
        expense.setAmount(expenseAddDto.getAmount());
        expense.setCategory(expenseAddDto.getCategory());
        expense.setDate(expenseAddDto.getDate());
        expense.setStatus(expenseAddDto.getStatus());
        return expenseRepo.save(expense);
    }

    public List<CategoryTotalDTO> getCategoryTotalsByOwner(Long ownerId) {
        return expenseRepo.findCategoryTotalsByOwnerId(ownerId)
                .stream()
                .map(c -> new CategoryTotalDTO(
                        c.getCategory(),
                        c.getTotalAmountPerCategory()
                ))
                .collect(Collectors.toList());
    }
}
