package prototype;

import java.util.ArrayList;
import java.util.List;

public class GameCharacter implements Cloneable {

    public int health;
    public Weapon weapon;
    public Armor armor;
    public List<Skill> skills = new ArrayList<>();

    public GameCharacter clone() {
        GameCharacter copy = new GameCharacter();
        copy.health = health;
        copy.weapon = weapon.clone();
        copy.armor = armor.clone();

        for (Skill s : skills) {
            copy.skills.add(s.clone());
        }
        return copy;
    }
}
