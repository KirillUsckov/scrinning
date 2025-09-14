package ru.kduskov;

public class Main {
    public static void main(String[] args) {
        System.out.println(calculateFactorial(0));
        System.out.println(calculateFactorial(3));
        System.out.println(calculateFactorial(-1));
    }

    private static long calculateFactorial(int number) {
        if(number < 0)
            throw new IllegalArgumentException("Factorial cannot be calculated for negative numbers");
        int result = number;
        for(int i = 1; i < number; i++) {
            result *= i;
        }
        return result;
    }
}