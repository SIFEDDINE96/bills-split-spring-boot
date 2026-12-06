package com.sifeware.billsSplit.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class UserGetDTO {
    private Long id;
    private String username;
    private Double totalPaidAmount;
}
