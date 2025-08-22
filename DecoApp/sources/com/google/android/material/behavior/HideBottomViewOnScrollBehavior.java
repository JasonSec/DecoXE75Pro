package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import v2.a;

public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: o  reason: collision with root package name */
    private static final int f22757o = 225;

    /* renamed from: p  reason: collision with root package name */
    private static final int f22758p = 175;

    /* renamed from: q  reason: collision with root package name */
    private static final int f22759q = a.c.motionDurationLong2;

    /* renamed from: r  reason: collision with root package name */
    private static final int f22760r = a.c.motionDurationMedium4;

    /* renamed from: s  reason: collision with root package name */
    private static final int f22761s = a.c.motionEasingEmphasizedInterpolator;

    /* renamed from: t  reason: collision with root package name */
    public static final int f22762t = 1;

    /* renamed from: u  reason: collision with root package name */
    public static final int f22763u = 2;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final LinkedHashSet<b> f22764f = new LinkedHashSet<>();

    /* renamed from: g  reason: collision with root package name */
    private int f22765g;

    /* renamed from: h  reason: collision with root package name */
    private int f22766h;

    /* renamed from: i  reason: collision with root package name */
    private TimeInterpolator f22767i;

    /* renamed from: j  reason: collision with root package name */
    private TimeInterpolator f22768j;

    /* renamed from: k  reason: collision with root package name */
    private int f22769k = 0;
    @ScrollState

    /* renamed from: l  reason: collision with root package name */
    private int f22770l = 2;

    /* renamed from: m  reason: collision with root package name */
    private int f22771m = 0;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    public ViewPropertyAnimator f22772n;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface ScrollState {
    }

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationEnd(Animator animator) {
            ViewPropertyAnimator unused = HideBottomViewOnScrollBehavior.this.f22772n = null;
        }
    }

    public interface b {
        void a(@NonNull View view, @ScrollState int i10);
    }

    public HideBottomViewOnScrollBehavior() {
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void L(@NonNull V v10, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f22772n = v10.animate().translationY((float) i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new a());
    }

    private void V(@NonNull V v10, @ScrollState int i10) {
        this.f22770l = i10;
        Iterator<b> it2 = this.f22764f.iterator();
        while (it2.hasNext()) {
            it2.next().a(v10, this.f22770l);
        }
    }

    public boolean E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, @NonNull View view2, int i10, int i11) {
        return i10 == 2;
    }

    public void K(@NonNull b bVar) {
        this.f22764f.add(bVar);
    }

    public void M() {
        this.f22764f.clear();
    }

    public boolean N() {
        return this.f22770l == 1;
    }

    public boolean O() {
        return this.f22770l == 2;
    }

    public void P(@NonNull b bVar) {
        this.f22764f.remove(bVar);
    }

    public void Q(@NonNull V v10, @Dimension int i10) {
        this.f22771m = i10;
        if (this.f22770l == 1) {
            v10.setTranslationY((float) (this.f22769k + i10));
        }
    }

    public void R(@NonNull V v10) {
        S(v10, true);
    }

    public void S(@NonNull V v10, boolean z10) {
        if (!N()) {
            ViewPropertyAnimator viewPropertyAnimator = this.f22772n;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                v10.clearAnimation();
            }
            V(v10, 1);
            int i10 = this.f22769k + this.f22771m;
            if (z10) {
                L(v10, i10, (long) this.f22766h, this.f22768j);
                return;
            }
            v10.setTranslationY((float) i10);
        }
    }

    public void T(@NonNull V v10) {
        U(v10, true);
    }

    public void U(@NonNull V v10, boolean z10) {
        if (!O()) {
            ViewPropertyAnimator viewPropertyAnimator = this.f22772n;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                v10.clearAnimation();
            }
            V(v10, 2);
            if (z10) {
                L(v10, 0, (long) this.f22765g, this.f22767i);
                return;
            }
            v10.setTranslationY((float) 0);
        }
    }

    public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10) {
        this.f22769k = v10.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v10.getLayoutParams()).bottomMargin;
        this.f22765g = c3.a.f(v10.getContext(), f22759q, 225);
        this.f22766h = c3.a.f(v10.getContext(), f22760r, f22758p);
        Context context = v10.getContext();
        int i11 = f22761s;
        this.f22767i = c3.a.g(context, i11, com.google.android.material.animation.b.f22514d);
        this.f22768j = c3.a.g(v10.getContext(), i11, com.google.android.material.animation.b.f22513c);
        return super.p(coordinatorLayout, v10, i10);
    }

    public void x(CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        if (i11 > 0) {
            R(v10);
        } else if (i11 < 0) {
            T(v10);
        }
    }
}
