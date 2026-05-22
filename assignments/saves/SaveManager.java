import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SaveManager {


    /**
     * Баатрын төлөвийг CSV форматаар нэг мөрөнд хадгална.
     */
    public static void save(Character c, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            w.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
            w.newLine();
        }
    }

    /**
     * CSV файлаас баатрын мэдээллийг уншиж Character объектыг буцаана.
     */
    public static Character load(String path) throws IOException {
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line = r.readLine();
            if (line == null || line.isEmpty()) {
                throw new IOException("Файл хоосон байна эсвэл буруу форматтай байна.");
            }
            String[] parts = line.split(",");
            return new Character(
                    parts[0],
                    Integer.parseInt(parts[1].trim()),
                    Integer.parseInt(parts[2].trim()),
                    Integer.parseInt(parts[3].trim())
            );
        }
    }


    /**
     * Хамтлагийн (Party) баатруудыг мөр тус бүрт хадгална.
     */
    public static void saveParty(List<Character> party, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            for (Character c : party) {
                w.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
                w.newLine();
            }
        }
    }

    /**
     * Файлаас мөр тус бүрийг уншиж хамтлагийн баатруудын жагсаалтыг сэргээнэ.
     */
    public static List<Character> loadParty(String path) throws IOException {
        List<Character> party = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",");
                party.add(new Character(
                        p[0],
                        Integer.parseInt(p[1].trim()),
                        Integer.parseInt(p[2].trim()),
                        Integer.parseInt(p[3].trim())
                ));
            }
        }
        return party;
    }

    /**
     * Инвенторыг (Inventory) itemname,count форматаар хадгална.
     */
    public static void saveInventory(Map<String, Integer> inv, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            for (Map.Entry<String, Integer> entry : inv.entrySet()) {
                w.write(entry.getKey() + "," + entry.getValue());
                w.newLine();
            }
        }
    }

    /**
     * Файлаас инвенторын мэдээллийг уншиж Map болгон буцаана.
     */
    public static Map<String, Integer> loadInventory(String path) throws IOException {
        Map<String, Integer> inv = new HashMap<>();
        try (BufferedReader r = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",");
                inv.put(p[0], Integer.parseInt(p[1].trim()));
            }
        }
        return inv;
    }

    /**
     * Баатрын мэдээллийг энгийн JSON форматаар хадгална.
     */
    public static void saveJson(Character c, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            w.write("{\"name\":\"" + c.getName() + "\",\"hp\":" + c.getHp()
                    + ",\"mp\":" + c.getMp() + ",\"gold\":" + c.getGold() + "}");
            w.newLine();
        }
    }
}