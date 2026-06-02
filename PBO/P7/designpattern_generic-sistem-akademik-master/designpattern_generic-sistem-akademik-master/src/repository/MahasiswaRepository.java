package repository;

import model.Student;
import patterns.singleton.DatabaseConnection;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaRepository implements IRepository<Student> {
    private DatabaseConnection dbConnection;
    private List<Student> students = new ArrayList<>();

    public MahasiswaRepository() {
        this.dbConnection = DatabaseConnection.getInstance();
    }

    @Override
    public void save(Student student) {
        dbConnection.query("INSERT INTO mahasiswa VALUES ('" + student.getNim() + "', '" + student.getName() + "')");
        students.add(student);
    }

    @Override
    public List<Student> findAll() {
        dbConnection.query("SELECT * FROM mahasiswa");
        return students;
    }
}
