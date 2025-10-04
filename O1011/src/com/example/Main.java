package com.example;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = Integer.parseInt(in.nextLine());
        while (t-- > 0) {
            List<Integer> lst = new ArrayList<Integer>();
            int n = Integer.parseInt(in.nextLine());
            String[] parts = in.nextLine().split("\\s+");
            for(String p : parts) {
                lst.add(Integer.parseInt(p));
            }
            List<Integer> lst1 =  lst.stream().distinct().sorted().filter(v -> v.intValue()%2 == 0).collect(Collectors.toList());
            List<Integer> lst2 = lst.stream().distinct().sorted(Comparator.reverseOrder()).filter(v -> v.intValue()%2 == 1).collect(Collectors.toList());
            if(!lst1.isEmpty()) {
                for(int i = 0; i < lst1.size(); i++) {
                    if(i != lst1.size()-1) System.out.print(lst1.get(i) + " ");
                    else System.out.println(lst1.get(i));
                }
            }
            if(!lst2.isEmpty()){
                for(int i = 0; i < lst2.size(); i++) {
                    if(i != lst2.size()-1) System.out.print(lst2.get(i) + " ");
                    else System.out.println(lst2.get(i));
                }
            }
        }
    }
}
