package Cau16;
import java.util.Date;
import java.util.Scanner;

class Loan {
    private double loanAmount;
    private int numberOfYears;
    private double annualInterestRate;
    private Date loanDate;

    public Loan() {
        this.loanAmount = 1000;
        this.annualInterestRate = 2.5;
        this.numberOfYears = 1;
        this.loanDate = new Date();
    }

    public Loan(double loanAmount, double annualInterestRate, int numberOfYears) {
        this.loanAmount = loanAmount;
        this.annualInterestRate = annualInterestRate;
        this.numberOfYears = numberOfYears;
        this.loanDate = new Date();
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public int getNumberOfYears() {
        return numberOfYears;
    }

    public void setNumberOfYears(int numberOfYears) {
        this.numberOfYears = numberOfYears;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    public Date getLoanDate() {
        return loanDate;
    }

    public static double monthlyPayment(double annualInterestRate, int numOfYears, double loanAmount) {
        double monthlyInterestRate = annualInterestRate / 1200;
        int numberOfMonths = numOfYears * 12;
        return (monthlyInterestRate + (monthlyInterestRate / (Math.pow(1 + monthlyInterestRate, numberOfMonths) - 1))) * loanAmount;
    }

    public static double totalPayment(double annualInterestRate, int numOfYears, double loanAmount) {
        return monthlyPayment(annualInterestRate, numOfYears, loanAmount) * numOfYears * 12;
    }
}

public class LoanTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số tiền vay: ");
        double loanAmount = scanner.nextDouble();

        System.out.print("Nhập tỷ lệ lãi suất hàng năm (%): ");
        double annualInterestRate = scanner.nextDouble();

        System.out.print("Nhập số năm vay: ");
        int numberOfYears = scanner.nextInt();

        Loan loan = new Loan(loanAmount, annualInterestRate, numberOfYears);
        
        System.out.println("Ngày bắt đầu vay: " + loan.getLoanDate());
        System.out.printf("Số tiền phải trả hàng tháng: %.2f USD\n", Loan.monthlyPayment(annualInterestRate, numberOfYears, loanAmount));
        System.out.printf("Tổng số tiền phải trả: %.2f USD\n", Loan.totalPayment(annualInterestRate, numberOfYears, loanAmount));
        
        scanner.close();
    }
}
