package com.hostel.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "HostelStudents")
public class HostelStudent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // auto-incremented
    @Column(name = "StudentID")
    private Integer id;

    @Column(name = "StudentName", nullable = false, length = 100)
    private String studentName;

    @Column(name = "RoomNumber", nullable = false, length = 10)
    private String roomNumber;

    @Column(name = "AdmissionDate", nullable = false)
    private LocalDate admissionDate;

    @Column(name = "FeesPaid", nullable = false, precision = 10, scale = 2)
    private BigDecimal feesPaid;

    @Column(name = "PendingFees", nullable = false, precision = 10, scale = 2)
    private BigDecimal pendingFees;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String v) { this.studentName = v; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String v) { this.roomNumber = v; }
    public LocalDate getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(LocalDate v) { this.admissionDate = v; }
    public BigDecimal getFeesPaid() { return feesPaid; }
    public void setFeesPaid(BigDecimal v) { this.feesPaid = v; }
    public BigDecimal getPendingFees() { return pendingFees; }
    public void setPendingFees(BigDecimal v) { this.pendingFees = v; }
}
