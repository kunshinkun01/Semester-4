package com.stis.siakad.patterns.iterator;

import com.stis.siakad.model.Student;

public interface StudentIterator {
    boolean hasNext();
    Student next();
}
