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
}