package activeRecord;

import java.sql.*;

public class PrincipaleJDBC {

    public static void main(String[] args) {

        try {
            Connection connect = DBConnection.getConnection();

            // creation de la table personne
            String createString = "CREATE TABLE personne ("
                    + "id INTEGER AUTO_INCREMENT, "
                    + "nom varchar(40) NOT NULL, "
                    + "prenom varchar(40) NOT NULL, PRIMARY KEY (id))";
            Statement stmt = connect.createStatement();
            stmt.executeUpdate(createString);

            // ajout de personne avec requete preparee
            String SQLPrep = "INSERT INTO personne (nom, prenom) VALUES (?,?);";
            PreparedStatement prep;
            prep = connect.prepareStatement(SQLPrep,
                    Statement.RETURN_GENERATED_KEYS);
            prep.setString(1, "Steven");
            prep.setString(2, "Spielberg");
            prep.executeUpdate();

            SQLPrep = "INSERT INTO personne (nom, prenom) VALUES (?,?);";
            prep = connect.prepareStatement(SQLPrep,
                    Statement.RETURN_GENERATED_KEYS);
            prep.setString(1, "Ridley");
            prep.setString(2, "Scott");
            prep.executeUpdate();

            // recuperation du dernier id
            int autoInc = -1;
            ResultSet rs = prep.getGeneratedKeys();
            if (rs.next()) {
                autoInc = rs.getInt(1);
            }
            System.out.println("**** id utilise lors de l'ajout ****");
            System.out.println(autoInc);

            // affichage de toutes les personnes
            System.out.println("***** AFFICHE TOUTES PERSONNES *****");
            SQLPrep = "SELECT * FROM personne;";
            PreparedStatement prep1 = connect.prepareStatement(SQLPrep);
            prep1.execute();
            rs = prep1.getResultSet();

            while (rs.next()) {
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                int id = rs.getInt("id");
                System.out.println("-> (" + id + ") " + nom + ", " + prenom);
            }

            // suppression de la personne 1
            prep = connect.prepareStatement("DELETE FROM personne WHERE id=?");
            prep.setInt(1, 1);
            prep.execute();

            // affichage de la personne 2
            System.out.println("***** AFFICHE PERSONNE 2 *****");
            SQLPrep = "SELECT * FROM personne WHERE id=?;";
            prep1 = connect.prepareStatement(SQLPrep);
            prep1.setInt(1, 2);
            prep1.execute();
            rs = prep1.getResultSet();

            if (rs.next()) {
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                int id = rs.getInt("id");
                System.out.println("-> (" + id + ") " + nom + ", " + prenom);
            }

            // mise a jour de la personne 2
            String SQLprep = "UPDATE personne SET nom=?, prenom=? WHERE id=?;";
            prep1 = connect.prepareStatement(SQLprep);
            prep1.setString(1, "R_i_d_l_e_y");
            prep1.setString(2, "S_c_o_t_t");
            prep1.setInt(3, 2);
            prep1.execute();

            // affichage apres modification
            System.out.println("***** AFFICHE PERSONNE 2 après modif *****");
            SQLPrep = "SELECT * FROM personne WHERE id=?;";
            prep1 = connect.prepareStatement(SQLPrep);
            prep1.setInt(1, 2);
            prep1.execute();
            rs = prep1.getResultSet();

            if (rs.next()) {
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                int id = rs.getInt("id");
                System.out.println("-> (" + id + ") " + nom + ", " + prenom);
            }

            // suppression de la table personne
            String drop = "DROP TABLE personne";
            stmt = connect.createStatement();
            stmt.executeUpdate(drop);

        } catch (SQLException e) {
            System.out.println("*** ERREUR SQL ***");
            e.printStackTrace();
        }
    }
}