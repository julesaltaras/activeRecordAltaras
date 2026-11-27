import activeRecord.Personne;
import org.junit.jupiter.api.Test;
import java.sql.SQLException;
import static org.junit.jupiter.api.Assertions.*;

class TestPersonne {

    @Test
    void testFindAll() throws SQLException {
        assertEquals(4, Personne.findAll().size());
    }
}