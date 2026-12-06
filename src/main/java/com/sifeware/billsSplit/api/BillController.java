package com.sifeware.billsSplit.api;

import org.springframework.web.bind.annotation.*;

import com.sifeware.billsSplit.dto.BillAddDTO;
import com.sifeware.billsSplit.model.Bill;
import com.sifeware.billsSplit.service.BillService;

import java.util.List;

@RestController
@RequestMapping("/bill")
public class BillController {

    private final BillService billService;

    public BillController(BillService billService) {
        this.billService = billService;
    }

    @GetMapping("/all")
    public List<Bill> getAllBills() {
        return billService.getAllBills();
    }

    @GetMapping("/{id}")
    public Bill getBillById(@PathVariable Long id) {
        return billService.getBillById(id);
    }

    @PostMapping("/save")
    public Bill saveBill(@RequestBody BillAddDTO billAddDto) {
        return billService.saveBill(billAddDto);
    }

    @PutMapping("/update/{id}")
    public Bill updateBill(@PathVariable Long id, @RequestBody BillAddDTO billAddDto) {
        return billService.updateBill(id, billAddDto);
    }
}
