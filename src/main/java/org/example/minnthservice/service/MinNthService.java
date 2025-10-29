package org.example.minnthservice.service;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class MinNthService {

    public int findNthMin(String filePath, int n) throws Exception {
        List<Integer> numbers = readNumbers(filePath);

        if (numbers.isEmpty()) {
            throw new IllegalArgumentException("Файл пустой или не содержит чисел");
        }

        if (n < 1 || n > numbers.size()) {
            throw new IllegalArgumentException("N должно быть в диапазоне от 1 до " + numbers.size());
        }

        // Используем QuickSelect — эффективный алгоритм поиска N-го минимального
        return QuickSelect.select(numbers, n - 1);
    }

    private List<Integer> readNumbers(String filePath) throws Exception {
        List<Integer> list = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            for (Row row : sheet) {
                Cell cell = row.getCell(0);
                if (cell != null && cell.getCellType() == CellType.NUMERIC) {
                    list.add((int) cell.getNumericCellValue());
                }
            }
        }
        return list;
    }

}
