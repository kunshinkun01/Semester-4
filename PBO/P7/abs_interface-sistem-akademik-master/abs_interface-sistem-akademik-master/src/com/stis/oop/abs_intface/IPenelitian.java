package com.stis.oop.abs_intface;

public interface IPenelitian {
    void ajukanDanaPenelitian(String judul, double nominal) throws PenelitianException;
    void ajukanDanaPenelitian(String judul, double nominal, Lecturer pembimbing) throws PenelitianException;
}
