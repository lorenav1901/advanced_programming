package model;

public interface Healable {
    void heal (int amount, GameCharacter target) throws DeadCharacterException ;
}
