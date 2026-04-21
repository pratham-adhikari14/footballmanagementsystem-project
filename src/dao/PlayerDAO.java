package dao;

import model.Player;   // ✅ FIXED import
import java.io.*;
import java.util.ArrayList;

public class PlayerDAO {

    private static final String FILE_NAME = "players.txt";

    // ✅ SAVE PLAYER
    public static void savePlayer(Player player) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            bw.write(player.getPlayerId() + "," 
                    + player.getName() + "," 
                    + player.getAge() + "," 
                    + player.getPosition() + "," 
                    + player.getGoals() + "," 
                    + player.getTeamId());

            bw.newLine();

            System.out.println("Player saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving player: " + e.getMessage());
        }
    }

    // ✅ GET ALL PLAYERS
    public static ArrayList<Player> getAllPlayers() {

        ArrayList<Player> players = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                // ✅ Prevent crash
                if (data.length == 6) {
                    Player p = new Player(
                            Integer.parseInt(data[0]),
                            data[1],
                            Integer.parseInt(data[2]),
                            data[3],
                            Integer.parseInt(data[4]),
                            Integer.parseInt(data[5])
                    );

                    players.add(p);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("No player data found.");
        } catch (IOException e) {
            System.out.println("Error reading player data: " + e.getMessage());
        }

        return players;
    }

    // ✅ DELETE PLAYER BY ID
    public static void deletePlayer(int playerId) {

        ArrayList<Player> players = getAllPlayers();
        boolean found = false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Player p : players) {

                if (p.getPlayerId() != playerId) {

                    bw.write(p.getPlayerId() + "," 
                            + p.getName() + "," 
                            + p.getAge() + "," 
                            + p.getPosition() + "," 
                            + p.getGoals() + "," 
                            + p.getTeamId());

                    bw.newLine();
                } else {
                    found = true;
                }
            }

            if (found) {
                System.out.println("Player deleted successfully.");
            } else {
                System.out.println("Player not found.");
            }

        } catch (IOException e) {
            System.out.println("Error deleting player: " + e.getMessage());
        }
    }
}