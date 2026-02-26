import java.time.Month;

public class Main {
    public static void main(String[] args) {
        
            // Initial balance

            double balance = 5000.0;

            // Annual interest rate

            double annualRate = 0.17;

            // Monthly interest rate

            double monthlyRate = annualRate / 12;

            // After one month

            double interestOneMonth = balance * monthlyRate;

            double balanceAfterOneMonth = balance + interestOneMonth;

            // After two months

            double interestTwoMonths = balanceAfterOneMonth * monthlyRate;

            double balanceAfterTwoMonths = balanceAfterOneMonth + interestTwoMonths;

            System.out.println("Interest after one month: $" +

                    String.format("%.2f", interestOneMonth));

            System.out.println("Balance after one month: $" +

                    String.format("%.2f", balanceAfterOneMonth));

            System.out.println("Interest after two months: $" +

                    String.format("%.2f", interestTwoMonths));

            System.out.println("Balance after two months: $" +

                    String.format("%.2f", balanceAfterTwoMonths));

        }

    }

