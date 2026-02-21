package prototype;

public class Weapon implements Cloneable {
    int damage;
    public Weapon(int damage) { this.damage = damage; }
    public Weapon clone() { return new Weapon(damage); }
}
