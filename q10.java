import java.util.Scanner;

/**
 * Write a description of class q10 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q10
{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        final double feerate=0.005;  
        int choice = 1;  
        while (choice == 1) 
        {
            System.out.print("Enter deposit amount (min Rs. 1000):");
            double P=scan.nextDouble();
            if (P < 1000) 
            {
                System.out.println("Error: Minimum deposit is Rs. 1000.");
                continue;
            }
            System.out.print("Enter annual interest rate (8–12%): ");
            double annualRate=scan.nextDouble();
            if (annualRate < 8 || annualRate > 12) 
            {
                System.out.println("Error: Annual rate must be between 8% and 12%.");
                continue;
            }
            System.out.print("Enter duration in years (maximum 5 years): ");
            int years=scan.nextInt();
            if (years < 1 || years > 5) 
            {
                System.out.println("Error: Duration must be between 1 and 5 years.");
                continue;
            }
            double monthlyRate=annualRate/12/100;
            int months=years * 12;
            double A=P * Math.pow(1 + monthlyRate, months);
            double fee=P * feerate;
            double finalAmount=A - fee;
            System.out.println("Principal (P): Rs. " + P);
            System.out.println("Annual Rate: " + annualRate + "%");
            System.out.println("Monthly Rate: " + monthlyRate);
            System.out.println("Duration: " + years + " years (" + months + " months)");
            System.out.println("Maturity Amount (before fee): Rs. " + A);
            System.out.println("Processing Fee (0.5%): Rs. " + fee);
            System.out.println("FINAL Amount Receivable: Rs. " + finalAmount);
            System.out.print("\nEnter 1 to calculate another FD or 0 to exit: ");
            choice = scan.nextInt();
        }
        System.out.println("Thank you for using Nepal Investment Bank FD Calculator!");
    }
}