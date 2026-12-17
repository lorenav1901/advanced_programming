package model;

public class Warrior extends GameCharacter {
    public Warrior(String name) {
        super(name, 200, 25, 15);

    }
    // basic attack for warrior only attacks enemy
    @Override
    public void attack(GameCharacter target) {
        int result = getBaseAttack();
        target.takeDamage(result);

        System.out.println(getName() + " attacks " + target.getName());
    }


}



