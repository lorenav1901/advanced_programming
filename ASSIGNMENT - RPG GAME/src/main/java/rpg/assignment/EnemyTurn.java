package rpg.assignment;
import javafx.application.Platform;
import model.BattleLog;
import model.GameCharacter;
import model.Warrior;
import javafx.scene.control.Label;
import javafx.scene.control.Button;

public class EnemyTurn implements Runnable {
    // all the necessary variables to run this
    private GameCharacter hero;
    private GameCharacter enemy;
    private Label heroInfo;
    private Label result;
    private Button attackButton;
    private Button healButton;
    private BattleLog log = new BattleLog();

    public EnemyTurn(GameCharacter enemy, GameCharacter hero, Label heroInfo, Label result, Button attackButton, Button healButton) {
        this.enemy = enemy;
        this.hero = hero;
        this.heroInfo = heroInfo;
        this.result = result;
        this.attackButton = attackButton;
        this.healButton = healButton;
    }

        @Override

        public void run () {
        // pause of the current thread for 1.5 seconds so the enemy can think
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            // updating the interface, disabling and re-enabling buttons
            Platform.runLater(() -> {
                enemy.attack(hero);
                heroInfo.setText("Hero: " + hero.getName() + " - Health: " + hero.getHealth());
                if (!hero.isAlive()) {
                    result.setText("Enemy has won!");
                    attackButton.setDisable(true);
                    healButton.setDisable(false);
                    log.saveResult(enemy.getName(), hero.getName());
                } else {
                    result.setText("");
                    attackButton.setDisable(false);
                    healButton.setDisable(false);
                }
            });
        }
    }
