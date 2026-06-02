package patterns.iterator;

import model.Student;

public interface StudentIterator {
    boolean hasNext();
    Student next();
}
