package com.stis.siakad.patterns.iterator;

import com.stis.siakad.model.Student;
import java.util.ArrayList;
import java.util.List;

public class DaftarMahasiswa {
    private List<Student> students;

    public DaftarMahasiswa() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public StudentIterator getIterator() {
        return new ConcreteStudentIterator();
    }

    private class ConcreteStudentIterator implements StudentIterator {
        private int index = 0;

        @Override
        public boolean hasNext() {
            return index < students.size();
        }

        @Override
        public Student next() {
            if (this.hasNext()) {
                return students.get(index++);
            }
            return null;
        }
    }
}
