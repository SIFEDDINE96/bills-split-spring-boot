package com.sifeware.billsSplit.service;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.sifeware.billsSplit.dao.BillRepo;
import com.sifeware.billsSplit.dao.UserRepo;
import com.sifeware.billsSplit.dto.UserGetDTO;
import com.sifeware.billsSplit.mapper.UserMapper;
import com.sifeware.billsSplit.model.User;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepo userRepo;
    private final BillRepo billRepo;
    private final UserMapper userMapper;

    public UserService(UserRepo userRepo, UserMapper userMapper, BillRepo billRepo) {
        this.userRepo = userRepo;
        this.userMapper = userMapper;
        this.billRepo = billRepo;
    }

    public List<UserGetDTO> getAllUsers() {
        Map<Long, Double> paidAmountByOwner = billRepo
                .sumPaidAmountGroupedByOwner()
                .stream()
                .collect(Collectors.toMap(
                        row -> (Long) row[0],
                        row -> (Double) row[1]
                ));

        return userRepo.findAll()
                .stream()
                .map(user -> {
                    UserGetDTO dto = userMapper.toUserGetDTO(user);
                    dto.setTotalPaidAmount(paidAmountByOwner.getOrDefault(user.getId(), 0.0));
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public ResponseEntity<UserGetDTO> getMe(UserDetails userDetails) {
        User user = userRepo.findByUsername(userDetails.getUsername())
                .orElseThrow();
        return ResponseEntity.ok(userMapper.toUserGetDTO(user));
    }
}
