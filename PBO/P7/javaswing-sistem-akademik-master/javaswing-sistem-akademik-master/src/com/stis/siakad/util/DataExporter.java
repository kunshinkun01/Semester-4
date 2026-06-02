package com.stis.siakad.util;

import java.util.List;

public class DataExporter {
    // Generic Method to export any list of data to "PDF" (simulated)
    public static <T> void exportToPDF(List<T> data) {
        System.out.println("[Generic Method] Memulai ekspor data ke PDF...");
        for (T item : data) {
            System.out.println("[PDF] Menambahkan data: " + item.toString());
        }
        System.out.println("[PDF] Berhasil mengekspor " + data.size() + " baris data ke PDF.\n");
    }
}
