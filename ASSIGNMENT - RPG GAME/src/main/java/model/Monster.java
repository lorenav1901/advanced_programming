package model;

public class Monster extends GameCharacter {
    public Monster(String name, int health, int attack, int defense) {
        super(name, health, attack, defense);
    }

    // basic attack for the enemy nothing special for this program
    @Override
    public void attack(GameCharacter target) {
        int result = getBaseAttack();
        target.takeDamage(result);

        System.out.println(getName() + " bites at " + target.getName());
    }
}

