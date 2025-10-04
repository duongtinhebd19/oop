package com.example;

import java.math.BigInteger;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = Integer.parseInt(in.nextLine());
        while (n-- > 0) {
            BigInteger a = new BigInteger(in.nextLine());
            BigInteger b = new BigInteger(in.nextLine());
            BigInteger kq = a.gcd(b);
            System.out.println(kq);
        }
    }
}
