
import java.security.SecureRandom;

/** Generates a five-digit one-time code for a console demonstration. */
public class Otp {
    private static final int DIGITS = 5;
    private static final int MIN_VALUE = (int) Math.pow(10, DIGITS - 1);
    private static final int MAX_VALUE = (int) Math.pow(10, DIGITS);

    public static void main(String[] args) {
        SecureRandom random = new SecureRandom();
        int otp = MIN_VALUE + random.nextInt(MAX_VALUE - MIN_VALUE);

        System.out.println("Generated OTP: " + otp);
    }
}
