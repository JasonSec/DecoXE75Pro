package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.q;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.xmlpull.v1.XmlPullParser;

public class Slide extends Visibility {
    private static final g E3 = new c();
    private static final g E4 = new e();
    private static final g M3 = new d();
    private static final g M4 = new f();
    private static final String O2 = "android:slide:screenPosition";
    private static final g V2 = new a();

    /* renamed from: w3  reason: collision with root package name */
    private static final g f14431w3 = new b();

    /* renamed from: x2  reason: collision with root package name */
    private static final TimeInterpolator f14432x2 = new DecelerateInterpolator();

    /* renamed from: y2  reason: collision with root package name */
    private static final TimeInterpolator f14433y2 = new AccelerateInterpolator();

    /* renamed from: v2  reason: collision with root package name */
    private g f14434v2 = M4;

    /* renamed from: w2  reason: collision with root package name */
    private int f14435w2 = 80;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface GravityFlag {
    }

    class a extends h {
        a() {
            super((a) null);
        }

        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - ((float) viewGroup.getWidth());
        }
    }

    class b extends h {
        b() {
            super((a) null);
        }

        public float b(ViewGroup viewGroup, View view) {
            boolean z10 = true;
            if (ViewCompat.Z(viewGroup) != 1) {
                z10 = false;
            }
            float translationX = view.getTranslationX();
            float width = (float) viewGroup.getWidth();
            return z10 ? translationX + width : translationX - width;
        }
    }

    class c extends i {
        c() {
            super((a) null);
        }

        public float a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - ((float) viewGroup.getHeight());
        }
    }

    class d extends h {
        d() {
            super((a) null);
        }

        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + ((float) viewGroup.getWidth());
        }
    }

    class e extends h {
        e() {
            super((a) null);
        }

        public float b(ViewGroup viewGroup, View view) {
            boolean z10 = true;
            if (ViewCompat.Z(viewGroup) != 1) {
                z10 = false;
            }
            float translationX = view.getTranslationX();
            float width = (float) viewGroup.getWidth();
            return z10 ? translationX - width : translationX + width;
        }
    }

    class f extends i {
        f() {
            super((a) null);
        }

        public float a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + ((float) viewGroup.getHeight());
        }
    }

    private interface g {
        float a(ViewGroup viewGroup, View view);

        float b(ViewGroup viewGroup, View view);
    }

    private static abstract class h implements g {
        private h() {
        }

        /* synthetic */ h(a aVar) {
            this();
        }

        public float a(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }
    }

    private static abstract class i implements g {
        private i() {
        }

        /* synthetic */ i(a aVar) {
            this();
        }

        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }
    }

    public Slide() {
        O0(80);
    }

    public Slide(int i10) {
        O0(i10);
    }

    @SuppressLint({"RestrictedApi"})
    public Slide(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h0.f14579h);
        int k10 = q.k(obtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        obtainStyledAttributes.recycle();
        O0(k10);
    }

    private void E0(p0 p0Var) {
        int[] iArr = new int[2];
        p0Var.f14719b.getLocationOnScreen(iArr);
        p0Var.f14718a.put(O2, iArr);
    }

    @Nullable
    public Animator I0(ViewGroup viewGroup, View view, p0 p0Var, p0 p0Var2) {
        if (p0Var2 == null) {
            return null;
        }
        int[] iArr = (int[]) p0Var2.f14718a.get(O2);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return r0.a(view, p0Var2, iArr[0], iArr[1], this.f14434v2.b(viewGroup, view), this.f14434v2.a(viewGroup, view), translationX, translationY, f14432x2, this);
    }

    @Nullable
    public Animator K0(ViewGroup viewGroup, View view, p0 p0Var, p0 p0Var2) {
        if (p0Var == null) {
            return null;
        }
        int[] iArr = (int[]) p0Var.f14718a.get(O2);
        return r0.a(view, p0Var, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f14434v2.b(viewGroup, view), this.f14434v2.a(viewGroup, view), f14433y2, this);
    }

    public int N0() {
        return this.f14435w2;
    }

    public void O0(int i10) {
        g gVar;
        if (i10 == 3) {
            gVar = V2;
        } else if (i10 == 5) {
            gVar = M3;
        } else if (i10 == 48) {
            gVar = E3;
        } else if (i10 == 80) {
            gVar = M4;
        } else if (i10 == 8388611) {
            gVar = f14431w3;
        } else if (i10 == 8388613) {
            gVar = E4;
        } else {
            throw new IllegalArgumentException("Invalid slide direction");
        }
        this.f14434v2 = gVar;
        this.f14435w2 = i10;
        g0 g0Var = new g0();
        g0Var.k(i10);
        A0(g0Var);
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
