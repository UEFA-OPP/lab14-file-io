package assignments.saves;

import java.io.*;
import java.util.*;

public class SaveManager {

    // 🟢
    public static void save(Character c, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            String data = String.format("%s,%d,%d,%d",
                    c.getName(), c.getHp(), c.getMp(), c.getGold());
            writer.write(data);
            writer.newLine();
        }
    }

    public static Character load(String path) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line = reader.readLine();
            if (line == null || line.isEmpty()) {
                throw new IOException("File is empty.");
            }
            String[] parts = line.split(",");
            return new Character(
                    parts[0],
                    Integer.parseInt(parts[1]),
                    Integer.parseInt(parts[2]),
                    Integer.parseInt(parts[3])
            );
        }
    }

    // 🟡
    public static void saveParty(List<Character> party, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (Character c : party) {
                writer.write(String.format("%s,%d,%d,%d",
                        c.getName(), c.getHp(), c.getMp(), c.getGold()));
                writer.newLine();
            }
        }
    }

    public static List<Character> loadParty(String path) throws IOException {
        List<Character> party = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",");
                party.add(new Character(p[0], Integer.parseInt(p[1]),
                        Integer.parseInt(p[2]), Integer.parseInt(p[3])));
            }
        }
        return party;
    }

    public static void saveInventory(Map<String, Integer> inv, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (Map.Entry<String, Integer> entry : inv.entrySet()) {
                writer.write(entry.getKey() + "," + entry.getValue());
                writer.newLine();
            }
        }
    }

    public static Map<String, Integer> loadInventory(String path) throws IOException {
        Map<String, Integer> inv = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",");
                inv.put(p[0], Integer.parseInt(p[1]));
            }
        }
        return inv;
    }

    // 🔴
    public static void saveJson(Character c, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            // Санамсаргүй орсон тэмдэгтүүдийг устгаж, зөв ":" хос цэг тавьж засав
            String json = String.format(
                    "{\"name\":\"%s\",\"hp\":%d,\"mp\":%d,\"gold\":%d}",
                    c.getName(), c.getHp(), c.getMp(), c.getGold()
            );
            writer.write(json);
        }
    }
}