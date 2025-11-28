package learning.lld.tictac.board;

import learning.lld.tictac.cell.Cell;

public class Board {

    private final Cell[][] cells;

    public Board(int size) {
        System.out.println("Creating Board");
        this.cells = new Cell[size][size];
    }

    public Cell[][] getCells() {
        return cells;
    }
}
