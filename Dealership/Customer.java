package main.Dealership;

import java.util.Random;

public class Customer {
    Random RNG = new Random();
    private int CustNum;
    private int creditScore;
    private int cashBalance;
    //private String desire;

    public Customer(int CustNum) {
        this.CustNum = CustNum;
        this.creditScore = RNG.nextInt(700) + 200;
        this.cashBalance = RNG.nextInt(40000) + 5000;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public int getCashBalance() {
        return cashBalance;
    }

    public String toString() {
        return ("Customer #" + CustNum + " | Cash Balance $" + cashBalance + " | Credit Score: " + creditScore );
    }

    public static void main(String[] args) {
        Customer cust1 = new Customer(1);
        Customer cust2 = new Customer(2);
        System.out.println(cust1);
        System.out.println(cust2);
    }
    
}
