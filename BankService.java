import java.util.Random;

/**
 * Simulates a bank service for processing credit card charges.
 * In production, this would integrate with a real payment gateway.
 */
public class BankService {
    private Random random = new Random();

    /**
     * Attempts to charge a credit card for the specified amount.
     * Simulates bank validation and approval process.
     * 
     * @param creditCardNumber 16-digit credit card number
     * @param amount Amount to charge
     * @return 4-digit authorization number if approved, null if denied
     */
    public String chargeCard(String creditCardNumber, double amount) {
        // Validate credit card format
        if (creditCardNumber == null || creditCardNumber.length() != 16) {
            return null; // Invalid card format
        }
        
        // Simulate 90% approval rate (9 out of 10 charges succeed)
        if (random.nextInt(10) < 9) {
            // Generate random 4-digit authorization number
            return String.format("%04d", random.nextInt(10000));
        }
        
        return null; // Charge denied (over limit, invalid card, etc.)
    }
}