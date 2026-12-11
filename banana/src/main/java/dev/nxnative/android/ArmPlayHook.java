package dev.nxnative.android;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/**
 * ArmPlay's touch controls over a Banana Native game (patches/0004-armplay-pad.patch asks for them in GameActivity.onCreate). ArmPlay sets the
 * factory in every process (BananaEngine.install); the game screen then keeps Banana Native's own on-screen controls off and puts ArmPlay's view
 * over the picture. The view reports presses and sticks to a Sink, which hands them to the engine like a connected gamepad's.
 */
public final class ArmPlayHook {
    private ArmPlayHook() {}

    public interface Sink {
        /** A gamepad button (an Android KEYCODE_BUTTON_*). */
        void key(int keyCode, boolean down);
        /** which: 0 the left stick, 1 the right stick, 2 the D-pad; x and y from -1 to 1 (down is positive). */
        void stick(int which, float x, float y);
        /** The in-game menu. */
        void menu();
    }

    public interface Factory {
        View create(Activity activity, Sink sink);
    }

    private static volatile Factory factory;

    public static void set(Factory f) { factory = f; }

    static boolean on() { return factory != null; }

    /** The one controller ArmPlay's touch controls count as: its own device number, like a connected pad's. */
    private static final int DEVICE = 770077;

    static View create(Activity a, Runnable menu) {
        Factory f = factory;
        if (f == null) return null;
        final int[][] axes = {
                {MotionEvent.AXIS_X, MotionEvent.AXIS_Y},
                {MotionEvent.AXIS_Z, MotionEvent.AXIS_RZ},
                {MotionEvent.AXIS_HAT_X, MotionEvent.AXIS_HAT_Y}};
        return f.create(a, new Sink() {
            @Override public void key(int keyCode, boolean down) { Native.key(DEVICE, keyCode, down); }
            @Override public void stick(int which, float x, float y) {
                if (which < 0 || which > 2) return;
                Native.axes(DEVICE, axes[which], new float[] {x, y});
            }
            @Override public void menu() { a.runOnUiThread(menu); }
        });
    }
}
