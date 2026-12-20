package service;

import dao.StudentMatiereDao;
import model.StudentMatiere;
import java.util.List;

public class StudentMatiereService {

    private StudentMatiereDao dao = new StudentMatiereDao();

    public List<StudentMatiere> getMatieresByStudent(int studentId) {
        if (studentId <= 0) return null;
        return dao.findByStudent(studentId);
    }

    public boolean addMatiere(int studentId, int matiereId, double coefficient) {
        if (studentId <= 0 || matiereId <= 0 || coefficient <= 0) {
            return false;
        }

        return dao.add(studentId, matiereId, coefficient);
    }

    public boolean updateNote(int id, Double note, double coefficient) {
        if (id <= 0 || coefficient <= 0) return false;

        if (note != null && (note < 0 || note > 20)) {
            return false;
        }

        return dao.update(id, note, coefficient);
    }

    public boolean deleteMatiere(int id) {
        if (id <= 0) return false;
        return dao.delete(id);
    }

    public double calculerMoyenne(List<StudentMatiere> matieres) {
        if (matieres == null || matieres.isEmpty()) return 0;

        double total = 0;
        double totalCoefficients = 0;

        for (StudentMatiere sm : matieres) {
            if (sm.getNote() != null && sm.getCoefficient() > 0) {
                total += sm.getNote() * sm.getCoefficient();
                totalCoefficients += sm.getCoefficient();
            }
        }

        if (totalCoefficients == 0) return 0;

        return total / totalCoefficients;
    }
}