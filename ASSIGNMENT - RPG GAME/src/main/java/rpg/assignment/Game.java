package rpg.assignment;

import model.*;


// console main entry

public class Game {
    public static void main(String[] args) {
        // character created
        GameCharacter warrior = new Warrior("Willow Silvertree");
        GameCharacter rogue = new Rogue("Rhea Sunspear");
        GameCharacter enemy = new Monster("Goblin", 65, 45, 15);
        Mage mage = new Mage("Lucian Herondale");
        BattleLog log = new BattleLog();


        // battle loop
        while (mage.isAlive() && enemy.isAlive()) {
            mage.attack(enemy);
            if (enemy.isAlive()) {
                enemy.attack(mage);
            }
            System.out.println("Enemy's health: " + enemy.getHealth());
            System.out.println("Hero's health: " + mage.getHealth());
        }
        if (!enemy.isAlive()) {
            System.out.println( enemy.getName()+ " has died. " + mage.getName() + " won!");
            log.saveResult(mage.getName(), enemy.getName());
        }
        else {
            System.out.println( mage.getName()+ " has died. " + enemy.getName() + " won!");
            log.saveResult(enemy.getName(), mage.getName());
         }

        // healing
            try {
               mage.heal(20, rogue);
          }  catch (DeadCharacterException e) {
              System.out.println(e.getMessage());
         }

     }
}
