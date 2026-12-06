package com.sifeware.billsSplit.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.sifeware.billsSplit.dto.BillAddDTO;
import com.sifeware.billsSplit.model.Bill;

@Mapper
public interface BillMapper {
    BillMapper INSTANCE = Mappers.getMapper(BillMapper.class);

    BillAddDTO toBillAddDto(Bill bill);
    Bill toBill(BillAddDTO billAddDto);
}
