package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.d0;

public class m extends Visibility {

    /* renamed from: w2  reason: collision with root package name */
    private static final TimeInterpolator f14666w2 = new DecelerateInterpolator();

    /* renamed from: x2  reason: collision with root package name */
    private static final TimeInterpolator f14667x2 = new AccelerateInterpolator();

    /* renamed from: y2  reason: collision with root package name */
    private static final String f14668y2 = "android:explode:screenBounds";

    /* renamed from: v2  reason: collision with root package name */
    private int[] f14669v2 = new int[2];

    public m() {
        A0(new l());
    }

    public m(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        A0(new l());
    }

    private void E0(p0 p0Var) {
        View view = p0Var.f14719b;
        view.getLocationOnScreen(this.f14669v2);
        int[] iArr = this.f14669v2;
        int i10 = iArr[0];
        int i11 = iArr[1];
        p0Var.f14718a.put(f14668y2, new Rect(i10, i11, view.getWidth() + i10, view.getHeight() + i11));
    }

    private static float N0(float f10, float f11) {
        return (float) Math.sqrt((double) ((f10 * f10) + (f11 * f11)));
    }

    private static float O0(View view, int i10, int i11) {
        return N0((float) Math.max(i10, view.getWidth() - i10), (float) Math.max(i11, view.getHeight() - i11));
    }

    private void P0(View view, Rect rect, int[] iArr) {
        int i10;
        int i11;
        View view2 = view;
        view2.getLocationOnScreen(this.f14669v2);
        int[] iArr2 = this.f14669v2;
        int i12 = iArr2[0];
        int i13 = iArr2[1];
        Rect I = I();
        if (I == null) {
            i11 = (view.getWidth() / 2) + i12 + Math.round(view.getTranslationX());
            i10 = (view.getHeight() / 2) + i13 + Math.round(view.getTranslationY());
        } else {
            int centerX = I.centerX();
            i10 = I.centerY();
            i11 = centerX;
        }
        float centerX2 = (float) (rect.centerX() - i11);
        float centerY = (float) (rect.centerY() - i10);
        if (centerX2 == 0.0f && centerY == 0.0f) {
            centerX2 = ((float) (Math.random() * 2.0d)) - 1.0f;
            centerY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float N0 = N0(centerX2, centerY);
        float O0 = O0(view2, i11 - i12, i10 - i13);
        iArr[0] = Math.round((centerX2 / N0) * O0);
        iArr[1] = Math.round(O0 * (centerY / N0));
    }

    @Nullable
    public Animator I0(ViewGroup viewGroup, View view, p0 p0Var, p0 p0Var2) {
        if (p0Var2 == null) {
            return null;
        }
        Rect rect = (Rect) p0Var2.f14718a.get(f14668y2);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        P0(viewGroup, rect, this.f14669v2);
        int[] iArr = this.f14669v2;
        return r0.a(view, p0Var2, rect.left, rect.top, translationX + ((float) iArr[0]), translationY + ((float) iArr[1]), translationX, translationY, f14666w2, this);
    }

    @Nullable
    public Animator K0(ViewGroup viewGroup, View view, p0 p0Var, p0 p0Var2) {
        float f10;
        float f11;
        if (p0Var == null) {
            return null;
        }
        Rect rect = (Rect) p0Var.f14718a.get(f14668y2);
        int i10 = rect.left;
        int i11 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) p0Var.f14719b.getTag(d0.g.transition_position);
        if (iArr != null) {
            int i12 = iArr[0];
            f11 = ((float) (i12 - rect.left)) + translationX;
            int i13 = iArr[1];
            f10 = ((float) (i13 - rect.top)) + translationY;
            rect.offsetTo(i12, i13);
        } else {
            f11 = translationX;
            f10 = translationY;
        }
        P0(viewGroup, rect, this.f14669v2);
        int[] iArr2 = this.f14669v2;
        return r0.a(view, p0Var, i10, i11, translationX, translationY, f11 + ((float) iArr2[0]), f10 + ((float) iArr2[1]), f14667x2, this);
    }

    public void k(@NonNull p0 p0Var) {
        super.k(p0Var);
        E0(p0Var);
    }

    public void o(@NonNull p0 p0Var) {
        super.o(p0Var);
        E0(p0Var);
    }
}
