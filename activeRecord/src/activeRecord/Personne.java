package activeRecord;

import java.sql.*;
import java.util.ArrayList;

public class Personne {
    private int id = -1;
    private String nom;
    private String prenom;

    public Personne(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    public static ArrayList<Personne> findAll() throws SQLException {
        ArrayList<Personne> liste = new ArrayList<>();
        Connection connect = DBConnection.getConnection();
        Statement stmt = connect.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM personne");

        while (rs.next()) {
            String nom = rs.getString("nom");
            String prenom = rs.getString("prenom");
            int id = rs.getInt("id");

            Personne p = new Personne(nom, prenom);
            p.id = id;
            liste.add(p);
        }

        rs.close();
        stmt.close();
        return liste;
    }

    public static Personne findById(int id) throws SQLException {
        Connection connect = DBConnection.getConnection();
        PreparedStatement prep = connect.prepareStatement("SELECT * FROM personne WHERE id=?");
        prep.setInt(1, id);
        ResultSet rs = prep.executeQuery();

        Personne p = null;

        if (rs.next()) {
            String nom = rs.getString("nom");
            String prenom = rs.getString("prenom");
            p = new Personne(nom, prenom);
            p.id = id;
        }

        rs.close();
        prep.close();
        return p;
    }
    public static ArrayList<Personne> findByName(String nom) throws SQLException {
        ArrayList<Personne> liste = new ArrayList<>();
        Connection connect = DBConnection.getConnection();
        PreparedStatement prep = connect.prepareStatement("SELECT * FROM personne WHERE nom=?");
        prep.setString(1, nom);
        ResultSet rs = prep.executeQuery();

        while (rs.next()) {
            String prenom = rs.getString("prenom");
            int id = rs.getInt("id");

            Personne p = new Personne(nom, prenom);
            p.id = id;
            liste.add(p);
        }

        rs.close();
        prep.close();
        return liste;
    }

    public static void createTable() throws SQLException {
        Connection connect = DBConnection.getConnection();
        Statement stmt = connect.createStatement();
        stmt.executeUpdate("CREATE TABLE personne (id INT AUTO_INCREMENT PRIMARY KEY, nom VARCHAR(40) NOT NULL, prenom VARCHAR(40) NOT NULL)");
        stmt.close();
    }

    public static void deleteTable() throws SQLException {
        Connection connect = DBConnection.getConnection();
        Statement stmt = connect.createStatement();
        stmt.executeUpdate("DROP TABLE personne");
        stmt.close();
    }

    public void delete() throws SQLException {
        if (id != -1) {
            Connection connect = DBConnection.getConnection();
            PreparedStatement prep = connect.prepareStatement("DELETE FROM personne WHERE id=?");
            prep.setInt(1, id);
            prep.executeUpdate();
            prep.close();
            id = -1;
        }
    }

    public void save() throws SQLException {
        if (id == -1) {
            saveNew();
        } else {
            update();
        }
    }

    private void saveNew() throws SQLException {
        Connection connect = DBConnection.getConnection();
        PreparedStatement prep = connect.prepareStatement(
                "INSERT INTO personne (nom, prenom) VALUES (?,?)",
                Statement.RETURN_GENERATED_KEYS);

        prep.setString(1, nom);
        prep.setString(2, prenom);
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
                "UPDATE personne SET nom=?, prenom=? WHERE id=?");

        prep.setString(1, nom);
        prep.setString(2, prenom);
        prep.setInt(3, id);
        prep.executeUpdate();
        prep.close();
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getId() {
        return id;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }
}