	package com.hospital.controller;
	
	import java.util.List;
	
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.*;
	
	import com.hospital.dto.AppointmentDTO;
import com.hospital.dto.AppointmentReceiptDTO;
import com.hospital.service.AppointmentService;
	
	import jakarta.validation.Valid;
	
	@RestController
	@RequestMapping("api/appointments")
	@CrossOrigin(origins = "http://localhost:5173")
	public class AppointmentController {
	
	    @Autowired
	    private AppointmentService service;
	
	    @PostMapping
	    public AppointmentDTO create(@Valid @RequestBody AppointmentDTO dto) {
	        return service.save(dto);
	    }
	
	    @GetMapping
	    public List<AppointmentDTO> getAll() {
	        return service.getAll();
	    }
	
	    @GetMapping("/{id}")
	    public AppointmentDTO get(@PathVariable Long id) {
	        return service.getById(id);
	    }
	
	    @PutMapping("/{id}")
	    public AppointmentDTO update(@PathVariable Long id,
	                                 @Valid @RequestBody AppointmentDTO dto) {
	        return service.update(id, dto);
	    }
	
	    @DeleteMapping("/{id}")
	    public String delete(@PathVariable Long id) {
	        service.delete(id);
	        return "Deleted";
	    }
	    
	    @GetMapping("/{appointmentId}/receipt")
	    public AppointmentReceiptDTO getReceipt(
	            @PathVariable Long appointmentId) {

	        return service.getReceipt(appointmentId);
	    }
	}