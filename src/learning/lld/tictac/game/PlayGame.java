package learning.lld.tictac.game;

import learning.lld.tictac.board.BoardManager;
import learning.lld.tictac.player.Player;
import learning.lld.tictac.player.PlayerManager;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class PlayGame {

    private final BoardManager boardManager;
    private final PlayerManager playerManager;
    private final Deque<Player> players;

    public PlayGame(BoardManager boardManager, PlayerManager playerManager) {
        this.boardManager = boardManager;
        this.playerManager = playerManager;
        players = new LinkedList<>(playerManager.getPlayers());
    }

    public void startGame(){
        Scanner scanner = new Scanner(System.in);
        while(true){
            Player turnPlayer = players.poll();
            players.addLast(turnPlayer);
            System.out.println("Player "+ turnPlayer.getName() + " turn:");
            int r = scanner.nextInt() , c = scanner.nextInt();
            boardManager.playNextTurn(turnPlayer,r,c);
            if(boardManager.isWin(turnPlayer)){
                System.out.println("Player "+turnPlayer.getName()+" win!!!");
                break;
            }
        }
    }
}
