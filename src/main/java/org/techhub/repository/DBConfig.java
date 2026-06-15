package org.techhub.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBConfig {

    protected Connection con;
    protected PreparedStatement stmt;
    protected ResultSet rs;

    public DBConfig() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            String url =
            "jdbc:mysql://localhost:3306/leave_management";

            String username = "root";

            String password = "root";

            con = DriverManager.getConnection(
                    url,
                    username,
                    password);

            System.out.println(
            "Database Connected Successfully");

        } catch (Exception e) {

            System.out.println(
            "Database Connection Failed");

            e.printStackTrace();
        }
    }
}