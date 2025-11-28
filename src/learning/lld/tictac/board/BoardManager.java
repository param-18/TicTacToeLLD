package learning.lld.tictac.board;

import learning.lld.tictac.cell.Cell;
import learning.lld.tictac.cell.CellType;
import learning.lld.tictac.player.Player;

public class BoardManager {

    private Board board;

    public void initializeBoard(int size){
        board = new Board(size);
    }

    public void playNextTurn(Player player ,  int r , int c){
        System.out.println("Player "+player.getName() + " playing the next move ("+ r + " , " + c + ").");
        if(!isValidMove(r,c)){
            System.out.println("Invalid Move of Player " + player);
            return;
        }
        board.getCells()[r][c] = new Cell(player.getCellType());
    }

    public boolean isWin(Player player){
        if(checkLTDiag(player.getCellType())){
            return true;
        } else if (checkRTDiag(player.getCellType())) {
            return true;
        } else if (checkRow(player.getCellType())) {
            return true;
        } else if (checkCol(player.getCellType())) {
            return true;
        }
        return false;
    }

    private boolean checkCol(CellType cellType) {
        for(int i = 0; i < board.getCells().length; i++){
            boolean flag = true;
            for(int j = 0; j < board.getCells().length; j++) {
                if (board.getCells()[j][i] == null || board.getCells()[j][i].getCellType() != cellType){
                    flag = false;
                    break;
                }
            }
            if(flag){
                return true;
            }
        }
        return false;
    }

    private boolean checkRow(CellType cellType) {
        for(int i = 0; i < board.getCells().length; i++){
            boolean flag = true;
            for(int j = 0; j < board.getCells().length; j++) {
                if (board.getCells()[i][j] == null || board.getCells()[i][j].getCellType() != cellType){
                    flag = false;
                    break;
                }
            }
            if(flag){
                return true;
            }
        }
        return false;
    }

    private boolean checkLTDiag(CellType cellType) {
        for(int i = 0; i < board.getCells().length; i++){
            if(board.getCells()[i][i] == null || board.getCells()[i][i].getCellType() != cellType) return false;
        }
        return true;
    }

    private boolean checkRTDiag(CellType cellType) {
        int len = board.getCells().length;
        for(int i = len - 1; i >= 0; i--){
            if(board.getCells()[len - i - 1][i] == null || board.getCells()[len - i - 1][i].getCellType() != cellType) return false;
        }
        return true;
    }


    private boolean isValidMove(int r, int c) {
        try {
            return board.getCells()[r][c] == null;
        }catch (Exception e){
            return false;
        }
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }
}
