package org.techhub.repository;

import java.sql.*;

public class TestDB {
    public static void main(String[] args) {

        try {
        	String url = "jdbc:sqlserver://Localhost\\SQLEXPRESS;databaseName=leave_management;encrypt=true;trustServerCertificate=true";
            String user = "sa";
            String pass = "1234";

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            Connection con = DriverManager.getConnection(url, user, pass);

            System.out.println("✅ DB Connected Successfully");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT DB_NAME()");

            if (rs.next()) {
                System.out.println("Connected DB: " + rs.getString(1));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}