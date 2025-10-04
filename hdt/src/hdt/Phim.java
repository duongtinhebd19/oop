package hdt;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Phim implements Comparable<Phim>{
    private String maPhim, tenPhim, thuTu;
    Date ngayKhoiChieu;
    private TheLoaiPhim theLoai;
    private int soTap;

    public String getThuTu() {
        return thuTu;
    }

    public void setThuTu(String thuTu) {
        this.thuTu = thuTu;
    }

    public Phim(String maPhim, String tenPhim, String ngayKhoiChieu, TheLoaiPhim theLoai, int soTap) throws ParseException {
        this.maPhim = maPhim;
        this.tenPhim = tenPhim;
        this.ngayKhoiChieu = new SimpleDateFormat("dd/MM/yyyy").parse(ngayKhoiChieu);
        this.theLoai = theLoai;
        this.soTap = soTap;
    }

//    public Phim(String maPhim, String tenPhim, String ngayKhoiChieu, TheLoaiPhim theLoai, int soTap) throws ParseException {
//        this.maPhim = maPhim;
//        this.tenPhim = tenPhim;
//        this.ngayKhoiChieu = new SimpleDateFormat("dd/MM/yyyy").parse(ngayKhoiChieu);
//        this.theLoai = theLoai;
//        this.soTap = soTap;
//    }

    @Override
    public int compareTo(Phim o) {
        int cmpNgay = this.ngayKhoiChieu.compareTo(o.ngayKhoiChieu);
        if(cmpNgay != 0) return cmpNgay;
        int cmpTen = this.tenPhim.compareTo(o.tenPhim);
        if(cmpTen != 0) return  cmpTen;
        return Integer.compare(o.soTap, this.soTap);
    }

    @Override
    public String toString() {
        return  this.maPhim + " " + this.getTheLoai().getTenTheLoai() + " "
                + new SimpleDateFormat("dd/MM/yyyy").format(this.ngayKhoiChieu) + " "
                + this.tenPhim + " " + this.soTap;
    }

    public String getMaPhim() {
        return maPhim;
    }

    public void setMaPhim(String maPhim) {
        this.maPhim = maPhim;
    }

    public String getTenPhim() {
        return tenPhim;
    }

    public void setTenPhim(String tenPhim) {
        this.tenPhim = tenPhim;
    }

    public Date getNgayKhoiChieu() {
        return ngayKhoiChieu;
    }

    public void setNgayKhoiChieu(Date ngayKhoiChieu) {
        this.ngayKhoiChieu = ngayKhoiChieu;
    }

    public TheLoaiPhim getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(TheLoaiPhim theLoai) {
        this.theLoai = theLoai;
    }

    public int getSoTap() {
        return soTap;
    }

    public void setSoTap(int soTap) {
        this.soTap = soTap;
    }
}
