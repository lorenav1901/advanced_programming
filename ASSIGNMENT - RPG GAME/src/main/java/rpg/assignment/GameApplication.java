package rpg.assignment;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.*;
import javafx.scene.control.Label;
import javafx.application.Platform;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutionException;


public class GameApplication extends Application {


// label, button and character creation
    @Override
    public void start(Stage stage) {
        GameCharacter warrior =  new Warrior("Willow Silvertree");
        GameCharacter hero = new Rogue("Rhea Sunspear");
        Mage mage = new Mage("Lucian Herondale");
        Label heroInfo = new Label("Hero: " + hero.getName() + " - Health: " + hero.getHealth());
        GameCharacter enemy = new Monster("Goblin", 65,45, 5);
        Label enemyInfo= new Label("Enemy: " + enemy.getName() + " - Health: " + enemy.getHealth());
        Label result = new Label("");

        Button simulateButton = new Button("Simulate 10 battles");
        Label simulationResult = new Label("");
        BattleLog log = new BattleLog();

        // heal button function
        Button healButton = new Button("Heal");
        healButton.setOnAction(event -> {
            try {
                mage.heal(20, hero);
                result.setText("Hero has been healed");
                heroInfo.setText("Hero: " + hero.getName() + " - Health: " + hero.getHealth());
            } catch (DeadCharacterException e) {
                result.setText(e.getMessage());
            }

        });

// attack button function
        Button attackButton = new Button("Attack");
        attackButton.setOnAction(event -> {
            hero.attack(enemy);
            enemyInfo.setText("Enemy: " + enemy.getName() + " - Health: " + enemy.getHealth());

            if (!enemy.isAlive()) {
                result.setText("Hero has won!");
                attackButton.setDisable(true);
                log.saveResult(hero.getName(), enemy.getName());
            } else {
                attackButton.setDisable(true);
                healButton.setDisable(true);
                result.setText(enemy.getName() + " is thinking...");

                // enemy turn with runnable
                new Thread(new EnemyTurn(enemy,hero,heroInfo, result, attackButton, healButton)).start();
            }
        });


        // simulation button (10 simulations not to many)
        simulateButton.setOnAction(event -> {
            simulateButton.setDisable(true);
            simulationResult.setText("Running simulations...");


            // thread made with lambda
        new Thread(() -> {
            ExecutorService executor = Executors.newFixedThreadPool(4);
            List<BattleSimulation> sims = new ArrayList<>();
            List<Future<?>> futures = new ArrayList<>();

            for (int i = 0; i < 10; i++){
                BattleSimulation sim = new BattleSimulation();
                sims.add(sim);
                futures.add(executor.submit(sim));
            }

                for (Future<?> f : futures) {
                    try {
                        f.get();
                    } catch (InterruptedException | ExecutionException e) {
                    }
                }
                executor.shutdown();

                int wins = 0;
                for (BattleSimulation s : sims) {

                    if (s.isHeroWon()) {
                        wins++;
                }
                }
                int total = wins;

                Platform.runLater(() -> {
                    simulationResult.setText("Hero has won " + total + " times" );
                    simulateButton.setDisable(false);
                });
        }).start();
        });


        // see battle history
        TextArea historyArea = new TextArea();
        historyArea.setEditable(false);
        historyArea.setPrefRowCount(5);

        Button historyButton = new Button("History");
        historyButton.setOnAction(event -> {
            historyArea.setText(log.getHistory());
        });


        VBox root = new VBox(heroInfo, enemyInfo, attackButton, healButton, result, simulateButton, simulationResult, historyArea, historyButton);
        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("RPG GAME");
        stage.setScene(scene);
        stage.show();
    }
}