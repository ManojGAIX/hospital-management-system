package com.hospital.dto;

import java.util.List;

public class PrescriptionResponseDTO {

    private Long id;
    private String notes;
    private List<PrescriptionItemResponseDTO> items;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	public List<PrescriptionItemResponseDTO> getItems() {
		return items;
	}
	public void setItems(List<PrescriptionItemResponseDTO> items) {
		this.items = items;
	}

    
    // getters & setters
}