package dao;

import database.JDBCUtil;
import model.User;

import java.sql.*;
import java.util.ArrayList;

public class UserDAO implements DAOInterface<User>{
    public static UserDAO getInstance() {
        return new UserDAO();
    }

    @Override
    public int add(User u) {
        int result = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "INSERT INTO user(username, password, hoVaTen )" + "VALUES(?,?,?) ";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getHoVaTen());


            System.out.println(sql);
            result = ps.executeUpdate();
            System.out.println("So dong da thay doi" + result);
            JDBCUtil.close(con);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public int update(User u) {
        int result = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "UPDATE user"
                    + " SET password = ?"
                    + ", hoVaTen = ? "
                    + "WHERE username =?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, u.getPassword());
            ps.setString(2, u.getHoVaTen());
            ps.setString(3, u.getUsername());

            System.out.println(sql);
            result = ps.executeUpdate();

            JDBCUtil.close(con);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        System.out.println("So dong da thay doi" + result);
        return result;
    }

    @Override
    public int delete(User u) {
        int result = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "DELETE FROM user WHERE username =?" ;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, u.getUsername());

            System.out.println(sql);
            result = ps.executeUpdate();

            JDBCUtil.close(con);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        System.out.println("So dong da xoa" + result);
        return result;
    }

    @Override
    public ArrayList<User> getAll() {
        ArrayList<User> result = new ArrayList<>();
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "SELECT * FROM user";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                String username = rs.getString("username");
                String password = rs.getString("password");
                String hoVaTen = rs.getString("hoVaTen");

                User s = new User(username, password, hoVaTen);
                result.add(s);
            }
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public User selectById(User u) {
        User result = null;

        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "SELECT * from user WHERE username = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, u.getUsername());

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                String username = rs.getString("username");
                String password = rs.getString("password");
                String hoVaTen = rs.getString("hoVaTen");
                result = new User(username, password, hoVaTen);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public ArrayList<User> selectByCondition(String condition) {
        ArrayList<User> result = new ArrayList<>();
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "SELECT * from user WHERE " + condition +";";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                String username = rs.getString("username");
                String password = rs.getString("password");
                String hoVaTen = rs.getString("hoVaTen");

                User s = new User(username, password, hoVaTen);
                result.add(s);
            }
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
        return result;
    }
}
