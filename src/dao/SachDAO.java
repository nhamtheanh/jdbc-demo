package dao;

import com.mysql.cj.protocol.Resultset;
import database.JDBCUtil;
import model.KhachHang;
import model.Sach;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class SachDAO implements DAOInterface<Sach>{
    public static SachDAO getInstance() {
        return new SachDAO();
    }

    @Override
    public int add(Sach s) {
        int result = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            Statement st = con.createStatement();

            String sql = "INSERT INTO sach(id, tenSach, giaBan, namXuatBan)" + " VALUES('"
                        + s.getId() + "' , '"
                        + s.getTensach()+ "' , "
                        + s.getGiaban() + ", "
                        + s.getNamxuatban() + ")";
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
    public int update(Sach s) {
        int result = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            Statement st = con.createStatement();

            String sql = "UPDATE sach"
                        + " SET tenSach = '" + s.getTensach() + "' ,"
                        + " giaBan = " + s.getGiaban() + " ,"
                        + " namXuatBan = " + s.getNamxuatban() + " "
                        + "WHERE id='"+ s.getId() + "'";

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
    public int delete(Sach sach) {
        int result = 0;
        try {
            Connection con = JDBCUtil.getConnection();

            Statement st = con.createStatement();

            String sql = "DELETE FROM sach WHERE id ='" + sach.getId() + "'";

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
    public ArrayList<Sach> getAll() {
        ArrayList<Sach> result = new ArrayList<>();
        try {
            Connection con = JDBCUtil.getConnection();

            Statement st = con.createStatement();

            String sql = "SELECT * FROM sach";

            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                String id = rs.getString("id");
                String tenSach = rs.getString("tenSach");
                float giaBan = rs.getFloat("giaBan");
                int namXuatBan = rs.getInt("namXuatBan");

                Sach s = new Sach(id, tenSach, giaBan, namXuatBan);
                result.add(s);
            }
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public Sach selectById(Sach s) {
        Sach result = null;

        try {
            Connection con = JDBCUtil.getConnection();

            Statement st = con.createStatement();

            String sql = "SELECT * from sach WHERE id = '" + s.getId() +"';";

            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                String id = rs.getString("id");
                String tenSach = rs.getString("tenSach");
                float giaBan = rs.getFloat("giaBan");
                int namXuatBan = rs.getInt("namXuatBan");

                result = new Sach(id, tenSach, giaBan, namXuatBan);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public ArrayList<Sach> selectByCondition(String condition) {
        ArrayList<Sach> result = new ArrayList<>();
        try {
            Connection con = JDBCUtil.getConnection();

            Statement st = con.createStatement();

            String sql = "SELECT * from sach WHERE " + condition +";";

            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                String id = rs.getString("id");
                String tenSach = rs.getString("tenSach");
                float giaBan = rs.getFloat("giaBan");
                int namXuatBan = rs.getInt("namXuatBan");

                Sach s = new Sach(id, tenSach, giaBan, namXuatBan);
                result.add(s);
            }
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
        return result;
    }
}
