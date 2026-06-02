package com.stis.oop.abs_intface;

import java.util.ArrayList;
import java.util.List;

public class Subject {
    private String name;
    private int theorySks;
    private int practiceSks;

    public Subject(String name, int theorySks, int practiceSks) throws InvalidSksException {
        if (theorySks < 0 || practiceSks < 0) {
            throw new InvalidSksException("SKS cannot be negative");
        }
        this.name = name;
        this.theorySks = theorySks;
        this.practiceSks = practiceSks;
    }

    public String getName() {
        return name;
    }

    public int getTotalSks() {
        return theorySks + practiceSks;
    }

    public int getPracticeSks() {
        return practiceSks;
    }
}
