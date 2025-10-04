/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hdt;

import java.util.*;
import java.text.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner in = new Scanner(System.in);
        ArrayList<Phim> ds = new ArrayList<>();
        ArrayList<TheLoaiPhim> theLoais = new ArrayList<>();
        String [] parts = in.nextLine().split(" ");
        int n = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        for(int i=1; i<=n; i++){
            TheLoaiPhim a = new TheLoaiPhim("TL" + String.format("%03d", i), in.nextLine());
            theLoais.add(a);
        }

        for(int i=1; i<=m; i++){
            String mtl = in.nextLine();
            String ngay = in.nextLine();
            String tenPhim = in.nextLine();
            int soTap = Integer.parseInt(in.nextLine());
            Phim b = new Phim("P" + String.format("%03d", i), tenPhim, ngay, theLoais.stream().filter(tl -> tl.getMaTheLoai().equals(mtl)).collect(Collectors.toList()).get(0),soTap);
            ds.add(b);
        }
        Collections.sort(ds);
        for(Phim nv : ds){
            System.out.println(nv);
        }
    }
}

