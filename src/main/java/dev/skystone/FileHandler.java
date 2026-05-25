package dev.skystone;

import java.io.File;
import java.io.FileNotFoundException;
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
        File file = new File("jaribt.txt");
        try (Scanner sc = new Scanner(file, "utf8")) {
            while (sc.hasNext()) {
                String line = sc.nextLine();
                String[] parts = line.split(":");
                Crop Crop = new Crop();
                Crop.setId(Integer.parseInt(parts[0]));
                Crop.setName(parts[1]);
                Crop.setVineyard(parts[2]);
                Crop.setQuantity(Integer.parseInt(parts[3]));
                Crop.setYear(Integer.parseInt(parts[4]));
                CropList.add(Crop);
            }
        }
        return CropList;
    }
}