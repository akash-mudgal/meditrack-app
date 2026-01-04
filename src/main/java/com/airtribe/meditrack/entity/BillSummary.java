package com.airtribe.meditrack.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Immutable BillSummary class.
 * Demonstrates immutability and encapsulation.
 */
public final class BillSummary implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private final String billId;
    private final String patientId;
    private final double totalAmount;
    private final boolean paid;
    private final LocalDateTime billDate;
    
    /**
     * Constructor for BillSummary.
     */
    public BillSummary(String billId, String patientId, double totalAmount, 
                       boolean paid, LocalDateTime billDate) {
        this.billId = billId;
        this.patientId = patientId;
        this.totalAmount = totalAmount;
        this.paid = paid;
        this.billDate = billDate;
    }
    
    // Only getters, no setters (immutable)
    public String getBillId() {
        return billId;
    }
    
    public String getPatientId() {
        return patientId;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public boolean isPaid() {
        return paid;
    }
    
    public LocalDateTime getBillDate() {
        return billDate;
    }
    
    @Override
    public String toString() {
        return "BillSummary{" +
                "billId='" + billId + '\'' +
                ", patientId='" + patientId + '\'' +
                ", totalAmount=" + totalAmount +
                ", paid=" + paid +
                ", billDate=" + billDate +
                '}';
    }
}
