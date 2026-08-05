package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.model.HrDepartment;
import com.hospital.model.HrDesignation;
import com.hospital.model.HrEmployee;
import com.hospital.model.HrHoliday;
import com.hospital.model.HrEmployeeDocument;
import com.hospital.model.HrAttendance;
import com.hospital.model.HrLeaveRequest;
import com.hospital.service.HrService;
import com.hospital.service.HrService.HrDashboard;

@RestController
@RequestMapping("/api/hr")
@CrossOrigin(origins = "http://localhost:5173")
public class HrController {
    @Autowired private HrService hrService;

    @GetMapping("/dashboard")
    public HrDashboard dashboard() { return hrService.getDashboard(); }

    @GetMapping("/employees")
    public List<HrEmployee> employees() { return hrService.getEmployees(); }

    @PostMapping("/employees")
    public HrEmployee createEmployee(@RequestBody HrEmployee employee) { return hrService.createEmployee(employee); }

    @PutMapping("/employees/{id}")
    public HrEmployee updateEmployee(@PathVariable Long id, @RequestBody HrEmployee employee) { return hrService.updateEmployee(id, employee); }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        hrService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/departments")
    public List<HrDepartment> departments() { return hrService.getDepartments(); }

    @PostMapping("/departments")
    public HrDepartment createDepartment(@RequestBody HrDepartment department) { return hrService.createDepartment(department); }

    @PutMapping("/departments/{id}")
    public HrDepartment updateDepartment(@PathVariable Long id, @RequestBody HrDepartment department) { return hrService.updateDepartment(id, department); }

    @DeleteMapping("/departments/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id) {
        hrService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/designations")
    public List<HrDesignation> designations() { return hrService.getDesignations(); }

    @PostMapping("/designations")
    public HrDesignation createDesignation(@RequestBody HrDesignation designation) { return hrService.createDesignation(designation); }

    @PutMapping("/designations/{id}")
    public HrDesignation updateDesignation(@PathVariable Long id, @RequestBody HrDesignation designation) { return hrService.updateDesignation(id, designation); }

    @DeleteMapping("/designations/{id}")
    public ResponseEntity<Void> deleteDesignation(@PathVariable Long id) {
        hrService.deleteDesignation(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/attendance")
    public List<List<Object>> attendance() { return hrService.getAttendanceRows(); }

    @PostMapping("/attendance")
    public HrAttendance createAttendance(@RequestBody HrAttendance attendance) {
        return hrService.createAttendance(attendance);
    }

    @GetMapping("/leaves")
    public List<List<Object>> leaves() { return hrService.getLeaveRows(); }


    @PostMapping("/leaves")
    public HrLeaveRequest createLeave(@RequestBody HrLeaveRequest leave) { return hrService.createLeave(leave); }

    @PutMapping("/leaves/{requestNo}/{approver}/{status}")
    public HrLeaveRequest updateLeaveStatus(@PathVariable String requestNo, @PathVariable String approver, @PathVariable String status) { return hrService.updateLeaveStatus(requestNo, approver, status); }
    @GetMapping("/shifts")
    public List<List<Object>> shifts() { return hrService.getShiftRows(); }

    @GetMapping("/holidays")
    public List<List<Object>> holidays() { return hrService.getHolidayRows(); }

    @GetMapping("/payroll")
    public List<List<Object>> payroll() { return hrService.getPayrollRows(); }

    @PostMapping("/payroll/generate")
    public List<List<Object>> generatePayroll() { return hrService.generatePayroll(); }

    @PostMapping("/documents")
    public HrEmployee uploadDocument(@RequestBody HrEmployeeDocument document) { return hrService.uploadDocument(document); }

    @GetMapping("/roles")
    public List<List<Object>> roles() { return hrService.getRoleRows(); }
}


