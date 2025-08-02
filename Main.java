import java.text.NumberFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double principal = 0;
        float annual_rate = 0;
        float monthly_rate = 0;

        while (true) {
            System.out.println("Enter your initial principal ($10K - $1M): ");
            principal = sc.nextDouble();

            if (principal >= 10_000 && principal <= 1_000_000) {
                break;
            } else {
                System.out.println("Invalid number. Try again.");
                sc.next();
            }
        }

        System.out.println("Enter the period (in years): ");
        int period = sc.nextInt() * 12;
        sc.nextLine();

        while (true) {
            System.out.println("Interest Rate (in percentages): ");

            if (sc.hasNextFloat()) {
                annual_rate = sc.nextFloat() ;
                System.out.println("Annual Interest: " + annual_rate  + "%");
                if (annual_rate > 0 && annual_rate <= 30) {
                    monthly_rate = annual_rate /100/ 12;
                    break; // valid input, breaking loop
                } else {
                    System.out.println("Interest rate must be between 0%-30%.");
                }
            } else {
                System.out.println("Please enter a float value (x.y)");
                sc.next();
            }
        }
        double mortgage = principal * ((monthly_rate * Math.pow(1 + monthly_rate, period)) /
                (Math.pow(1 + monthly_rate, period) - 1));

        String mortgageFormatted = NumberFormat.getCurrencyInstance().format(mortgage);
        System.out.println("Your monthly mortgage is: " + mortgageFormatted);
    }
}
