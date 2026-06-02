package com.stis.oop.abs_intface;

import java.util.List;

public class StaffLecturer extends Staff implements Teaching {

    public StaffLecturer(String id, String nama, String email, String statusAktif, String unitKerja) {
        super(id, nama, email, statusAktif, unitKerja);
    }

    @Override
    public void teach(Subject subject, List<Student> students) {
        System.out.println("student bernama " + students.get(0).getNama() + " mengikuti kelas " + subject.getName() + " yang diajar oleh " + nama);
    }
}
