package activeRecord;

import java.sql.*;

public class DBConnection {
    private static Connection connect;
    private static String nomDB = "testpersonne";
    private static String user = "root";
    private static String password = "";
    private static String serveur = "127.0.0.1:3306";

    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        if (connect == null || connect.isClosed()) {
            connect = DriverManager.getConnection(
                    "jdbc:mysql://" + serveur + "/" + nomDB, user, password);
        }
        return connect;
    }
}