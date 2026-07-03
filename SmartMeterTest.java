public class SmartMeterTest {
    public static void main(String[] args) {
        testLoadTokenReopensClosedValve();
        testConsumptionBeyondCreditClosesValve();
    }

    public static void testLoadTokenReopensClosedValve() {
        SmartMeter meter = new SmartMeter("M001", 0);
        meter.recordConsumption(1); // Closes valve
        if (!meter.isValveOpen()) {
            System.out.println("Passed: Valve closed.");
        }
        
        meter.loadToken(1000);
        if (meter.isValveOpen() && meter.getCreditBalance() == 1000) {
            System.out.println("Passed: Token reopened valve.");
        }
    }

    public static void testConsumptionBeyondCreditClosesValve() {
        SmartMeter meter = new SmartMeter("M002", 100);
        boolean dispensed = meter.recordConsumption(3); // Cost is 150
        
        if (dispensed && !meter.isValveOpen() && meter.getCreditBalance() == 0) {
            System.out.println("Passed: Consumption beyond credit closes valve.");
        }
    }
}
