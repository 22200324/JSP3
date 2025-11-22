package org.example.jsp3.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCUtil {

    private static final String URL =
            "jdbc:mariadb://walab.handong.edu:3306/W25_22200324";
    private static final String USER = "W25_22200324";
    private static final String PASSWORD = "fua5Iy";

    public static Connection getConnection() {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("DB 연결 오류: " + e);
        }
        return null;
    }
}
