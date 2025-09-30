package test;

import dao.UserDAO;
import model.User;

public class TestUser {
    public static void main(String[] args) {
        User user1 = new User("nhamtheanh","123456", "Nham The Anh");
        User user2 = new User("nhamtheanh1","123456", "Nham The Em");
        User user = new User("nhamtheanh0","123456", "Nham The Cha");
        UserDAO.getInstance().add(user);
        UserDAO.getInstance().add(user1);
        UserDAO.getInstance().add(user2);
//        UserDAO.getInstance().add(user2);

        User user3 = new User("nhamtheanh0","0000000", "Nham The Anh");
        //UserDAO.getInstance().update(user3);
        //UserDAO.getInstance().delete(user);
        //System.out.println(UserDAO.getInstance().selectByCondition("NOT password = ''"));



    }
}
