package com.hospital.controller;

import com.hospital.dto.ProcedureBillDTO;
import com.hospital.model.ProcedureBill;
import com.hospital.model.ProcedureBillItem;
import com.hospital.repository.ProcedureBillItemRepository;
import com.hospital.repository.ProcedureBillRepository;
import com.hospital.service.ProcedureBillService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/procedure-bills")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class ProcedureBillController {

    private final ProcedureBillService service;

    private final ProcedureBillRepository billRepo;

    private final ProcedureBillItemRepository itemRepo;

    @PostMapping
    public ProcedureBill saveBill(
            @RequestBody ProcedureBillDTO dto) {

        return service.saveBill(dto);
    }

    @GetMapping
    public List<ProcedureBill> history() {

        return billRepo.findAll();
    }

    @GetMapping("/{id}")
    public Map<String, Object> getBill(
            @PathVariable Long id) {

        ProcedureBill bill =
                billRepo.findById(id)
                        .orElseThrow();

        List<ProcedureBillItem> items =
                itemRepo.findByBillId(id);

        Map<String, Object> map =
                new HashMap<>();

        map.put("bill", bill);

        map.put("items", items);

        return map;
    }
}