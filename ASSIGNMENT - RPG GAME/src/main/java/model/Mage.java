package model;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Mage extends GameCharacter implements Healable {
    // list where the elements will be stored
    private List<String> elements = new ArrayList<>();

    // elements
    public Mage(String name) {
        super(name, 100, 30, 10);
        elements.add("water");
        elements.add("fire");
        elements.add("earth");
        elements.add("wind");

    }

    @Override
    public void attack(GameCharacter target) {
        int damage = getBaseAttack();
        int index = new Random().nextInt(elements.size());

        // randomizing elements and the wanted output
        if (index == 0) {
            damage = damage + 2;
            System.out.println(getName() + " used a water attack on " + target.getName());
        }
        else if (index == 1) {
            damage = damage + 4;
            System.out.println(getName() + " used a fire attack on " + target.getName());
        }
        else if (index == 2) {
            damage = damage + 3;
            System.out.println(getName() + " used an earth attack on " + target.getName());
        }
        else {
            damage = damage + 2;
            System.out.println(getName() + " used a wind attack on " + target.getName());
        }
        target.takeDamage(damage);
    }

// healing method (only for mages) player chooses the amount
    @Override
    public void heal(int amount, GameCharacter target) throws DeadCharacterException {
        target.restoreHealth(amount);
        System.out.println(getName() + " heals " + target.getName());
    }

}
