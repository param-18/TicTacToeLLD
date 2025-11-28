package learning.lld.tictac.cell;

import learning.lld.tictac.player.Player;

import java.util.Objects;

public class Cell {
    private CellType cellType;

    public Cell(CellType cellType) {
        this.cellType = cellType;
    }

    public CellType getCellType() {
        return cellType;
    }

    public void setCellType(CellType cellType) {
        this.cellType = cellType;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cell cell = (Cell) o;
        return cellType == cell.cellType;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cellType);
    }

    @Override
    public String toString() {
        return "Cell{" +
                "cellType=" + cellType +
                '}';
    }
}
