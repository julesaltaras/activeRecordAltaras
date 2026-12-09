package activeRecord;
import java.sql.*;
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
}