package com.sifeware.billsSplit.dto;

import lombok.Data;

@Data
public class BillAddDTO {
    private String description;
    private Double amount;
    private String date;
    private String status;
    private Long ownerId;
}
