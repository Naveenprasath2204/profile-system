package com.project.profile_system.util;

import com.opencsv.CSVReader;
import com.project.profile_system.dto.UserRequestDTO;

import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CsvUtil {

    public static List<UserRequestDTO> parseCsv(InputStreamReader reader) {

        List<UserRequestDTO> users = new ArrayList<>();

        try (CSVReader csvReader = new CSVReader(reader)) {

            String[] line;

            // Skip header
            csvReader.readNext();

            while ((line = csvReader.readNext()) != null) {

                UserRequestDTO dto = new UserRequestDTO();
                dto.setName(line[0]);
                dto.setEmail(line[1]);
                dto.setPhone(line[2]);
                dto.setAddress(line[3]);

                users.add(dto);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading CSV file");
        }

        return users;
    }
}
