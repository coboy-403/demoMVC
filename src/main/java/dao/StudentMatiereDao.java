
package dao;

import config.Database;
import model.StudentMatiere;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentMatiereDao {

    // Afficher les matières d'un étudiant
    public List<StudentMatiere> findByStudent(int studentId) {

        List<StudentMatiere> liste = new ArrayList<>();

        String sql = "SELECT sm.*, m.NOM " +
                     "FROM student_matieres sm " +
                     "JOIN matieres m ON sm.MATIERE_ID = m.ID " +
                     "WHERE sm.STUDENT_ID = ? " +
                     "ORDER BY m.NOM";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {

                    StudentMatiere sm = new StudentMatiere();

                    sm.setId(rs.getInt("ID"));
                    sm.setStudentId(rs.getInt("STUDENT_ID"));
                    sm.setMatiereId(rs.getInt("MATIERE_ID"));
                    sm.setCoefficient(rs.getDouble("COEFFICIENT"));

                    double note = rs.getDouble("NOTE");
                    sm.setNote(rs.wasNull() ? null : note);

                    sm.setMatiereNom(rs.getString("NOM"));

                    liste.add(sm);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    // Ajouter une matière à un étudiant
    public boolean add(int studentId, int matiereId, double coefficient) {

        String sql = "INSERT INTO student_matieres " +
                     "(STUDENT_ID, MATIERE_ID, COEFFICIENT) " +
                     "VALUES (?, ?, ?)";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, matiereId);
            ps.setDouble(3, coefficient);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Modifier la note et le coefficient
    public boolean update(int id, Double note, double coefficient) {

        String sql = "UPDATE student_matieres " +
                     "SET NOTE = ?, COEFFICIENT = ? WHERE ID = ?";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            if (note == null) {
                ps.setNull(1, Types.DECIMAL);
            } else {
                ps.setDouble(1, note);
            }

            ps.setDouble(2, coefficient);
            ps.setInt(3, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer une matière d'un étudiant
    public boolean delete(int id) {

        String sql = "DELETE FROM student_matieres WHERE ID = ?";

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
