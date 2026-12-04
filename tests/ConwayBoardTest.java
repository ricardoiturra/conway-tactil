package cl.nerv.conway;

import java.util.Arrays;
import java.util.Random;

public final class ConwayBoardTest {
    public static void main(String[] args) {
        ConwayBoard board = new ConwayBoard(20, 16);
        board.seed(new Random(42));
        boolean[] initial = board.cells.clone();
        board.seed(new Random(43));
        if (Arrays.equals(initial, board.cells)) throw new AssertionError("Las semillas coinciden");
        int column = 3;
        int row = 2;
        int index = row * board.columns + column;
        boolean before = board.cells[index];
        board.toggle(column, row);
        if (board.cells[index] == before) throw new AssertionError("El toque debe alternar la celda");
        board.toggle(column, row);
        if (board.cells[index] != before) throw new AssertionError("El segundo toque debe restaurarla");
        System.out.println("Malla aleatoria y alternancia de celdas verificadas");
    }
}
