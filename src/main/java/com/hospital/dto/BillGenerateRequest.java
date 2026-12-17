package com.hospital.dto;

import java.util.List;

import lombok.Data;

@Data
public class BillGenerateRequest {

		private Long visitId;

	    private Long bedId;
	    
	    private Double subtotal;

	    private Double discount;

	    private List<AdditionalChargeDTO> additionalCharges;
	    
	    private String paymentMode;

	    private String idempotencyKey;
}
