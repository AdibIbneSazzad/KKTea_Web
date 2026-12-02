package com.example.kktea_web.Adib_2521015;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class HrAndPayrollOfficer implements Serializable {

    private String Name, NID, ContactNo, WorkerType, Department, Designation;
    private LocalDate DateOfBirth, JoiningDate;
    private double DailyWage, MonthlySalary;

    private String WorkerID, CorrectedStatus, AttendanceReason;
    private LocalTime InTime, OutTime;

    private String EmployeeID, LeaveType, LeaveReason, DocumentReference;
    private LocalDate LeaveFromDate, LeaveToDate;
    private double LeaveBalanceRemaining;

    public HrAndPayrollOfficer(String name, String NID, String contactNo, String workerType, String department, String designation, LocalDate dateOfBirth, LocalDate joiningDate, double dailyWage, double monthlySalary, String workerID, String correctedStatus, String attendanceReason, LocalTime inTime, LocalTime outTime, String employeeID, String leaveType, String leaveReason, String documentReference, LocalDate leaveFromDate, LocalDate leaveToDate, double leaveBalanceRemaining) {
        Name = name;
        this.NID = NID;
        ContactNo = contactNo;
        WorkerType = workerType;
        Department = department;
        Designation = designation;
        DateOfBirth = dateOfBirth;
        JoiningDate = joiningDate;
        DailyWage = dailyWage;
        MonthlySalary = monthlySalary;
        WorkerID = workerID;
        CorrectedStatus = correctedStatus;
        AttendanceReason = attendanceReason;
        InTime = inTime;
        OutTime = outTime;
        EmployeeID = employeeID;
        LeaveType = leaveType;
        LeaveReason = leaveReason;
        DocumentReference = documentReference;
        LeaveFromDate = leaveFromDate;
        LeaveToDate = leaveToDate;
        LeaveBalanceRemaining = leaveBalanceRemaining;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getNID() {
        return NID;
    }

    public void setNID(String NID) {
        this.NID = NID;
    }

    public String getContactNo() {
        return ContactNo;
    }

    public void setContactNo(String contactNo) {
        ContactNo = contactNo;
    }

    public String getWorkerType() {
        return WorkerType;
    }

    public void setWorkerType(String workerType) {
        WorkerType = workerType;
    }

    public String getDepartment() {
        return Department;
    }

    public void setDepartment(String department) {
        Department = department;
    }

    public String getDesignation() {
        return Designation;
    }

    public void setDesignation(String designation) {
        Designation = designation;
    }

    public LocalDate getDateOfBirth() {
        return DateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        DateOfBirth = dateOfBirth;
    }

    public LocalDate getJoiningDate() {
        return JoiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        JoiningDate = joiningDate;
    }

    public double getDailyWage() {
        return DailyWage;
    }

    public void setDailyWage(double dailyWage) {
        DailyWage = dailyWage;
    }

    public double getMonthlySalary() {
        return MonthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        MonthlySalary = monthlySalary;
    }

    public String getWorkerID() {
        return WorkerID;
    }

    public void setWorkerID(String workerID) {
        WorkerID = workerID;
    }

    public String getCorrectedStatus() {
        return CorrectedStatus;
    }

    public void setCorrectedStatus(String correctedStatus) {
        CorrectedStatus = correctedStatus;
    }

    public String getAttendanceReason() {
        return AttendanceReason;
    }

    public void setAttendanceReason(String attendanceReason) {
        AttendanceReason = attendanceReason;
    }

    public LocalTime getInTime() {
        return InTime;
    }

    public void setInTime(LocalTime inTime) {
        InTime = inTime;
    }

    public LocalTime getOutTime() {
        return OutTime;
    }

    public void setOutTime(LocalTime outTime) {
        OutTime = outTime;
    }

    public String getEmployeeID() {
        return EmployeeID;
    }

    public void setEmployeeID(String employeeID) {
        EmployeeID = employeeID;
    }

    public String getLeaveType() {
        return LeaveType;
    }

    public void setLeaveType(String leaveType) {
        LeaveType = leaveType;
    }

    public String getLeaveReason() {
        return LeaveReason;
    }

    public void setLeaveReason(String leaveReason) {
        LeaveReason = leaveReason;
    }

    public String getDocumentReference() {
        return DocumentReference;
    }

    public void setDocumentReference(String documentReference) {
        DocumentReference = documentReference;
    }

    public LocalDate getLeaveFromDate() {
        return LeaveFromDate;
    }

    public void setLeaveFromDate(LocalDate leaveFromDate) {
        LeaveFromDate = leaveFromDate;
    }

    public LocalDate getLeaveToDate() {
        return LeaveToDate;
    }

    public void setLeaveToDate(LocalDate leaveToDate) {
        LeaveToDate = leaveToDate;
    }

    public double getLeaveBalanceRemaining() {
        return LeaveBalanceRemaining;
    }

    public void setLeaveBalanceRemaining(double leaveBalanceRemaining) {
        LeaveBalanceRemaining = leaveBalanceRemaining;
    }

    @Override
    public String toString() {
        return "HrAndPayrollOfficer{" +
                "Name='" + Name + '\'' +
                ", NID='" + NID + '\'' +
                ", ContactNo='" + ContactNo + '\'' +
                ", WorkerType='" + WorkerType + '\'' +
                ", Department='" + Department + '\'' +
                ", Designation='" + Designation + '\'' +
                ", DateOfBirth=" + DateOfBirth +
                ", JoiningDate=" + JoiningDate +
                ", DailyWage=" + DailyWage +
                ", MonthlySalary=" + MonthlySalary +
                ", WorkerID='" + WorkerID + '\'' +
                ", CorrectedStatus='" + CorrectedStatus + '\'' +
                ", AttendanceReason='" + AttendanceReason + '\'' +
                ", InTime=" + InTime +
                ", OutTime=" + OutTime +
                ", EmployeeID='" + EmployeeID + '\'' +
                ", LeaveType='" + LeaveType + '\'' +
                ", LeaveReason='" + LeaveReason + '\'' +
                ", DocumentReference='" + DocumentReference + '\'' +
                ", LeaveFromDate=" + LeaveFromDate +
                ", LeaveToDate=" + LeaveToDate +
                ", LeaveBalanceRemaining=" + LeaveBalanceRemaining +
                '}';
    }
}
