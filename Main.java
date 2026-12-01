import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Scanner;

public class Main {
    private static final String NBP_URL = "https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first three digits of the bank account number: ");
        String prefix = scanner.nextLine().trim();

        if (!prefix.matches("\\d{3}")) {
            System.out.println("Invalid input. Please enter exactly 3 digits (e.g., 102 or 114).");
            return;
        }

        try {
            URL url = URI.create(NBP_URL).toURL();
            // NBP text file uses Windows-1250 (Cp1250) encoding for Polish characters
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(url.openStream(), Charset.forName("Cp1250")))) {

                String line;
                boolean found = false;

                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        continue;
                    }

                    // Fields in plewibnra.txt are separated by tabs
                    String[] parts = line.split("\t+");
                    if (parts.length >= 2) {
                        String abbreviatedBankNumber = parts[0].trim();
                        String bankName = parts[1].trim();

                        if (abbreviatedBankNumber.startsWith(prefix)) {
                            System.out.println("Abbreviated bank number: " + abbreviatedBankNumber);
                            System.out.println("Bank name: " + bankName);
                            found = true;
                            break;
                        }
                    }
                }

                if (!found) {
                    System.out.println("No bank found matching the digits: " + prefix);
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading data from NBP: " + e.getMessage());
        }
    }
}
