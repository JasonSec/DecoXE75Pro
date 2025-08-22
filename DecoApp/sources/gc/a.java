package gc;

import android.view.animation.Interpolator;

public class a implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    private final float f66148a;

    public a() {
        this.f66148a = 0.4f;
    }

    public a(float f10) {
        this.f66148a = f10;
    }

    public float getInterpolation(float f10) {
        double pow = Math.pow(2.0d, (double) (-10.0f * f10));
        float f11 = this.f66148a;
        return (float) ((pow * Math.sin((((double) (f10 - (f11 / 4.0f))) * 6.283185307179586d) / ((double) f11))) + 1.0d);
    }
}
