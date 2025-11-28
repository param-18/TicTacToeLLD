package learning.lld.tictac.player;

import learning.lld.tictac.cell.CellType;

import java.util.Objects;

public class Player {
    private final String name;
    private final CellType cellType;

    public Player(String name, CellType cellType) {
        this.name = name;
        this.cellType = cellType;
    }

    public String getName() {
        return name;
    }

    public CellType getCellType() {
        return cellType;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return Objects.equals(name, player.name) && cellType == player.cellType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, cellType);
    }

    @Override
    public String toString() {
        return "Player{" +
                "name='" + name + '\'' +
                ", cellType=" + cellType +
                '}';
    }
}
