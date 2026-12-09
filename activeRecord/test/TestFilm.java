import activeRecord.Film;
import org.junit.jupiter.api.Test;
import java.sql.SQLException;
import static org.junit.jupiter.api.Assertions.*;

class TestFilm {

    @Test
    void testFindById() throws SQLException {
        assertNotNull(Film.findById(1));
    }

    @Test
    void testFindByIdInexistant() throws SQLException {
        assertNull(Film.findById(100));
    }
}