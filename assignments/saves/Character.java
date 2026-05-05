package saves;

public class Character {
    private String name;
    private int hp, mp, gold;

    public Character(String name, int hp, int mp, int gold) {
        this.name = name; this.hp = hp; this.mp = mp; this.gold = gold;
    }

    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMp() { return mp; }
    public int getGold() { return gold; }
}
