package Football_Management_system.dao;

import Football_Management_system.model.Player;
import java.io.*;
import java.util.ArrayList;

public class PlayerDAO {
    private static final String FILE_NAME = "players.txt";

    public static void savePlayer(Player player) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(player.getPlayerId() + "," + player.getName() + "," + player.getAge() + "," + player.getPosition() + "," + player.getGoals() + "," + player.getTeamId());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving player data.");
        }
    }

    public static ArrayList<Player> getAllPlayers() {
        ArrayList<Player> players = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Player p = new Player(Integer.parseInt(data[0]), data[1], Integer.parseInt(data[2]), data[3], Integer.parseInt(data[4]), Integer.parseInt(data[5]));
                players.add(p);
            }
        } catch (IOException e) {
            System.out.println("No player data available.");
        }
        return players;
    }
}
