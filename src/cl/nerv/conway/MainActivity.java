package cl.nerv.conway;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import java.util.Random;

/* loaded from: classes.dex */
public final class MainActivity extends Activity {
    private ConwayView conway;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.screenBrightness = WindowManager.LayoutParams.BRIGHTNESS_OVERRIDE_FULL;
        getWindow().setAttributes(attributes);
        hideSystemBars();
        this.conway = new ConwayView(this);
        setContentView(this.conway);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.conway.start();
    }

    @Override // android.app.Activity
    protected void onPause() {
        this.conway.stop();
        super.onPause();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            hideSystemBars();
        }
    }

    private void hideSystemBars() {
        getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    private static final class ConwayView extends View {
        private final Paint alive;
        private ConwayBoard board;
        private final int cellSize;
        private boolean running;
        private final Runnable tick;

        ConwayView(Context context) {
            super(context);
            this.alive = new Paint();
            this.tick = new Runnable() { // from class: cl.nerv.conway.MainActivity.ConwayView.1
                @Override // java.lang.Runnable
                public void run() {
                    if (ConwayView.this.running) {
                        if (ConwayView.this.board != null) {
                            ConwayView.this.board.step();
                        }
                        ConwayView.this.invalidate();
                        ConwayView.this.postDelayed(this, 120L);
                    }
                }
            };
            this.alive.setColor(-26368);
            this.cellSize = Math.max(2, Math.round(getResources().getDisplayMetrics().density * 12.0f));
            setContentDescription("Simulacion del Juego de la Vida de Conway");
        }

        @Override // android.view.View
        protected void onSizeChanged(int i, int i2, int i3, int i4) {
            this.board = new ConwayBoard(Math.max(1, i / this.cellSize), Math.max(1, i2 / this.cellSize));
            this.board.seed(new Random());
            invalidate();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            canvas.drawColor(-16447475);
            if (this.board == null) {
                return;
            }
            for (int i = 0; i < this.board.rows; i++) {
                for (int i2 = 0; i2 < this.board.columns; i2++) {
                    if (this.board.cells[(this.board.columns * i) + i2]) {
                        canvas.drawRect(this.cellSize * i2, this.cellSize * i, ((i2 + 1) * this.cellSize) - 1, ((i + 1) * this.cellSize) - 1, this.alive);
                    }
                }
            }
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            if (event.getActionMasked() == MotionEvent.ACTION_UP && board != null) {
                int column = (int) Math.floor(event.getX() / cellSize);
                int row = (int) Math.floor(event.getY() / cellSize);
                if (column >= 0 && column < board.columns && row >= 0 && row < board.rows) {
                    board.toggle(column, row);
                    invalidate();
                    if (running) start();
                    performClick();
                }
            }
            return true;
        }

        @Override
        public boolean performClick() {
            super.performClick();
            return true;
        }

        void start() {
            this.running = true;
            removeCallbacks(this.tick);
            postDelayed(this.tick, 120L);
        }

        void stop() {
            this.running = false;
            removeCallbacks(this.tick);
        }

        @Override // android.view.View
        protected void onDetachedFromWindow() {
            stop();
            super.onDetachedFromWindow();
        }
    }
}
