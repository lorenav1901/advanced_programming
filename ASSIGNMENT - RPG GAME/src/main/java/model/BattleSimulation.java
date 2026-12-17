package model;

public class BattleSimulation implements Runnable {
    // the boolean of the simulation, this method only tells how many times the hero won
    private boolean heroWon = false;
    public boolean isHeroWon() {
        return heroWon;
    }

    @Override
    public void run() {
        Mage mage = new Mage("Dumbledore");
        GameCharacter enemy = new Monster("Goblin",70,50,10);

        while (mage.isAlive() && enemy.isAlive()) {
            mage.attack(enemy);
            if (enemy.isAlive()) {
                enemy.attack(mage);
            }
        }
        heroWon = (!enemy.isAlive());

    }

}


