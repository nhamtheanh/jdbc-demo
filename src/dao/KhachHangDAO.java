package dao;

import database.JDBCUtil;
import model.KhachHang;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class KhachHangDAO implements DAOInterface<KhachHang>{
    public static KhachHangDAO getInstance() {
        return new KhachHangDAO();
    }

    @Override
    public int add(KhachHang k) {
        int result = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            Statement st = con.createStatement();

            String sql = "INSERT INTO khachhang(id, hoVaTen, ngaySinh, diaChi)" + " VALUES("
                    + k.getId() + " , '"
                    + k.getHoVaTen()+ "' , '"
                    + k.getNgaySinh() + "' , '"
                    + k.getDiaChi() + "')";
            System.out.println(sql);
            result = st.executeUpdate(sql);
            System.out.println("So dong da thay doi" + result);
            JDBCUtil.close(con);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public int update(KhachHang k) {
        int result = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            Statement st = con.createStatement();

            String sql = "UPDATE khachhang"
                    + " SET hoVaTen = '" + k.getHoVaTen() + "' ,"
                    + " ngaySinh = '" + k.getNgaySinh() + "' ,"
                    + " diaChi = '" + k.getDiaChi() + "' "
                    + "WHERE id="+ k.getId();

            System.out.println(sql);
            result = st.executeUpdate(sql);

            JDBCUtil.close(con);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        System.out.println("So dong da thay doi" + result);
        return result;
    }

    @Override
    public int delete(KhachHang k) {
        int result = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            Statement st = con.createStatement();

            String sql = "DELETE FROM khachhang WHERE id = " + k.getId() ;

            System.out.println(sql);
            result = st.executeUpdate(sql);

            JDBCUtil.close(con);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        System.out.println("So dong da xoa" + result);
        return result;
    }

    @Override
    public ArrayList<KhachHang> getAll() {
        return null;
    }

    @Override
    public KhachHang selectById(KhachHang k) {
        return null;
    }

    @Override
    public ArrayList<KhachHang> selectByCondition(String condition) {
        return null;
    }
}
