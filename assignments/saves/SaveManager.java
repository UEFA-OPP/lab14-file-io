import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SaveManager {

    // ─────── 🟢 Core (60 оноо) ───────

    // static нэмсэн
    public static void save(Character c, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            String data = String.format("%s,%d,%d,%d",
                    c.getName(), c.getHp(), c.getMp(), c.getGold());
            writer.write(data);
            writer.newLine();
        }
    }

    // static нэмсэн
    public static Character load(String path) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line = reader.readLine();
            if (line != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    return new Character(
                            parts[0],
                            Integer.parseInt(parts[1]),
                            Integer.parseInt(parts[2]),
                            Integer.parseInt(parts[3])
                    );
                }
            }
        }
        return null;
    }

    // ─────── 🟡 Stretch (30 оноо) ───────

    // static нэмсэн
    public static void saveParty(List<Character> party, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (Character c : party) {
                writer.write(String.format("%s,%d,%d,%d",
                        c.getName(), c.getHp(), c.getMp(), c.getGold()));
                writer.newLine();
            }
        }
    }

    // static нэмсэн
    public static List<Character> loadParty(String path) throws IOException {
        List<Character> party = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    party.add(new Character(
                            parts[0],
                            Integer.parseInt(parts[1]),
                            Integer.parseInt(parts[2]),
                            Integer.parseInt(parts[3])
                    ));
                }
            }
        }
        return party;
    }

    // static нэмсэн
    public static void saveInventory(Map<String, Integer> inv, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (Map.Entry<String, Integer> entry : inv.entrySet()) {
                writer.write(entry.getKey() + "," + entry.getValue());
                writer.newLine();
            }
        }
    }

    // static нэмсэн
    public static Map<String, Integer> loadInventory(String path) throws IOException {
        Map<String, Integer> inv = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    inv.put(parts[0], Integer.parseInt(parts[1]));
                }
            }
        }
        return inv;
    }

    // ─────── 🔴 Bonus (10 оноо) ───────

    // static нэмсэн
    public static void saveJson(Character c, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            String json = "{\"name\":\"" + c.getName() + "\"," +
                    "\"hp\":" + c.getHp() + "," +
                    "\"mp\":" + c.getMp() + "," +
                    "\"gold\":" + c.getGold() + "}";
            writer.write(json);
        }
    }
}