package org.techhub.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import org.techhub.model.UserModel;

public class UserRepositoryImpl extends DBConfig
implements UserRepository {

    @Override
    public ArrayList<UserModel> getAllEmployees() {

        ArrayList<UserModel> list =
        new ArrayList<UserModel>();

        try {

            PreparedStatement ps =
            con.prepareStatement(
            "select * from users where role='employee'");

            ResultSet rs =
            ps.executeQuery();

            while(rs.next()) {

                UserModel user =
                new UserModel();

                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));

                list.add(user);
            }

        } catch(Exception ex) {

            ex.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean deleteEmployee(int id) {

        try {

            // delete employee leaves first

            PreparedStatement ps1 =
            con.prepareStatement(

            "delete from leaves where user_id=?"

            );

            ps1.setInt(1, id);

            ps1.executeUpdate();

            // delete employee

            PreparedStatement ps2 =
            con.prepareStatement(

            "delete from users where id=?"

            );

            ps2.setInt(1, id);

            int value =
            ps2.executeUpdate();

            return value > 0;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    
    @Override
    public UserModel loginUser(
            String email,
            String password) {

        try {

            PreparedStatement ps =
            con.prepareStatement(
            "select * from users where email=? and password=?");

            ps.setString(1, email);

            ps.setString(2, password);

            ResultSet rs =
            ps.executeQuery();

            if(rs.next()) {

                UserModel user =
                new UserModel();

                user.setId(
                rs.getInt("id"));

                user.setName(
                rs.getString("name"));

                user.setEmail(
                rs.getString("email"));

                user.setRole(
                rs.getString("role"));

                return user;
            }
            

        } catch(Exception ex) {

            ex.printStackTrace();
        }

        return null;
    }
    
    @Override
    public boolean registerUser(
            UserModel model) {

        try {

            PreparedStatement ps =
            con.prepareStatement(
            "insert into users(name,email,password,role) values(?,?,?,?)");

            ps.setString(
            1,
            model.getName());

            ps.setString(
            2,
            model.getEmail());

            ps.setString(
            3,
            model.getPassword());

            ps.setString(
            4,
            model.getRole());

            int value =
            ps.executeUpdate();

            return value > 0;

        } catch(Exception ex) {

            ex.printStackTrace();
        }

        return false;
    }
}