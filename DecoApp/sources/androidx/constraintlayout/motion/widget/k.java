package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

abstract class k extends f {
    protected static final float E = 20.0f;
    int D = f.f7006f;

    k() {
    }

    /* access modifiers changed from: package-private */
    public void d(HashSet<String> hashSet) {
    }

    /* access modifiers changed from: package-private */
    public abstract void o(int i10, int i11, float f10, float f11, float f12, float f13);

    /* access modifiers changed from: package-private */
    public abstract float p();

    /* access modifiers changed from: package-private */
    public abstract float q();

    public abstract boolean r(int i10, int i11, RectF rectF, RectF rectF2, float f10, float f11);

    /* access modifiers changed from: package-private */
    public abstract void s(View view, RectF rectF, RectF rectF2, float f10, float f11, String[] strArr, float[] fArr);
}
