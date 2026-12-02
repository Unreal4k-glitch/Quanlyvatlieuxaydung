
package com.qlvlxd.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Thông tin kết nối SQL Server
    private static final String URL =
            "jdbc:sqlserver://localhost;"
            + "instanceName=SQLEXPRESS01;"
            + "databaseName=Vat_lieu_xay_dung;"
            + "integratedSecurity=true;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    // Hàm kết nối database
    public static Connection getConnection() {

        try {

            // Nạp SQL Server JDBC Driver
            Class.forName(
                    "com.microsoft.sqlserver.jdbc.SQLServerDriver"
            );

            // Thực hiện kết nối
            Connection connection =
                    DriverManager.getConnection(URL);

            System.out.println(
                    "Ket noi SQL Server thanh cong!"
            );

            return connection;

        } catch (ClassNotFoundException e) {

            System.out.println(
                    "Khong tim thay SQL Server JDBC Driver!"
            );

            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println(
                    "Ket noi SQL Server that bai!"
            );

            e.printStackTrace();
        }

        return null;
    }
}
