package com.dk.dao;

import com.mysql.cj.jdbc.MysqlDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() {
        MysqlDataSource ds = new MysqlDataSource();
        ds.setUser("admin");
        ds.setPassword("root");
        ds.setUrl("jdbc:mysql://localhost:3306/sakila");
        Connection connection = null;

        try {
            connection = ds.getConnection();
        }
        catch (SQLException e)
        {
            System.out.println("Unable to connect database");
        }
        return connection;
    }
}
