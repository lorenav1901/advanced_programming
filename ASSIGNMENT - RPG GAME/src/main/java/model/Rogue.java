package model;

public class Rogue extends GameCharacter {
    public Rogue(String name) {
        super(name, 150, 15, 10);

    }
    @Override
    // special attack for rogue critical damage when low in health
    public void attack(GameCharacter target) {
       int damage = getBaseAttack();
       if ( getHealth() < 75) {
           damage = damage * 2;
           System.out.println(getName() + " made a desperate strike on " + target.getName());
       }
       else {
           System.out.println(getName() + " attacks " + target.getName());
       }
       target.takeDamage(damage);
    }
}