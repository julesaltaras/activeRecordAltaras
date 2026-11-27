import activeRecord.Personne;
import org.junit.jupiter.api.Test;
import java.sql.SQLException;
import static org.junit.jupiter.api.Assertions.*;

class TestPersonne {

    @Test
    void testFindAll() throws SQLException {
        assertEquals(4, Personne.findAll().size());
    }

    @Test
    void testFindById() throws SQLException {
        assertNotNull(Personne.findById(1));
    }

    @Test
    void testFindByIdInexistant() throws SQLException {
        assertNull(Personne.findById(100));
    }
}