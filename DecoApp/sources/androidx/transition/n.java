package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.q;
import androidx.core.view.ViewCompat;

public class n extends Visibility {

    /* renamed from: v2  reason: collision with root package name */
    private static final String f14683v2 = "android:fade:transitionAlpha";

    /* renamed from: w2  reason: collision with root package name */
    private static final String f14684w2 = "Fade";

    /* renamed from: x2  reason: collision with root package name */
    public static final int f14685x2 = 1;

    /* renamed from: y2  reason: collision with root package name */
    public static final int f14686y2 = 2;

    class a extends j0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f14687a;

        a(View view) {
            this.f14687a = view;
        }

        public void d(@NonNull Transition transition) {
            c1.h(this.f14687a, 1.0f);
            c1.a(this.f14687a);
            transition.l0(this);
        }
    }

    private static class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final View f14689a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f14690b = false;

        b(View view) {
            this.f14689a = view;
        }

        public void onAnimationEnd(Animator animator) {
            c1.h(this.f14689a, 1.0f);
            if (this.f14690b) {
                this.f14689a.setLayerType(0, (Paint) null);
            }
        }

        public void onAnimationStart(Animator animator) {
            if (ViewCompat.L0(this.f14689a) && this.f14689a.getLayerType() == 0) {
                this.f14690b = true;
                this.f14689a.setLayerType(2, (Paint) null);
            }
        }
    }

    public n() {
    }

    public n(int i10) {
        M0(i10);
    }

    @SuppressLint({"RestrictedApi"})
    public n(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h0.f14577f);
        M0(q.k(obtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, F0()));
        obtainStyledAttributes.recycle();
    }

    private Animator N0(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        c1.h(view, f10);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, c1.f14514c, new float[]{f11});
        ofFloat.addListener(new b(view));
        a(new a(view));
        return ofFloat;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r1 = (java.lang.Float) r1.f14718a.get(f14683v2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static float O0(androidx.transition.p0 r1, float r2) {
        /*
            if (r1 == 0) goto L_0x0012
            java.util.Map<java.lang.String, java.lang.Object> r1 = r1.f14718a
            java.lang.String r0 = "android:fade:transitionAlpha"
            java.lang.Object r1 = r1.get(r0)
            java.lang.Float r1 = (java.lang.Float) r1
            if (r1 == 0) goto L_0x0012
            float r2 = r1.floatValue()
        L_0x0012:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.n.O0(androidx.transition.p0, float):float");
    }

    @Nullable
    public Animator I0(ViewGroup viewGroup, View view, p0 p0Var, p0 p0Var2) {
        float f10 = 0.0f;
        float O0 = O0(p0Var, 0.0f);
        if (O0 != 1.0f) {
            f10 = O0;
        }
        return N0(view, f10, 1.0f);
    }

    @Nullable
    public Animator K0(ViewGroup viewGroup, View view, p0 p0Var, p0 p0Var2) {
        c1.e(view);
        return N0(view, O0(p0Var, 1.0f), 0.0f);
    }

    public void o(@NonNull p0 p0Var) {
        super.o(p0Var);
        p0Var.f14718a.put(f14683v2, Float.valueOf(c1.c(p0Var.f14719b)));
    }
}
