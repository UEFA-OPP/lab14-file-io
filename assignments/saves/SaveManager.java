

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SaveManager {

    // 🟢 Core: Баатрын мэдээллийг CSV форматаар хадгалах
    public static void save(Character c, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
            writer.newLine();
        }
    }

    // 🟢 Core: CSV файлаас баатрын мэдээллийг унших
    public static Character load(String path) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line = reader.readLine();
            if (line == null) throw new IOException("File is empty");

            String[] parts = line.split(",");
            return new Character(
                    parts[0],
                    Integer.parseInt(parts[1]),
                    Integer.parseInt(parts[2]),
                    Integer.parseInt(parts[3])
            );
        }
    }

    // 🟡 Stretch: Party-г (олон баатар) хадгалах
    public static void saveParty(List<Character> party, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (Character c : party) {
                writer.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
                writer.newLine();
            }
        }
    }

    // 🟡 Stretch: Файлаас Party-г унших
    public static List<Character> loadParty(String path) throws IOException {
        List<Character> party = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                party.add(new Character(
                        parts[0],
                        Integer.parseInt(parts[1]),
                        Integer.parseInt(parts[2]),
                        Integer.parseInt(parts[3])
                ));
            }
        }
        return party;
    }

    // 🟡 Stretch: Inventory-г (Map) хадгалах
    public static void saveInventory(Map<String, Integer> inv, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (Map.Entry<String, Integer> entry : inv.entrySet()) {
                writer.write(entry.getKey() + "," + entry.getValue());
                writer.newLine();
            }
        }
    }

    // 🟡 Stretch: Файлаас Inventory-г унших
    public static Map<String, Integer> loadInventory(String path) throws IOException {
        Map<String, Integer> inv = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                inv.put(parts[0], Integer.parseInt(parts[1]));
            }
        }
        return inv;
    }

    // 🔴 Bonus: Энгийн JSON форматаар хадгалах
    public static void saveJson(Character c, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            String json = String.format(
                    "{\"name\":\"%s\",\"hp\":%d,\"mp\":%d,\"gold\":%d}",
                    c.getName(), c.getHp(), c.getMp(), c.getGold()
            );
            writer.write(json);
        }
    }
}