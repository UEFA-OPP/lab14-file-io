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

    // TODO: save(Character c, String path) → void
    // - throws IOException
    // - try-with-resources BufferedWriter + FileWriter ашиглана
    // - бичих формат: "name,hp,mp,gold\n"
    // - жишээ: "Aragorn,100,50,250"
    
    public static void save(Character c, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            w.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
            w.newLine();
        }
    }

    // TODO: load(String path) → Character
    // - throws IOException
    // - try-with-resources BufferedReader + FileReader ашиглана
    // - эхний мөрийг readLine()
    // - таслалаар split → parts[0] (name), parts[1..3] (int parseInt)
    // - new Character(parts[0], hp, mp, gold) буцаана
    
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

    // ─────── 🟡 Stretch (30 оноо) ───────

    // TODO: saveParty(List<Character> party, String path) → void
    // - throws IOException
    // - баатар тус бүрийг нэг мөрөнд бичнэ
    
    public static void saveParty(List<Character> party, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            for (Character c : party) {
                w.write(c.getName() + "," + c.getHp() + "," + c.getMp() + "," + c.getGold());
                w.newLine();
            }
        }
    }

    // TODO: loadParty(String path) → List<Character>
    // - throws IOException
    // - мөр тус бүрийг парс хийж жагсаалтад нэмнэ
    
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

    // TODO: saveInventory(Map<String, Integer> inv, String path) → void
    // - throws IOException
    // - бичих формат: "itemname,count\n"
    
    public static void saveInventory(Map<String, Integer> inv, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            for (Map.Entry<String, Integer> entry : inv.entrySet()) {
                w.write(entry.getKey() + "," + entry.getValue());
                w.newLine();
            }
        }
    }

    // TODO: loadInventory(String path) → Map<String, Integer>
    // - throws IOException
    // - мөр тус бүрийг парс хийж Map-д нэмнэ
    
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

    // ─────── 🔴 Bonus (10 оноо) ───────

    // TODO: saveJson(Character c, String path) → void
    // - throws IOException
    // - бичих формат: {"name":"Aragorn","hp":100,"mp":50,"gold":250}
    // - String concat-оор хангалттай (ямар ч library хэрэггүй)
    
    public static void saveJson(Character c, String path) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            w.write("{\"name\":\"" + c.getName() + "\",\"hp\":" + c.getHp()
                + ",\"mp\":" + c.getMp() + ",\"gold\":" + c.getGold() + "}");
        }
    }

    // TODO: load(String path) нь байхгүй файлд автоматаар IOException шиднэ
    // - FileReader нь байхгүй файлыг нээх үед IOException шидэх тул
    //   нэмэлт код бичих шаардлагагүй. Зүгээр 'throws IOException'
    //   зарлаж үлдээхэд л шаардлагатай bonus-ыг хангах.
}

