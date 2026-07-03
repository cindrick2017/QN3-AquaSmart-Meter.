// SmartMeterTest.java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SmartMeterTest {

    @Test
    public void testLoadTokenReopensValve() {
        // Arrange: Start with a zero balance meter
        SmartMeter meter = new SmartMeter("SM-TEST-001", 0.0);
        
        // Act: Force a consumption attempt to ensure the valve shuts down
        meter.recordConsumption(1.0);
        assertFalse(meter.isValveOpen(), "Valve should be closed after credit exhaustion.");
        
        // Act: Load a valid token amount
        meter.loadToken(1000.0);
        
        // Assert: Verify state changes conform to business rules
        assertTrue(meter.isValveOpen(), "Loading a valid token must automatically re-open the valve.");
        assertEquals(1000.0, meter.getCreditBalance(), 0.001, "Credit balance must update correctly.");
    }

    @Test
    public void testConsumptionBeyondCreditClosesValve() {
        // Arrange: Start a meter with UGX 100 credit (allows up to 2 litres)
        SmartMeter meter = new SmartMeter("SM-TEST-002", 100.0);
        
        // Act: Attempt to consume 3 litres (Costs UGX 150, exceeding balance)
        boolean dispensed = meter.recordConsumption(3.0);
        
        // Assert: Ensure system locks down and blocks the service delivery safely
        assertFalse(dispensed, "Consumption request should return false if cost exceeds balance.");
        assertEquals(0.0, meter.getCreditBalance(), 0.001, "Balance should be reset to 0.0.");
        assertFalse(meter.isValveOpen(), "Valve must snap shut immediately when credit boundaries are passed.");
    }
}