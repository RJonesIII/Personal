package main.SimpleCalc;

import java.util.Scanner;

public class SimpleCalc {
    private int num1;
    private int num2;
    private String op;
    private int answer;


    public SimpleCalc(int num1, int num2, String op) {
        this.num1 = num1;
        this.num2 = num2;
        this.op = op;
    }

    // Every equation has it's own function and in the function, instead of returning the answer, it'll set the equation field as it so when it prints,
    // it'll print the equation


    public void add() {
        answer = num1 + num2;
        System.out.println(num1 + " + " + num2 + " = " + answer);
    }

    public void sub() {
        answer = num1 - num2;
        System.out.println(num1 + " - " + num2 + " = " + answer);
    }

    public void div() {
        answer = num1 / num2;
        System.out.println(num1 + " / " + num2 + " = " + answer);
    }

    public void mult() {
        answer = num1 * num2;
        System.out.println(num1 + " * " + num2 + " = " + answer);
    }

    // public double check() {
    //     Operations ops = 
    // }

    


    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        

        System.out.print("Enter a number: ");
        int num1 = scan.nextInt();


        System.out.print("Enter another number: ");
        int num2 = scan.nextInt();

        System.out.print("Choose an operation(ADD, SUBTRACT, DIVIDE, MULTIPLY, ALL)");
        String op = scan.nextLine();

        // If the variable op matches one of the string names from the enumerations, it'll choose that equation, or it'll ask again or say error (or both, haven't decided)
        



        calculator.add();
        calculator.sub();
        calculator.mult();
        calculator.div();

        scan.close();

    
    }
}