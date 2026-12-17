package com.hospital.dto;

import lombok.Data;

@Data
public class AdditionalChargeDTO {

    private String chargeName;
    private Double amount;
    private Double unitAmount;
    private Integer quantity;
    private Integer qty;

}