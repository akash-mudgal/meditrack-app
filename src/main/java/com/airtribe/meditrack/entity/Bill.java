package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.interfaces.Payable;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Bill entity for managing billing information.
 * Demonstrates interface implementation and encapsulation.
 */
public class Bill implements Payable, Serializable, Cloneable {
    
    private static final long serialVersionUID = 1L;
    
    private String billId;
    private String appointmentId;
    private String patientId;
    private double consultationFee;
    private double medicineCharges;
    private double labCharges;
    private double taxAmount;
    private double discount;
    private double totalAmount;
    private boolean paid;
    private LocalDateTime billDate;
    private LocalDateTime paymentDate;
    private String paymentMode; // CASH, CARD, UPI, INSURANCE
    
    /**
     * Default constructor.
     */
    public Bill() {
        this.paid = false;
        this.billDate = LocalDateTime.now();
        this.discount = 0.0;
        this.medicineCharges = 0.0;
        this.labCharges = 0.0;
    }
    
    /**
     * Parameterized constructor.
     */
    public Bill(String billId, String appointmentId, String patientId, 
                double consultationFee, double taxRate) {
        this.billId = billId;
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.consultationFee = consultationFee;
        this.medicineCharges = 0.0;
        this.labCharges = 0.0;
        this.discount = 0.0;
        this.paid = false;
        this.billDate = LocalDateTime.now();
        calculateTaxAndTotal(taxRate);
    }
    
    // Getters and Setters
    public String getBillId() {
        return billId;
    }
    
    public void setBillId(String billId) {
        this.billId = billId;
    }
    
    public String getAppointmentId() {
        return appointmentId;
    }
    
    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }
    
    public String getPatientId() {
        return patientId;
    }
    
    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }
    
    public double getConsultationFee() {
        return consultationFee;
    }
    
    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }
    
    public double getMedicineCharges() {
        return medicineCharges;
    }
    
    public void setMedicineCharges(double medicineCharges) {
        this.medicineCharges = medicineCharges;
    }
    
    public double getLabCharges() {
        return labCharges;
    }
    
    public void setLabCharges(double labCharges) {
        this.labCharges = labCharges;
    }
    
    public double getTaxAmount() {
        return taxAmount;
    }
    
    public double getDiscount() {
        return discount;
    }
    
    public void setDiscount(double discount) {
        this.discount = discount;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public LocalDateTime getBillDate() {
        return billDate;
    }
    
    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }
    
    public String getPaymentMode() {
        return paymentMode;
    }
    
    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }
    
    /**
     * Calculate tax and total amount.
     */
    public void calculateTaxAndTotal(double taxRate) {
        double subtotal = consultationFee + medicineCharges + labCharges - discount;
        this.taxAmount = subtotal * taxRate;
        this.totalAmount = subtotal + taxAmount;
    }
    
    @Override
    public double calculateTotal() {
        return totalAmount;
    }
    
    @Override
    public boolean processPayment(double amount) {
        if (amount >= totalAmount && !paid) {
            this.paid = true;
            this.paymentDate = LocalDateTime.now();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean isPaid() {
        return paid;
    }
    
    /**
     * Generate bill summary.
     */
    public BillSummary generateSummary() {
        return new BillSummary(billId, patientId, totalAmount, paid, billDate);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Bill bill = (Bill) o;
        return Objects.equals(billId, bill.billId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(billId);
    }
    
    @Override
    public String toString() {
        return "Bill{" +
                "billId='" + billId + '\'' +
                ", appointmentId='" + appointmentId + '\'' +
                ", patientId='" + patientId + '\'' +
                ", totalAmount=" + totalAmount +
                ", paid=" + paid +
                ", billDate=" + billDate +
                '}';
    }
    
    @Override
    public Bill clone() {
        try {
            return (Bill) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Cloning not supported", e);
        }
    }
}
