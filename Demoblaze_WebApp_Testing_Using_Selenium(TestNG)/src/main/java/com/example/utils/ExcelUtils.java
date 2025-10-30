package com.example.utils;

import com.example.config.Constants;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExcelUtils {
    private ExcelUtils() {}

    // Read CSV file and return list of maps (header -> value)
    public static List<Map<String, String>> readCsv(String path) throws Exception {
        List<Map<String, String>> rows = new ArrayList<>();
        try (Reader in = new InputStreamReader(new FileInputStream(path))) {
            Iterable<CSVRecord> records = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(in);
            for (CSVRecord r : records) {
                Map<String, String> m = new HashMap<>();
                for (String h : r.toMap().keySet()) {
                    m.put(h, r.get(h));
                }
                rows.add(m);
            }
        }
        return rows;
    }

    // Read XLSX (first sheet) into list of maps
    public static List<Map<String, String>> readExcel(String path) throws Exception {
        List<Map<String, String>> rows = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(path); Workbook wb = WorkbookFactory.create(fis)) {
            Sheet s = wb.getSheetAt(0);
            Row header = s.getRow(0);
            int last = s.getLastRowNum();
            for (int i = 1; i <= last; i++) {
                Row r = s.getRow(i);
                if (r == null) continue;
                Map<String, String> map = new HashMap<>();
                for (int c = 0; c < header.getLastCellNum(); c++) {
                    String key = header.getCell(c).getStringCellValue();
                    String val = r.getCell(c) == null ? "" : r.getCell(c).toString();
                    map.put(key, val);
                }
                rows.add(map);
            }
        }
        return rows;
    }

    // Generic loader: if xlsx exists use it, otherwise try csv
    public static List<Map<String, String>> loadData(String path) throws Exception {
        File f = new File(path);
        if (f.exists()) {
            if (path.endsWith(".xlsx") || path.endsWith(".xls")) {
                return readExcel(path);
            }
            if (path.endsWith(".csv")) {
                return readCsv(path);
            }
            // fallback try excel
            try {
                return readExcel(path);
            } catch (Exception e) {
                return readCsv(path);
            }
        } else {
            throw new IllegalArgumentException("Data file not found: " + path);
        }
    }
}
