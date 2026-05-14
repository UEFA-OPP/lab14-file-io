import java.io.*;
import java.util.*;

public class SaveManager {

    // Core: save single character
    public static void save(Character c, String path) throws IOException {
         try (BufferedWriter w = new   BufferedWriter(new FileWriter(path)))   {
            w.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
            w.newLine();
        }
    }

    // Core: load single character
    public static Character load(String path) throws IOException {
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line = r.readLine();
            String[] parts = line.split(",");
            return new Character(
                    parts[0],
                    Integer.parseInt(parts[1]),
                    Integer.parseInt(parts[2]),
                    Integer.parseInt(parts[3])
            );
        }
    }

    // Stretch: save party
    public static void saveParty(List<Character> party, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            for (Character c : party) {
                w.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
                w.newLine();
            }
        }
    }

    // Stretch: load party
    public static List<Character> loadParty(String path) throws IOException {
        List<Character> party = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.isEmpty()) continue;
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

    // Stretch: save inventory
    public static void saveInventory(Map<String, Integer> inv, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            for (Map.Entry<String, Integer> e : inv.entrySet()) {
                w.write(e.getKey() + "," + e.getValue());
                w.newLine();
            }
        }
    }

    // Stretch: load inventory
    public static Map<String, Integer> loadInventory(String path) throws IOException {
        Map<String, Integer> inv = new HashMap<>();
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                inv.put(parts[0], Integer.parseInt(parts[1]));
            }
        }
        return inv;
    }

    // Bonus: save as JSON
    public static void saveJson(Character c, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            w.write("{\"name\":\"" + c.getName() + "\",\"hp\":" + c.getHp()
                    + ",\"mp\":" + c.getMp() + ",\"gold\":" + c.getGold() + "}");
            w.newLine();
        }
    }
}
