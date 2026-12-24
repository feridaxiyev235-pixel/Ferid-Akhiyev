package org.example;

import java.util.Arrays;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
       String a = "SalaS";
       String Salam = new StringBuilder(a).reverse().toString();
       if (a.equals(Salam)){
           System.out.println("Dogrudur");
       }else
        System.out.println("Yalnisdir");
    }
}


