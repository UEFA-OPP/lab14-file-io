import java.io.*;
import java.util.*;

public class SaveManager {

    // 🟢 CORE (60 оноо)
    // Character объектыг CSV форматаар хадгалах
    public static void save(Character c, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            w.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
            w.newLine();
        }
    }

    // CSV файлаас Character объектыг уншиж сэргээх
    public static Character load(String path) throws IOException {
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line = r.readLine();
            if (line == null) return null;

            String[] parts = line.split(",");
            return new Character(
                    parts[0],
                    Integer.parseInt(parts[1]),
                    Integer.parseInt(parts[2]),
                    Integer.parseInt(parts[3])
            );
        }
    }

    // 🟡 STRETCH (30 оноо)
    // Олон баатрын жагсаалтыг (Party) мөр мөрөөр хадгалах
    public static void saveParty(List<Character> party, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            for (Character c : party) {
                w.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
                w.newLine();
            }
        }
    }

    // Файлаас баатруудын жагсаалтыг унших
    public static List<Character> loadParty(String path) throws IOException {
        List<Character> party = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",");
                party.add(new Character(p[0], Integer.parseInt(p[1]),
                        Integer.parseInt(p[2]), Integer.parseInt(p[3])));
            }
        }
        return party;
    }

    // Inventory-г item,count форматаар хадгалах
    public static void saveInventory(Map<String, Integer> inv, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            for (Map.Entry<String, Integer> entry : inv.entrySet()) {
                w.write(entry.getKey() + "," + entry.getValue());
                w.newLine();
            }
        }
    }

    // Inventory-г файлаас уншиж Map-д хадгалах
    public static Map<String, Integer> loadInventory(String path) throws IOException {
        Map<String, Integer> inv = new HashMap<>();
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                inv.put(parts[0], Integer.parseInt(parts[1]));
            }
        }
        return inv;
    }

    // 🔴 BONUS (10 оноо)
    // Энгийн JSON форматаар хадгалах
    public static void saveJson(Character c, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            String json = String.format(
                    "{\"name\":\"%s\",\"hp\":%d,\"mp\":%d,\"gold\":%d}",
                    c.getName(), c.getHp(), c.getMp(), c.getGold()
            );
            w.write(json);
        }
    }
}