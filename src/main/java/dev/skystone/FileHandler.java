/*
* File: FileHandler.java
* Author: Szabó József
* Copyright: 2026, Szabó József
* Group: Szoft-I/N
* Date: 2026-05-25
* Github: https://github.com/CWGSkyStone/
* Licenc: MIT
*/

package dev.skystone;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileHandler {
    public static List<Crop> readContent() {
        try {
            return tryReadContent();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static List<Crop> tryReadContent() throws FileNotFoundException {
        List<Crop> CropList = new ArrayList<>();
        File file = new File("termes.txt");
        try (Scanner sc = new Scanner(file, "utf8")) {
            if (sc.hasNextLine()) {
                sc.nextLine();
            }
            while (sc.hasNext()) {
                String line = sc.nextLine();
                String[] parts = line.split(":");
                Crop Crop = new Crop();
                Crop.setId(Integer.parseInt(parts[0]));
                Crop.setName(parts[1]);
                Crop.setVineyard(parts[2]);
                Crop.setQuantity(Integer.parseInt(parts[3]));
                Crop.setYear(LocalDate.parse(parts[4]));
                CropList.add(Crop);
            }
        }
        return CropList;
    }
}