package com.sifeware.billsSplit.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryTotalDTO {
    private String category;
    private Double totalAmountPerCategory;
}
