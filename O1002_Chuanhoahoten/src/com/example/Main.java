package com.example;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = Integer.parseInt(in.nextLine());
        while (n-- > 0) {
            String name = in.nextLine();
            String[] parts = name.trim().split(" ");

            StringBuilder stName = new StringBuilder();
            for(String s : parts) {
                if(!s.isEmpty()) {
                    stName.append(Character.toUpperCase(s.charAt(0)));
                    stName.append(s.substring(1).toLowerCase());
                    stName.append(" ");
                }
            }
            System.out.println(stName.toString().trim());
        }
    }
}
