package com.project.profile_system.util;

import com.project.profile_system.dto.UserRequestDTO;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtil {

    public static List<UserRequestDTO> parseExcel(InputStream is) {

        List<UserRequestDTO> list = new ArrayList<>();

        try (Workbook workbook = WorkbookFactory.create(is)) {

            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                UserRequestDTO dto = new UserRequestDTO();
                dto.setName(row.getCell(0).getStringCellValue());
                dto.setEmail(row.getCell(1).getStringCellValue());
                dto.setPhone(row.getCell(2).getStringCellValue());
                dto.setAddress(row.getCell(3).getStringCellValue());

                list.add(dto);
            }

        } catch (Exception e) {
            throw new RuntimeException("Excel read error");
        }

        return list;
    }
}