package androidx.transition;

import android.graphics.Rect;
import android.view.ViewGroup;

public class l extends q1 {

    /* renamed from: d  reason: collision with root package name */
    private float f14664d = 3.0f;

    private static float h(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        return (float) Math.sqrt((double) ((f14 * f14) + (f15 * f15)));
    }

    public long c(ViewGroup viewGroup, Transition transition, p0 p0Var, p0 p0Var2) {
        int i10;
        int i11;
        int i12;
        if (p0Var == null && p0Var2 == null) {
            return 0;
        }
        if (p0Var2 == null || e(p0Var) == 0) {
            i10 = -1;
        } else {
            p0Var = p0Var2;
            i10 = 1;
        }
        int f10 = f(p0Var);
        int g10 = g(p0Var);
        Rect I = transition.I();
        if (I != null) {
            i12 = I.centerX();
            i11 = I.centerY();
        } else {
            int[] iArr = new int[2];
            viewGroup.getLocationOnScreen(iArr);
            int round = Math.round(((float) (iArr[0] + (viewGroup.getWidth() / 2))) + viewGroup.getTranslationX());
            i11 = Math.round(((float) (iArr[1] + (viewGroup.getHeight() / 2))) + viewGroup.getTranslationY());
            i12 = round;
        }
        float h10 = h((float) f10, (float) g10, (float) i12, (float) i11) / h(0.0f, 0.0f, (float) viewGroup.getWidth(), (float) viewGroup.getHeight());
        long H = transition.H();
        if (H < 0) {
            H = 300;
        }
        return (long) Math.round((((float) (H * ((long) i10))) / this.f14664d) * h10);
    }

    public void i(float f10) {
        if (f10 != 0.0f) {
            this.f14664d = f10;
            return;
        }
        throw new IllegalArgumentException("propagationSpeed may not be 0");
    }
}
