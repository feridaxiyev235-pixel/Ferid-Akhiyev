package org.example;

import javax.crypto.spec.PSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int [] a = {123,423,4554};
        ArrayList<Integer>numbers = new ArrayList<>();
        for (int i = a.length-1 ; i >= 0; i--) {
            numbers.add(a[i]);
        }
        System.out.println(numbers);
    }
}