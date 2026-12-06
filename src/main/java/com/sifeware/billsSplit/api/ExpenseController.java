package com.sifeware.billsSplit.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sifeware.billsSplit.dto.BillAddDTO;
import com.sifeware.billsSplit.dto.CategoryTotalDTO;
import com.sifeware.billsSplit.dto.ExpenseAddDTO;
import com.sifeware.billsSplit.model.Bill;
import com.sifeware.billsSplit.model.Expense;
import com.sifeware.billsSplit.service.BillService;
import com.sifeware.billsSplit.service.ExpenseService;

import java.util.List;

@RestController
@RequestMapping("/expense")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping("/all")
    public List<Expense> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    @GetMapping("/{id}")
    public Expense getExpenseById(@PathVariable Long id) {
        return expenseService.getExpenseById(id);
    }

    @PostMapping("/save")
    public Expense saveExpense(@RequestBody ExpenseAddDTO expenseAddDTO) {
        return expenseService.saveExpense(expenseAddDTO);
    }

    @PutMapping("/update/{id}")
    public Expense updateExpense(@PathVariable Long id, @RequestBody ExpenseAddDTO expenseAddDTO) {
        return expenseService.updateExpense(id, expenseAddDTO);
    }

    @GetMapping("/categories/{ownerId}")
    public ResponseEntity<List<CategoryTotalDTO>> getCategoryTotals(
            @PathVariable Long ownerId) {
        return ResponseEntity.ok(expenseService.getCategoryTotalsByOwner(ownerId));
    }
}
