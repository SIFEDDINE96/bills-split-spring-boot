package com.sifeware.billsSplit.dto;

import lombok.Data;

@Data
public class ExpenseAddDTO {
    private String description;
    private Double amount;
    private String category;
    private String date;
    private String status;
    private Long ownerId;
}
