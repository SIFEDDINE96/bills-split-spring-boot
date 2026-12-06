package com.sifeware.billsSplit.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sifeware.billsSplit.dao.BillRepo;
import com.sifeware.billsSplit.dao.UserRepo;
import com.sifeware.billsSplit.dto.BillAddDTO;
import com.sifeware.billsSplit.model.Bill;
import com.sifeware.billsSplit.model.User;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {

    private final BillRepo billRepo;
    private final UserRepo userRepo;

    public BillService(BillRepo billRepo, UserRepo userRepo) {
        this.billRepo = billRepo;
        this.userRepo = userRepo;
    }

    public List<Bill> getAllBills() {
        return billRepo.findAll();
    }

    public Bill getBillById(Long id) {
        return billRepo.findById(id).orElseThrow();
    }

    public Bill saveBill(BillAddDTO billAddDto) {
        Optional<User> owner = userRepo.findById(billAddDto.getOwnerId());

        if (owner.isPresent()) {
            Bill bill = Bill.builder()
                    .description(billAddDto.getDescription())
                    .amount(billAddDto.getAmount())
                    .date(billAddDto.getDate())
                    .status(billAddDto.getStatus())
                    .ownerId(billAddDto.getOwnerId())
                    .build();
            return billRepo.save(bill);
        } else {
            throw new RuntimeException("User not found");
        }
    }

    @Transactional
    public Bill updateBill(Long id, BillAddDTO billAddDto) {
        Bill bill = billRepo.findById(id).orElseThrow(() -> new IllegalStateException("The bill with the id : " + id + " does not exist"));

        bill.setDescription(billAddDto.getDescription());
        bill.setAmount(billAddDto.getAmount());
        bill.setDate(billAddDto.getDate());
        bill.setStatus(billAddDto.getStatus());
        return billRepo.save(bill);
    }
}
