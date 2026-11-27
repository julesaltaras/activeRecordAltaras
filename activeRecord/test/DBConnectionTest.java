import activeRecord.DBConnection;
import org.junit.jupiter.api.Test;
import java.sql.*;
import static org.junit.jupiter.api.Assertions.*;

class DBConnectionTest {

    @Test
    void testSingleton() throws SQLException {
        assertSame(DBConnection.getConnection(), DBConnection.getConnection());
    }

    @Test
    void testType() throws SQLException {
        assertInstanceOf(Connection.class, DBConnection.getConnection());
    }

    @Test
    void testChangementDB() throws SQLException {
        Connection c1 = DBConnection.getConnection();

        DBConnection.setNomDB("testpersonne2");

        Connection c2 = DBConnection.getConnection();
        assertNotSame(c1, c2);
        assertEquals("testpersonne2", c2.getCatalog());
    }

    @Test
    void testNouvelleConnexion() throws SQLException {
        Connection c1 = DBConnection.getConnection();
        DBConnection.setNomDB("testpersonne");
        assertNotSame(c1, DBConnection.getConnection());
    }

    @org.junit.jupiter.api.AfterEach
    void reset() throws SQLException {
        DBConnection.setNomDB("testpersonne");
    }
}