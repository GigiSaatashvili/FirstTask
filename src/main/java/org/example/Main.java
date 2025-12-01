package org.example;

import java.util.Scanner;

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
            if (j == 4) {
                continue;
            }

            System.out.println(numbers[j]);
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("ხმოვნების რაოდენობა: ");
        String sentence = sc.nextLine();

        int count = 0;

        for (int u = 0; u < sentence.length(); u++) {
            char ch = sentence.charAt(u);

            if (ch == 'ა' || ch == 'ე' || ch == 'ი' || ch == 'ო' || ch == 'უ') {
                count++;
            }
        }
        System.out.println("ხმოვნების რაოდენობა: " + count);

        System.out.print("შემოიტანე ტექსტი მეორე ამოცანისთვის: ");
        String text2 = sc.nextLine();

        String consonants = "ბგდვზთკლმნპჟრსტფქღშჩცძწჭხჯჰ";

        int u = 0;
        int count2 = 0;

        while (u < text2.length()) {
            char ch = text2.charAt(u);
            if (consonants.contains(String.valueOf(ch))) {
                count2++;
            }
            u++;
        }
        System.out.println("თანხმოვნების რაოდენობა: " + count2);
            }
        }










