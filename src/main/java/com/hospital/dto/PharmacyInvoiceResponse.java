package com.hospital.dto;

import java.util.List;

import com.hospital.model.PharmacySale;
import com.hospital.model.PharmacySaleItem;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PharmacyInvoiceResponse {

    private PharmacySale invoice;

    private List<PharmacySaleItem> items;
}
