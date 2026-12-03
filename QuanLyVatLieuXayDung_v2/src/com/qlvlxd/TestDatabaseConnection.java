
package com.qlvlxd;

import com.qlvlxd.database.DatabaseConnection;
import java.sql.Connection;

public class TestDatabaseConnection {

    public static void main(String[] args) {

        Connection connection =
                DatabaseConnection.getConnection();

        if (connection != null) {

            System.out.println("================================");
            System.out.println("KET NOI DATABASE THANH CONG!");
            System.out.println("Database: Vat_lieu_xay_dung");
            System.out.println("================================");

            try {
                connection.close();
                System.out.println("Da dong ket noi.");

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {

            System.out.println("KET NOI DATABASE THAT BAI!");
        }
    }
}
