package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 10) {
            System.out.println("3*" + i + "=" + (3 * i));
            i++;

        }


        String text = " ჩემი პირველი დავალება";
        int length = text.length();
        if (length % 2 == 0) {
            System.out.println("ლუწი");
        } else {
            System.out.println("კენტი");
        }


        int[] numbers = {10, 20, 30, 40, 50, 60, 70, 80, 90};

        for (int j = 0; j < numbers.length; j++) {
            if (j == 4) {continue; }

            System.out.println(numbers[j]);
        }

    }


    }
