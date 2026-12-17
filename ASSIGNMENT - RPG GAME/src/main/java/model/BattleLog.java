package model;
import java.io.*;

public class BattleLog {
    // saves the result of the fight
    public void saveResult(String winner, String loser) {
        try (BufferedWriter out = new BufferedWriter(new FileWriter("battles.txt", true))) {
            String text = winner + " defeated " + loser;
            out.write(text);
            out.newLine();
        }
        // exception
        catch (IOException e ) {
            System.out.println("Could not write in the file " + e.getMessage());
         }
      }
      // prints the result
      public void showHistory() {
        try (BufferedReader in = new BufferedReader(new FileReader("battles.txt"))) {
            String line;
            while ((line = in.readLine()) != null) {
                System.out.println(line);
            }
        }
        catch (IOException e) {
            System.out.println("Could not read the file " + e.getMessage());
        }
      }

      // method to get the log if theres nothing inside then exception
      public String getHistory() {
        String history = "";
        try (BufferedReader in = new BufferedReader(new FileReader("battles.txt"))) {
            String line;
            while ((line = in.readLine()) != null) {
                history = history + line + "\n";
            }
        } catch (IOException e) {
            history = "No battles saved yet";
        }
        return history;
      }

    }
