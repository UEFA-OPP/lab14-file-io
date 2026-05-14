

import java.io.*;
import java.util.*;

public class SaveManager {

    // 1. Core: Ганц баатрыг хадгалах (static байх ёстой)
    public static void save(Character c, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            w.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
            w.newLine();
        }
    }

    // 2. Core: Баатрыг унших (static байх ёстой)
    public static Character load(String path) throws IOException {
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line = r.readLine();
            if (line == null) throw new IOException("File is empty");
            String[] p = line.split(",");
            return new Character(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2]), Integer.parseInt(p[3]));
        }
    }

    // 3. Stretch: Party хадгалах
    public static void saveParty(List<Character> party, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            for (Character c : party) {
                w.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
                w.newLine();
            }
        }
    }

    // 3. Stretch: Party унших
    public static List<Character> loadParty(String path) throws IOException {
        List<Character> party = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",");
                party.add(new Character(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2]), Integer.parseInt(p[3])));
            }
        }
        return party;
    }

    // 4. Stretch: Inventory хадгалах
    public static void saveInventory(Map<String, Integer> inv, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            for (Map.Entry<String, Integer> entry : inv.entrySet()) {
                w.write(entry.getKey() + "," + entry.getValue());
                w.newLine();
            }
        }
    }

    // 4. Stretch: Inventory унших
    public static Map<String, Integer> loadInventory(String path) throws IOException {
        Map<String, Integer> inv = new HashMap<>();
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] p = line.split(",");
                inv.put(p[0], Integer.parseInt(p[1]));
            }
        }
        return inv;
    }

    // 5. Bonus: JSON хадгалах
    public static void saveJson(Character c, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            w.write("{\"name\":\"" + c.getName() + "\",\"hp\":" + c.getHp()
                    + ",\"mp\":" + c.getMp() + ",\"gold\":" + c.getGold() + "}");
        }
    }
}