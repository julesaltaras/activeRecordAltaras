package activeRecord;
import java.sql.*;
import java.util.ArrayList;

public class Film {
    private int id = -1;
    private String titre;
    private int id_real;

    public Film(String titre, Personne realisateur) {
        this.titre = titre;
        this.id_real = realisateur.getId();
    }

    private Film(int id, String titre, int id_real) {
        this.id = id;
        this.titre = titre;
        this.id_real = id_real;
    }

    public static Film findById(int id) throws SQLException {
        Connection connect = DBConnection.getConnection();
        PreparedStatement prep = connect.prepareStatement("SELECT * FROM film WHERE id=?");
        prep.setInt(1, id);
        ResultSet rs = prep.executeQuery();

        Film f = null;

        if (rs.next()) {
            String titre = rs.getString("titre");
            int id_real = rs.getInt("id_rea");
            f = new Film(id, titre, id_real);
        }

        rs.close();
        prep.close();
        return f;
    }

    public Personne getRealisateur() throws SQLException {
        return Personne.findById(id_real);
    }

    public static void createTable() throws SQLException {
        Connection connect = DBConnection.getConnection();
        Statement stmt = connect.createStatement();
        stmt.executeUpdate("CREATE TABLE film (id INT AUTO_INCREMENT PRIMARY KEY, titre VARCHAR(40) NOT NULL, id_rea INT, FOREIGN KEY (id_rea) REFERENCES personne(id))");
        stmt.close();
    }

    public static void deleteTable() throws SQLException {
        Connection connect = DBConnection.getConnection();
        Statement stmt = connect.createStatement();
        stmt.executeUpdate("DROP TABLE film");
        stmt.close();
    }

    public void save() throws SQLException, RealisateurAbsentException {
        if (id_real == -1) {
            throw new RealisateurAbsentException();
        }

        if (id == -1) {
            saveNew();
        } else {
            update();
        }
    }

    private void saveNew() throws SQLException {
        Connection connect = DBConnection.getConnection();
        PreparedStatement prep = connect.prepareStatement(
                "INSERT INTO film (titre, id_rea) VALUES (?,?)",
                Statement.RETURN_GENERATED_KEYS);

        prep.setString(1, titre);
        prep.setInt(2, id_real);
        prep.executeUpdate();

        ResultSet rs = prep.getGeneratedKeys();
        if (rs.next()) {
            id = rs.getInt(1);
        }

        rs.close();
        prep.close();
    }

    private void update() throws SQLException {
        Connection connect = DBConnection.getConnection();
        PreparedStatement prep = connect.prepareStatement(
                "UPDATE film SET titre=?, id_rea=? WHERE id=?");

        prep.setString(1, titre);
        prep.setInt(2, id_real);
        prep.setInt(3, id);
        prep.executeUpdate();
        prep.close();
    }

    public void delete() throws SQLException {
        if (id != -1) {
            Connection connect = DBConnection.getConnection();
            PreparedStatement prep = connect.prepareStatement(
                    "DELETE FROM film WHERE id=?");
            prep.setInt(1, id);
            prep.executeUpdate();
            prep.close();
            id = -1;
        }
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getTitre() {
        return titre;
    }

    public static ArrayList<Film> findByRealisateur(Personne p) throws SQLException {
        ArrayList<Film> liste = new ArrayList<>();
        Connection connect = DBConnection.getConnection();
        PreparedStatement prep = connect.prepareStatement("SELECT * FROM film WHERE id_rea=?");
        prep.setInt(1, p.getId());
        ResultSet rs = prep.executeQuery();

        while (rs.next()) {
            int id = rs.getInt("id");
            String titre = rs.getString("titre");
            int id_real = rs.getInt("id_rea");

            Film f = new Film(id, titre, id_real);
            liste.add(f);
        }

        rs.close();
        prep.close();
        return liste;
    }

    public int getId() {
        return id;
    }
}