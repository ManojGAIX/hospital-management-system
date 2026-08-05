package com.hospital.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.exceptionHandler.ResourceNotFoundException;
import com.hospital.model.HrAttendance;
import com.hospital.model.HrDepartment;
import com.hospital.model.HrDesignation;
import com.hospital.model.HrEmployee;
import com.hospital.model.HrEmployeeDocument;
import com.hospital.model.HrHoliday;
import com.hospital.model.HrLeaveRequest;
import com.hospital.model.HrPayroll;
import com.hospital.model.HrRole;
import com.hospital.model.HrShift;
import com.hospital.repository.HrAttendanceRepository;
import com.hospital.repository.HrDepartmentRepository;
import com.hospital.repository.HrDesignationRepository;
import com.hospital.repository.HrEmployeeRepository;
import com.hospital.repository.HrEmployeeDocumentRepository;
import com.hospital.repository.HrHolidayRepository;
import com.hospital.repository.HrLeaveRequestRepository;
import com.hospital.repository.HrPayrollRepository;
import com.hospital.repository.HrRoleRepository;
import com.hospital.repository.HrShiftRepository;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;

@Service
public class HrService {
    @Autowired private HrEmployeeRepository employeeRepo;
    @Autowired private HrEmployeeDocumentRepository documentRepo;
    @Autowired private HrDepartmentRepository departmentRepo;
    @Autowired private HrDesignationRepository designationRepo;
    @Autowired private HrAttendanceRepository attendanceRepo;
    @Autowired private HrLeaveRequestRepository leaveRepo;
    @Autowired private HrShiftRepository shiftRepo;
    @Autowired private HrHolidayRepository holidayRepo;
    @Autowired private HrPayrollRepository payrollRepo;
    @Autowired private HrRoleRepository roleRepo;

    @PostConstruct
    @Transactional
    public void seedDefaults() {
        seedDepartments();
        seedDesignations();
        seedEmployees();
        seedAttendance();
        seedLeaves();
        seedShifts();
        seedHolidays();
        seedPayroll();
        seedRoles();
    }

    public List<HrEmployee> getEmployees() { return employeeRepo.findAll(); }

    public HrEmployee createEmployee(HrEmployee employee) {
        if (employee.getEmployeeId() == null || employee.getEmployeeId().isBlank()) {
            employee.setEmployeeId(nextEmployeeCode());
        }
        if (employee.getDocuments() == null) employee.setDocuments(new ArrayList<>());
        return employeeRepo.save(employee);
    }

    public HrEmployee updateEmployee(Long id, HrEmployee employee) {
        if (!employeeRepo.existsById(id)) throw new ResourceNotFoundException("Employee not found: " + id);
        employee.setId(id);
        if (employee.getDocuments() == null) employee.setDocuments(new ArrayList<>());
        return employeeRepo.save(employee);
    }

    public void deleteEmployee(Long id) { employeeRepo.deleteById(id); }

    public List<HrDepartment> getDepartments() { return departmentRepo.findAll(); }
    public HrDepartment createDepartment(HrDepartment department) {
        if (department.getEmployees() == null) department.setEmployees(0);
        return departmentRepo.save(department);
    }
    public HrDepartment updateDepartment(Long id, HrDepartment department) {
        department.setId(id);
        return departmentRepo.save(department);
    }
    public void deleteDepartment(Long id) { departmentRepo.deleteById(id); }

    public List<HrDesignation> getDesignations() { return designationRepo.findAll(); }
    public HrDesignation createDesignation(HrDesignation designation) { return designationRepo.save(designation); }
    public HrDesignation updateDesignation(Long id, HrDesignation designation) {
        designation.setId(id);
        return designationRepo.save(designation);
    }
    public void deleteDesignation(Long id) { designationRepo.deleteById(id); }

    public HrAttendance createAttendance(HrAttendance attendance) {
        if (attendance.getAttendanceDate() == null) attendance.setAttendanceDate(LocalDate.now());
        attendanceRepo.findFirstByEmployeeIdAndAttendanceDate(
                attendance.getEmployeeId(), attendance.getAttendanceDate())
                .ifPresent(existing -> attendance.setId(existing.getId()));

        HrEmployee employee = employeeRepo.findAll().stream()
                .filter(row -> Objects.equals(row.getEmployeeId(), attendance.getEmployeeId()))
                .findFirst()
                .orElse(null);
        if (employee != null) {
            attendance.setEmployeeName(employee.getName());
            attendance.setDepartment(employee.getDepartment());
        }
        return attendanceRepo.save(attendance);
    }

    public HrHoliday createHoliday(HrHoliday holiday) {
        return holidayRepo.save(holiday);
    }

    public HrEmployee uploadDocument(HrEmployeeDocument document) {
        HrEmployee employee = employeeRepo.findById(document.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + document.getEmployeeId()));
        if (document.getStatus() == null || document.getStatus().isBlank()) document.setStatus("Active");
        if (document.getFileName() == null || document.getFileName().isBlank()) document.setFileName(document.getDocumentType());
        documentRepo.save(document);
        if (employee.getDocuments() == null) employee.setDocuments(new ArrayList<>());
        if (!employee.getDocuments().contains(document.getDocumentType())) employee.getDocuments().add(document.getDocumentType());
        return employeeRepo.save(employee);
    }

    public HrLeaveRequest updateLeaveStatus(String requestNo, String approver, String status) {
        HrLeaveRequest leave = leaveRepo.findByRequestNo(requestNo)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found: " + requestNo));
        if ("manager".equalsIgnoreCase(approver)) {
            leave.setManagerStatus(status);
        } else if ("hr".equalsIgnoreCase(approver)) {
            leave.setHrStatus(status);
        }
        return leaveRepo.save(leave);
    }
    public List<List<Object>> getAttendanceRows() {
        return attendanceRepo.findAll().stream()
                .map(row -> Arrays.asList((Object) row.getEmployeeId(), row.getEmployeeName(), row.getDepartment(), format(row.getInTime()), format(row.getOutTime()), row.getTotalHours(), row.getOvertime(), row.getStatus(), format(row.getAttendanceDate())))
                .toList();
    }

    public List<List<Object>> getLeaveRows() {
        return leaveRepo.findAll().stream()
                .map(row -> Arrays.asList((Object) row.getRequestNo(), row.getEmployeeName(), row.getLeaveType(), format(row.getFromDate()), format(row.getToDate()), row.getDays(), row.getManagerStatus(), row.getHrStatus()))
                .toList();
    }


    public HrLeaveRequest createLeave(HrLeaveRequest leave) {
        if (leave.getRequestNo() == null || leave.getRequestNo().isBlank()) {
            leave.setRequestNo(nextLeaveRequestNo());
        }
        if (leave.getManagerStatus() == null || leave.getManagerStatus().isBlank()) {
            leave.setManagerStatus("Pending");
        }
        if (leave.getHrStatus() == null || leave.getHrStatus().isBlank()) {
            leave.setHrStatus("Pending");
        }
        if (leave.getDays() == null && leave.getFromDate() != null && leave.getToDate() != null) {
            leave.setDays((int) java.time.temporal.ChronoUnit.DAYS.between(leave.getFromDate(), leave.getToDate()) + 1);
        }
        return leaveRepo.save(leave);
    }
    public List<List<Object>> getShiftRows() {
        return shiftRepo.findAll().stream()
                .map(row -> Arrays.asList((Object) row.getName(), row.getTimeRange(), row.getAssigned(), row.getRotation(), row.getType()))
                .toList();
    }

    public List<List<Object>> getHolidayRows() {
        return holidayRepo.findAll().stream()
                .map(row -> Arrays.asList((Object) row.getHolidayDate(), row.getName(), row.getType(), row.getDepartment()))
                .toList();
    }

    public List<List<Object>> getPayrollRows() {
        return payrollRepo.findAll().stream()
                .map(row -> Arrays.asList((Object) row.getEmployeeName(), row.getBasic(), row.getHra(), row.getDa(), row.getAllowance(), row.getDeductions(), row.getNetSalary(), row.getStatus()))
                .toList();
    }

    public List<List<Object>> generatePayroll() {
        payrollRepo.findAll().forEach(row -> {
            row.setStatus("Ready");
            payrollRepo.save(row);
        });
        return getPayrollRows();
    }

    public List<List<Object>> getRoleRows() {
        return roleRepo.findAll().stream()
                .map(row -> Arrays.asList((Object) row.getRole(), row.getUserType(), row.getDepartment(), row.getPermissions()))
                .toList();
    }

    public HrDashboard getDashboard() {
        HrDashboard dashboard = new HrDashboard();
        dashboard.setTotalEmployees(employeeRepo.count());
        dashboard.setActiveEmployees(employeeRepo.findAll().stream().filter(e -> "Active".equalsIgnoreCase(e.getStatus())).count());
        dashboard.setPendingLeaves(leaveRepo.findAll().stream().filter(l -> "Pending".equalsIgnoreCase(l.getHrStatus())).count());
        dashboard.setReadyPayroll(payrollRepo.findAll().stream().filter(p -> "Ready".equalsIgnoreCase(p.getStatus())).count());
        dashboard.setPayrollRows(payrollRepo.count());
        return dashboard;
    }

    private String nextLeaveRequestNo() {
        long next = 1021 + leaveRepo.count();
        return "LV-" + next;
    }

    private String nextEmployeeCode() {
        long next = employeeRepo.count() + 1;
        return "MH-EMP-2026-" + String.format("%03d", next);
    }

    private String format(LocalDate date) { return date == null ? "" : date.toString(); }
    private String format(LocalTime time) { return time == null ? "-" : time.toString(); }

    private void seedEmployees() {
        if (employeeRepo.count() > 0) return;
        employeeRepo.save(employee("MH-EMP-2026-001", "Dr. Arjun Mehta", "Doctors", "Consultant", "Consultant", "Active", "9876543210", "arjun.mehta@madhavhms.in", "Dr. Nirmal Shah", "HDFC Bank", 4));
        employeeRepo.save(employee("MH-EMP-2026-002", "Mary Thomas", "Nursing", "Staff Nurse", "Permanent", "Active", "9898981111", "mary.thomas@madhavhms.in", "Kavitha Rao", "ICICI Bank", 4));
        employeeRepo.save(employee("MH-EMP-2026-003", "Rakesh Kumar", "Laboratory", "Lab Technician", "Permanent", "Active", "9845012345", "rakesh.kumar@madhavhms.in", "Dr. Priya Iyer", "SBI", 3));
        employeeRepo.save(employee("MH-EMP-2026-004", "Sanjay Das", "Reception", "Receptionist", "Contract", "Active", "9812312312", "sanjay.das@madhavhms.in", "Kavitha Rao", "Axis Bank", 3));
        employeeRepo.save(employee("MH-EMP-2026-005", "Neha Gupta", "Accounts", "Accountant", "Permanent", "Resigned", "9822209876", "neha.gupta@madhavhms.in", "Kavitha Rao", "Kotak Bank", 3));
    }

    private HrEmployee employee(String code, String name, String department, String designation, String type, String status, String mobile, String email, String manager, String bank, int docs) {
        HrEmployee employee = new HrEmployee();
        employee.setEmployeeId(code);
        employee.setName(name);
        employee.setDepartment(department);
        employee.setDesignation(designation);
        employee.setType(type);
        employee.setStatus(status);
        employee.setMobile(mobile);
        employee.setEmail(email);
        employee.setManager(manager);
        employee.setBank(bank);
        employee.setJoiningDate(LocalDate.of(2026, 7, 9));
        employee.setEmergency("Emergency Contact");
        employee.setDocuments(new ArrayList<>(List.of("Aadhaar", "PAN", "Photo", "License").subList(0, docs)));
        return employee;
    }

    private void seedDepartments() {
        if (departmentRepo.count() > 0) return;
        Object[][] rows = {{"Administration","Kavitha Rao",8,"Active"},{"Doctors","Dr. Nirmal Shah",24,"Active"},{"Nursing","Mary Thomas",46,"Active"},{"Laboratory","Rakesh Kumar",12,"Active"},{"Pharmacy","Anita Menon",9,"Active"},{"Radiology","Dr. Priya Iyer",7,"Active"},{"Reception","Sanjay Das",11,"Active"},{"Accounts","Neha Gupta",6,"Active"},{"HR","Vikram Singh",5,"Active"},{"Housekeeping","Latha K",18,"Active"},{"Security","Mohan R",14,"Active"},{"Maintenance","Ravi Prakash",10,"Inactive"}};
        for (Object[] row : rows) {
            HrDepartment department = new HrDepartment();
            department.setName((String) row[0]); department.setHead((String) row[1]); department.setEmployees((Integer) row[2]); department.setStatus((String) row[3]);
            departmentRepo.save(department);
        }
    }

    private void seedDesignations() {
        if (designationRepo.count() > 0) return;
        String[][] rows = {{"Medical Director","Doctors","L6"},{"Consultant","Doctors","L5"},{"Resident Doctor","Doctors","L3"},{"Staff Nurse","Nursing","L2"},{"Lab Technician","Laboratory","L2"},{"Pharmacist","Pharmacy","L2"},{"Receptionist","Reception","L1"},{"Cashier","Accounts","L1"},{"HR Executive","HR","L2"},{"Accountant","Accounts","L2"}};
        for (String[] row : rows) {
            HrDesignation designation = new HrDesignation();
            designation.setTitle(row[0]); designation.setDepartment(row[1]); designation.setGrade(row[2]);
            designationRepo.save(designation);
        }
    }

    private void seedAttendance() {
        if (attendanceRepo.count() > 0) return;
        attendanceRepo.save(attendance("MH-EMP-2026-001", "Dr. Arjun Mehta", "Doctors", LocalTime.of(9, 5), LocalTime.of(17, 40), "8h 35m", "0h 35m", "Late Entry"));
        attendanceRepo.save(attendance("MH-EMP-2026-002", "Mary Thomas", "Nursing", LocalTime.of(7, 0), LocalTime.of(15, 10), "8h 10m", "0h 10m", "Present"));
        attendanceRepo.save(attendance("MH-EMP-2026-003", "Rakesh Kumar", "Laboratory", LocalTime.of(8, 55), LocalTime.of(17, 5), "8h 10m", "0h 10m", "Present"));
        attendanceRepo.save(attendance("MH-EMP-2026-004", "Sanjay Das", "Reception", LocalTime.of(14, 0), LocalTime.of(20, 0), "6h", "0h", "Half Day"));
        attendanceRepo.save(attendance("MH-EMP-2026-005", "Neha Gupta", "Accounts", null, null, "0h", "0h", "Absent"));
    }

    private HrAttendance attendance(String employeeId, String name, String department, LocalTime in, LocalTime out, String hours, String overtime, String status) {
        HrAttendance attendance = new HrAttendance();
        attendance.setEmployeeId(employeeId); attendance.setEmployeeName(name); attendance.setDepartment(department); attendance.setAttendanceDate(LocalDate.now()); attendance.setInTime(in); attendance.setOutTime(out); attendance.setTotalHours(hours); attendance.setOvertime(overtime); attendance.setStatus(status);
        return attendance;
    }

    private void seedLeaves() {
        if (leaveRepo.count() > 0) return;
        leaveRepo.save(leave("LV-1021", "Mary Thomas", "Sick Leave", LocalDate.of(2026, 7, 10), LocalDate.of(2026, 7, 11), 2, "Approved", "Pending"));
        leaveRepo.save(leave("LV-1022", "Rakesh Kumar", "Casual Leave", LocalDate.of(2026, 7, 14), LocalDate.of(2026, 7, 14), 1, "Pending", "Pending"));
        leaveRepo.save(leave("LV-1023", "Dr. Arjun Mehta", "Earned Leave", LocalDate.of(2026, 7, 20), LocalDate.of(2026, 7, 22), 3, "Approved", "Approved"));
    }

    private HrLeaveRequest leave(String requestNo, String employee, String type, LocalDate from, LocalDate to, Integer days, String manager, String hr) {
        HrLeaveRequest leave = new HrLeaveRequest();
        leave.setRequestNo(requestNo); leave.setEmployeeName(employee); leave.setLeaveType(type); leave.setFromDate(from); leave.setToDate(to); leave.setDays(days); leave.setManagerStatus(manager); leave.setHrStatus(hr);
        return leave;
    }

    private void seedShifts() {
        if (shiftRepo.count() > 0) return;
        Object[][] rows = {{"Morning","07:00 - 15:00",38,"Weekly","Clinical"},{"Evening","14:00 - 22:00",27,"Weekly","Clinical"},{"Night","21:00 - 07:00",19,"3-day block","Critical care"},{"General","09:00 - 18:00",42,"Fixed","Administration"},{"Emergency","On call",12,"Need based","Emergency"}};
        for (Object[] row : rows) {
            HrShift shift = new HrShift();
            shift.setName((String) row[0]); shift.setTimeRange((String) row[1]); shift.setAssigned((Integer) row[2]); shift.setRotation((String) row[3]); shift.setType((String) row[4]);
            shiftRepo.save(shift);
        }
    }

    private void seedHolidays() {
        if (holidayRepo.count() > 0) return;
        String[][] rows = {{"2026-01-26","Republic Day","National","All"},{"2026-08-15","Independence Day","National","All"},{"2026-10-20","Deepavali","Festival","All"},{"2026-12-25","Christmas","Festival","All"},{"Every Sunday","Weekly Off","Weekly Off","Administration"}};
        for (String[] row : rows) {
            HrHoliday holiday = new HrHoliday();
            holiday.setHolidayDate(row[0]); holiday.setName(row[1]); holiday.setType(row[2]); holiday.setDepartment(row[3]);
            holidayRepo.save(holiday);
        }
    }

    private void seedPayroll() {
        if (payrollRepo.count() > 0) return;
        payrollRepo.save(payroll("Dr. Arjun Mehta", 82000, 32800, 9000, 18000, 18200, 123600, "Ready"));
        payrollRepo.save(payroll("Mary Thomas", 32000, 12800, 4500, 6500, 5200, 50600, "Ready"));
        payrollRepo.save(payroll("Rakesh Kumar", 28000, 11200, 3900, 5000, 4600, 43500, "Draft"));
        payrollRepo.save(payroll("Sanjay Das", 18000, 7200, 2500, 2500, 2400, 27800, "Hold"));
    }

    private HrPayroll payroll(String employee, int basic, int hra, int da, int allowance, int deductions, int net, String status) {
        HrPayroll payroll = new HrPayroll();
        payroll.setEmployeeName(employee); payroll.setBasic(BigDecimal.valueOf(basic)); payroll.setHra(BigDecimal.valueOf(hra)); payroll.setDa(BigDecimal.valueOf(da)); payroll.setAllowance(BigDecimal.valueOf(allowance)); payroll.setDeductions(BigDecimal.valueOf(deductions)); payroll.setNetSalary(BigDecimal.valueOf(net)); payroll.setStatus(status);
        return payroll;
    }

    private void seedRoles() {
        if (roleRepo.count() > 0) return;
        String[][] rows = {{"HR Admin","Admin","HR","All HR setup, payroll, reports"},{"HR Executive","Staff","HR","Employee, attendance, leave"},{"Doctor","Clinical","Doctors","Directory, shift view, leave apply"},{"Nurse","Clinical","Nursing","Attendance, shift, leave apply"},{"Receptionist","Front Desk","Reception","Directory view"},{"Administrator","Admin","Administration","Full hospital access"}};
        for (String[] row : rows) {
            HrRole role = new HrRole();
            role.setRole(row[0]); role.setUserType(row[1]); role.setDepartment(row[2]); role.setPermissions(row[3]);
            roleRepo.save(role);
        }
    }

    @lombok.Data
    public static class HrDashboard {
        private long totalEmployees;
        private long activeEmployees;
        private long pendingLeaves;
        private long readyPayroll;
        private long payrollRows;
    }
}




