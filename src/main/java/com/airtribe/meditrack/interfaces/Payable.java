package com.airtribe.meditrack.interfaces;

/**
 * Interface for entities that can process payments.
 */
public interface Payable {
    
    /**
     * Calculate the total amount to be paid.
     * @return the total amount
     */
    double calculateTotal();
    
    /**
     * Process the payment.
     * @param amount the amount to pay
     * @return true if payment successful, false otherwise
     */
    boolean processPayment(double amount);
    
    /**
     * Get payment status.
     * @return true if paid, false otherwise
     */
    boolean isPaid();
}
