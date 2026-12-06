package com.sifeware.billsSplit.model;

import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class LoginRQ {
    private String username;
    private String password;
}
