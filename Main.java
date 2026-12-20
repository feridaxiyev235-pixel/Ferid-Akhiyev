package org.example;

import javax.crypto.spec.PSource;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
     Random random = new Random (100);
    int [] Students = {123,4334,535,634};
    int c = 0;
        for (int i = 0; i < Students.length ;i++) {
            c = c + Students[i];

        }
        int k = Arrays.stream(Students).max().getAsInt();
        int b = Arrays.stream(Students).min().getAsInt();
        double average = (double) c / Students.length;
        System.out.println(average);
        System.out.println("en boyuk  "+ k);
        System.out.println("en kicik  " + b);
    }
}