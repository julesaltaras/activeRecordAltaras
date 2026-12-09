import activeRecord.Film;
import org.junit.jupiter.api.Test;
import java.sql.SQLException;
import static org.junit.jupiter.api.Assertions.*;
import activeRecord.DBConnection;
import activeRecord.Personne;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import activeRecord.RealisateurAbsentException;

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
    void init() throws SQLException, RealisateurAbsentException {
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

    @Test
    void testSave() throws Exception {
        Personne p = Personne.findById(1);
        Film f = new Film("Alien", p);
        f.save();
        assertNotNull(Film.findById(2));
    }

    @Test
    void testUpdate() throws Exception {
        Film f = Film.findById(1);
        f.setTitre("Indiana Jones");
        f.save();
        assertNull(Film.findById(2));
        assertEquals("Indiana Jones", Film.findById(1).getTitre());
    }

    @Test
    void testDelete() throws SQLException {
        Film f = Film.findById(1);
        f.delete();
        assertNull(Film.findById(1));
    }

    @Test
    void testFindByRealisateur() throws SQLException {
        Personne p = Personne.findById(1);
        assertEquals(1, Film.findByRealisateur(p).size());
    }

    @Test
    void testRealisateurAbsent() {
        Personne p = new Personne("Dupont", "Jean");
        Film f = new Film("Alien", p);
        assertThrows(RealisateurAbsentException.class, () -> f.save());
    }

    @Test
    void testRealisateurNonEnregistre() throws SQLException {
        Personne p = new Personne("Dupont", "Jean");
        assertEquals(0, Film.findByRealisateur(p).size());
    }

    @Test
    void testSuppressionRealisateur() throws SQLException {
        Personne p = Personne.findById(1);
        assertThrows(SQLException.class, () -> p.delete());
    }
}