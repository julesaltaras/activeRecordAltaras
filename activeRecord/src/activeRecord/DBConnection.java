package activeRecord;

import java.sql.*;

public class DBConnection {
    private static Connection connect;
    private static String nomDB = "testpersonne";
    private static String user = "root";
    private static String password = "";
    private static String serveur = "127.0.0.1:3306";

    private DBConnection() throws SQLException {
        connect = DriverManager.getConnection(
                "jdbc:mysql://" + serveur + "/" + nomDB, user, password);
    }

    public static synchronized Connection getConnection() throws SQLException {
        if (connect == null || connect.isClosed()) {
            new DBConnection();
        }
        return connect;
    }

    public static synchronized void setNomDB(String nomDB) throws SQLException {
        if (connect != null) {
            connect.close();
        }
        DBConnection.nomDB = nomDB;
        connect = null;
    }
}