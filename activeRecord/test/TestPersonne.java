import activeRecord.Personne;
import org.junit.jupiter.api.Test;
import java.sql.SQLException;
import static org.junit.jupiter.api.Assertions.*;
import activeRecord.DBConnection;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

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
    @Test
    void testFindByName() throws SQLException {
        assertEquals(1, Personne.findByName("Spielberg").size());
    }

    @Test
    void testFindByNameInexistant() throws SQLException {
        assertEquals(0, Personne.findByName("Toto").size());
    }

    @BeforeEach
    void init() throws SQLException {
        DBConnection.setNomDB("testpersonne2");
        Personne.createTable();

        new Personne("Spielberg", "Steven").save();
        new Personne("Scott", "Ridley").save();
        new Personne("Kubrick", "Stanley").save();
        new Personne("Fincher", "David").save();
    }

    @AfterEach
    void fin() throws SQLException {
        Personne.deleteTable();
        DBConnection.setNomDB("testpersonne");
    }

    @Test
    void testDelete() throws SQLException {
        Personne p = Personne.findById(1);
        p.delete();
        assertNull(Personne.findById(1));
    }

    @Test
    void testSaveNew() throws SQLException {
        Personne p = new Personne("Dupont", "Jean");
        p.save();
        assertEquals(5, Personne.findAll().size());
    }

    @Test
    void testUpdate() throws SQLException {
        Personne p = Personne.findById(1);
        p.setNom("Dupont");
        p.save();
        assertEquals(1, Personne.findByName("Dupont").size());
        assertEquals(4, Personne.findAll().size());
    }
}