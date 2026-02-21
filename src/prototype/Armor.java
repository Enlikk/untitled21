package prototype;

public class Armor implements Cloneable {
    int defense;
    public Armor(int defense) { this.defense = defense; }
    public Armor clone() { return new Armor(defense); }
}