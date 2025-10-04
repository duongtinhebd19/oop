package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            File file = new File("DATA.in");
            Scanner in = new Scanner(file);
            long tong = 0;
            while (in.hasNextLine()) {
                String line = in.nextLine();
                String[] parts = line.trim().split("\\s+");
                for(String v : parts) {
                    try {
                        int value = Integer.parseInt(v);
                        tong += value;
                    } catch (NumberFormatException e) {

                    }
                }
            }
            System.out.println(tong);
            in.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
