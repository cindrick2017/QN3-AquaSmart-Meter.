// SmartMeterDemo.java
public class SmartMeterDemo {
    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("  KIS AQUASMART PREPAID METER ENGINE DEMO RUNNER   ");
        System.out.println("====================================================\n");

        SmartMeter meter = new SmartMeter("SM-KAL-001", 500.0);
        System.out.println("Initialized Meter ID : " + meter.getMeterId());
        System.out.println("Opening Account Credit: UGX " + meter.getCreditBalance());
        System.out.println("Initial Valve Status  : " + (meter.isValveOpen() ? "OPEN" : "CLOSED") + "\n");

        System.out.println("--- Action Scenario 1: Re-loading Token Balances ---");
        double updatedBal = meter.loadToken(1000.0);
        System.out.println("Current Confirmed Balance: UGX " + updatedBal + "\n");

        System.out.println("--- Action Scenario 2: Processing Live Consumption Transmissions ---");
        meter.recordConsumption(5.0);   // Costs 250 UGX
        meter.recordConsumption(8.0);   // Costs 400 UGX
        
        System.out.println("\n--- Action Scenario 3: Testing Over-draft Account Exhaustion Block ---");
        // Remaining balance is 1500 - 650 = 850 UGX. Attempting 20 Litres costs 1000 UGX.
        meter.recordConsumption(20.0); 

        System.out.println("\n====================================================");
        System.out.println("Final System State Audit:");
        System.out.println("Terminal Balance : UGX " + meter.getCreditBalance());
        System.out.println("Terminal Valve   : " + (meter.isValveOpen() ? "OPEN" : "CLOSED"));
        System.out.println("====================================================");
    }
}