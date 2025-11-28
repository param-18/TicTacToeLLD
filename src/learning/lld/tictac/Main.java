package learning.lld.tictac;


import learning.lld.tictac.board.Board;
import learning.lld.tictac.board.BoardManager;
import learning.lld.tictac.cell.CellType;
import learning.lld.tictac.game.PlayGame;
import learning.lld.tictac.player.Player;
import learning.lld.tictac.player.PlayerManager;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        BoardManager boardManager = new BoardManager();
        createBoard(boardManager);

        PlayerManager playerManager = new PlayerManager();
        createPlayers(playerManager);

        PlayGame playGame = new PlayGame(boardManager,playerManager);
        playGame.startGame();
    }

    private static void createPlayers(PlayerManager playerManager) {
        playerManager.setPlayers(Arrays.asList(new Player("Player1",CellType.O),new Player("Player2",CellType.X)));
    }

    private static void createBoard(BoardManager boardManager) {
        System.out.println("Enter board size:-");
        int size = new Scanner(System.in).nextInt();
        boardManager.setBoard(new Board(size));
    }
}
