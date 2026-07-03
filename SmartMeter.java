public class SmartMeter {
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    public SmartMeter(String meterId, double creditBalance) {
        this.meterId = meterId;
        this.creditBalance = creditBalance;
        this.valveOpen = true;
    }

    public double loadToken(double amount) {
        this.creditBalance += amount;
        if (!this.valveOpen && this.creditBalance > 0) {
            this.valveOpen = true;
        }
        return this.creditBalance;
    }

    public boolean recordConsumption(double litres) {
        if (!this.valveOpen) {
            return false;
        }
        
        double cost = litres * 50;
        this.creditBalance -= cost;
        
        if (this.creditBalance <= 0) {
            this.creditBalance = 0;
            this.valveOpen = false;
        }
        return true;
    }
    
    public boolean isValveOpen() { return valveOpen; }
    public double getCreditBalance() { return creditBalance; }
}
