package vamshi.customexception;

import java.util.Scanner;

public class ExceptionExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        try {

            if (age >= 18) {
                System.out.println("Eligible to vote");
            } else {
                throw new InvalidAgeException("Unable to vote");
            }

        } catch (InvalidAgeException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("Your age : " + age);

    }
}