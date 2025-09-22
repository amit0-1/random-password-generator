package Level1.Task4;

import java.util.Random;
import java.util.Scanner;

public class RandomPasswordGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String lower = "abcdefghijklmnopqrstuvwxyz";
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String digits = "0123456789";
        String special = "!@#$%^&*()-_=+[]{};:,.<>?";

        System.out.println("=== Random Password Generator ===");
        System.out.println("Enter desired password length: ");
        int length = scanner.nextInt();

        System.out.println("Include lowercase letters? (y/n): ");
        boolean includeLower = scanner.next().equalsIgnoreCase("y");

        System.out.println("Include uppercase letters? (y/n): ");
        boolean includeUpper = scanner.next().equalsIgnoreCase("y");

        System.out.println("Include numbers? (y/n): ");
        boolean includeDigits = scanner.next().equalsIgnoreCase("y");

        System.out.println("Include special characters? (y/n): ");
        boolean includeSpecial = scanner.next().equalsIgnoreCase("y");

        String charPool = "";
        if(includeLower) charPool += lower;
        if (includeUpper) {
            charPool += upper;
        }
        if (includeDigits) charPool += digits;
        if (includeSpecial) charPool += special;

        if (charPool.isEmpty()) {
            System.out.println("No character sets selected! Cannot generate password!");
            scanner.close();
        return;
        }

        StringBuilder password = new StringBuilder();
        for(int i=0; i<length; i++){
            int index = random.nextInt(charPool.length());
            password.append(charPool.charAt(index));
        }

        System.out.println("Generated Password: "+password.toString());
        scanner.close();
    }
}
