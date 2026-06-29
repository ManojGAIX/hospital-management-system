package com.hospital.dto;

import java.util.List;

import com.hospital.model.Invoice;
import com.hospital.model.InvoiceLineItem;

import lombok.Data;

@Data
public class InvoiceDetailsDTO {

    private Invoice invoice;
 
    private List<InvoiceLineItem> items;
}
