package model;

public abstract class GameCharacter {
    private int health;
    private int maxHealth;
    private String name;
    private int baseAttack;
    private int defense;

    // the game's character constructor
    public GameCharacter(String name, int startingHealth, int baseAttack, int defense) {
        this.name = name;
        this.health = startingHealth;
        this.maxHealth = startingHealth;
        this.baseAttack = baseAttack;
        this.defense = defense;
    }

    // methods of game character
    public void takeDamage(int incomingDamage) {
        int damage = Math.max(0, incomingDamage - defense);
        health = health - damage;

        if (health < 0) {
            health = 0;
        }
    }

    public boolean isAlive() {
        if (health > 0) {
            return true;
        }
        else {
            return false;
        }
    }

    public abstract void attack(GameCharacter target);

    public void restoreHealth(int amount) throws DeadCharacterException {
       if (!isAlive()) {
           throw new DeadCharacterException(getName() + " is dead and can't be healed");
       }

        health = health + amount;
        if ( health > maxHealth) {
            health = maxHealth;
        }
    }

    // getters so getting info for the players to know key info in their game
    public int getHealth() {
        return health;
    }

    public String getName() {
        return name;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getBaseAttack() {
        return baseAttack;
    }

    public int getDefense() {
        return defense;
    }

}











