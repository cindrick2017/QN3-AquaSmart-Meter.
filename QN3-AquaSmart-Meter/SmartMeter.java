// SmartMeter.java
public class SmartMeter {
    // Private instance fields ensuring data isolation (Encapsulation)
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    /**
     * Constructor initializes the meter with a unique ID and opening balance,
     * and automatically sets the control valve to open as required.
     */
    public SmartMeter(String meterId, double openingCreditBalance) {
        this.meterId = meterId;
        this.creditBalance = openingCreditBalance >= 0 ? openingCreditBalance : 0.0;
        this.valveOpen = true;  // Valve starts open by default
    }

    /**
     * Loads a prepaid token amount into the meter balance.
     * Re-opens the valve automatically if it was previously shut due to low credit.
     */
    public double loadToken(double amount) {
        if (amount > 0) {
            this.creditBalance += amount;
            if (!this.valveOpen) {
                this.valveOpen = true;
                System.out.println(">>> System Alert: Token loaded. Valve re-opened successfully.");
            }
        }
        return this.creditBalance;
    }

    /**
     * Processes a real-time water consumption event.
     * Each litre costs exactly UGX 50. Shuts the valve if credit is exhausted.
     * @return true if consumption was successful; false if blocked by insufficient credit.
     */
    public boolean recordConsumption(double litres) {
        // Guard Clause: Prevent processing if the valve is locked shut
        if (!this.valveOpen) {
            System.out.println(">>> Transaction Blocked: Valve is CLOSED. No water dispensed.");
            return false;
        }

        // Guard Clause: Validate input arguments
        if (litres <= 0) {
            return false;
        }

        double cost = litres * 50.0;  // Tariff: UGX 50 per litre

        if (cost > this.creditBalance) {
            // Insufficient funds: Disallow partial/unauthorized consumption, shut down connection
            this.creditBalance = 0.0;
            this.valveOpen = false;
            System.out.println(">>> Account Warning: Insufficient credit! Valve immediately closed.");
            return false;
        } else {
            // Deduct transaction cost safely
            this.creditBalance -= cost;
            System.out.println(">>> Event: " + litres + " litres dispensed. Remaining Credit: UGX " + this.creditBalance);
            
            // Check if transaction brought the balance exactly to zero
            if (this.creditBalance <= 0.0) {
                this.valveOpen = false;
                System.out.println(">>> Account Warning: Credit fully exhausted. Valve closed.");
            }
            return true;
        }
    }

    // Public Getters providing safe read-only exposure to the encapsulated fields
    public String getMeterId() { 
        return this.meterId; 
    }
    
    public double getCreditBalance() { 
        return this.creditBalance; 
    }
    
    public boolean isValveOpen() { 
        return this.valveOpen; 
    }
}