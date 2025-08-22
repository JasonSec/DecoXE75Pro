package androidx.core.view;

import android.view.VelocityTracker;

@Deprecated
public final class w1 {
    private w1() {
    }

    @Deprecated
    public static float a(VelocityTracker velocityTracker, int i10) {
        return velocityTracker.getXVelocity(i10);
    }

    @Deprecated
    public static float b(VelocityTracker velocityTracker, int i10) {
        return velocityTracker.getYVelocity(i10);
    }
}
