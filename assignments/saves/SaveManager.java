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

    public static void save(Character c, String path) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            bw.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
        }
    }

    public static Character load(String path) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line = br.readLine();
            String[] parts = line.split(",");
            int hp = Integer.parseInt(parts[1]);
            int mp = Integer.parseInt(parts[2]);
            int gold = Integer.parseInt(parts[3]);
            return new Character(parts[0], hp, mp, gold);
        }
    }

    public static void saveParty(List<Character> party, String path) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (Character c : party) {
                bw.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
                bw.newLine();
            }
        }
    }

    public static List<Character> loadParty(String path) throws IOException {
        List<Character> party = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int hp = Integer.parseInt(parts[1]);
                int mp = Integer.parseInt(parts[2]);
                int gold = Integer.parseInt(parts[3]);
                party.add(new Character(parts[0], hp, mp, gold));
            }
        }
        return party;
    }

    public static void saveInventory(Map<String, Integer> inv, String path) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (Map.Entry<String, Integer> entry : inv.entrySet()) {
                bw.write(entry.getKey() + "," + entry.getValue());
                bw.newLine();
            }
        }
    }

    public static Map<String, Integer> loadInventory(String path) throws IOException {
        Map<String, Integer> inv = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                inv.put(parts[0], Integer.parseInt(parts[1]));
            }
        }
        return inv;
    }

    public static void saveJson(Character c, String path) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            bw.write("{\"name\":\"" + c.getName() + "\",\"hp\":" + c.getHp() + ",\"mp\":" + c.getMp() + ",\"gold\":" + c.getGold() + "}");
        }
    }
}