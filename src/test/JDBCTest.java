package test;

import dao.KhachHangDAO;
import dao.SachDAO;
import model.KhachHang;
import model.Sach;

import java.sql.Date;
import java.util.ArrayList;

public class JDBCTest {
    public static void main(String[] args) {
        Sach sach1 = new Sach("1", "cau truc du lieu va giai thuat",100000, 2015);
        Sach sach2 = new Sach("2", "Lap trinh huong doi tuong",150000, 2017);

        KhachHang khach1 = new KhachHang(1,"Nham The Anh", Date.valueOf("2003-01-13"),"Hung Yen");

        ArrayList<Sach> lst = SachDAO.getInstance().selectByCondition("namXuatBan < 2020");

        for (Sach sach : lst) {
            System.out.println(sach);
        }

    }
}
