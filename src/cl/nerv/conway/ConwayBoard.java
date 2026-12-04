package cl.nerv.conway;

import java.util.Random;

/* loaded from: classes.dex */
final class ConwayBoard {
    boolean[] cells;
    final int columns;
    private boolean[] next;
    final int rows;

    ConwayBoard(int i, int i2) {
        if (i < 1 || i2 < 1) {
            throw new IllegalArgumentException("Dimensiones invalidas");
        }
        this.columns = i;
        this.rows = i2;
        this.cells = new boolean[i * i2];
        this.next = new boolean[this.cells.length];
    }

    void seed(Random random) {
        for (int i = 0; i < this.cells.length; i++) {
            this.cells[i] = random.nextFloat() < 0.28f;
        }
    }

    void toggle(int column, int row) {
        int index = row * columns + column;
        cells[index] = !cells[index];
    }

    void step() {
        boolean z;
        for (int i = 0; i < this.rows; i++) {
            for (int i2 = 0; i2 < this.columns; i2++) {
                int i3 = 0;
                int i4 = -1;
                while (true) {
                    z = true;
                    if (i4 > 1) {
                        break;
                    }
                    for (int i5 = -1; i5 <= 1; i5++) {
                        if (i5 != 0 || i4 != 0) {
                            if (this.cells[((((i + i4) + this.rows) % this.rows) * this.columns) + (((i2 + i5) + this.columns) % this.columns)]) {
                                i3++;
                            }
                        }
                    }
                    i4++;
                }
                boolean[] zArr = this.next;
                int i6 = (this.columns * i) + i2;
                if (i3 != 3 && (!this.cells[(this.columns * i) + i2] || i3 != 2)) {
                    z = false;
                }
                zArr[i6] = z;
            }
        }
        boolean[] zArr2 = this.cells;
        this.cells = this.next;
        this.next = zArr2;
    }
}
