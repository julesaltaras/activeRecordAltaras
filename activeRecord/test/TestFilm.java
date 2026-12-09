import activeRecord.Film;
import org.junit.jupiter.api.Test;
import java.sql.SQLException;
import static org.junit.jupiter.api.Assertions.*;
import activeRecord.DBConnection;
import activeRecord.Personne;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

class TestFilm {

    @Test
    void testFindById() throws SQLException {
        assertNotNull(Film.findById(1));
    }

    @Test
    void testFindByIdInexistant() throws SQLException {
        assertNull(Film.findById(100));
    }

    @Test
    void testGetRealisateur() throws SQLException {
        Film f = Film.findById(1);
        assertEquals(1, f.getRealisateur().getId());
    }

    @BeforeEach
    void init() throws SQLException {
        DBConnection.setNomDB("testpersonne2");
        Personne.createTable();
        Film.createTable();

        Personne p = new Personne("Spielberg", "Steven");
        p.save();
        new Film("Arche perdue", p).save();
    }

    @AfterEach
    void fin() throws SQLException {
        Film.deleteTable();
        Personne.deleteTable();
        DBConnection.setNomDB("testpersonne");
    }
}