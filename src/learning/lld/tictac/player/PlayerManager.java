package learning.lld.tictac.player;

import java.util.ArrayList;
import java.util.List;

public class PlayerManager {
    private List<Player> players;


    public PlayerManager() {
        players = new ArrayList<>();
    }

    public void addPlayer(Player player){
        System.out.println("Adding player "+ player);
        players.add(player);
    }

    public Player removePlayer(Player player){
        System.out.println("Removing player "+player);
        players.remove(player);
        return player;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }
}
