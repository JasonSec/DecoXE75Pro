package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.i0;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.h;
import com.google.android.material.internal.i;
import com.google.android.material.internal.j0;
import com.google.android.material.internal.q;
import com.google.android.material.internal.u;
import com.google.android.material.internal.v;
import com.google.android.material.search.SearchView;
import java.util.Objects;

class z {
    private static final long A = 350;
    private static final long B = 150;
    private static final long C = 300;

    /* renamed from: n  reason: collision with root package name */
    private static final long f24598n = 300;

    /* renamed from: o  reason: collision with root package name */
    private static final long f24599o = 50;

    /* renamed from: p  reason: collision with root package name */
    private static final long f24600p = 250;

    /* renamed from: q  reason: collision with root package name */
    private static final long f24601q = 150;

    /* renamed from: r  reason: collision with root package name */
    private static final long f24602r = 75;

    /* renamed from: s  reason: collision with root package name */
    private static final long f24603s = 300;

    /* renamed from: t  reason: collision with root package name */
    private static final long f24604t = 250;

    /* renamed from: u  reason: collision with root package name */
    private static final long f24605u = 42;

    /* renamed from: v  reason: collision with root package name */
    private static final long f24606v = 0;

    /* renamed from: w  reason: collision with root package name */
    private static final long f24607w = 83;

    /* renamed from: x  reason: collision with root package name */
    private static final long f24608x = 0;

    /* renamed from: y  reason: collision with root package name */
    private static final long f24609y = 250;

    /* renamed from: z  reason: collision with root package name */
    private static final float f24610z = 0.95f;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final SearchView f24611a;

    /* renamed from: b  reason: collision with root package name */
    private final View f24612b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final ClippableRoundedCornerLayout f24613c;

    /* renamed from: d  reason: collision with root package name */
    private final FrameLayout f24614d;

    /* renamed from: e  reason: collision with root package name */
    private final FrameLayout f24615e;

    /* renamed from: f  reason: collision with root package name */
    private final Toolbar f24616f;

    /* renamed from: g  reason: collision with root package name */
    private final Toolbar f24617g;

    /* renamed from: h  reason: collision with root package name */
    private final TextView f24618h;

    /* renamed from: i  reason: collision with root package name */
    private final EditText f24619i;

    /* renamed from: j  reason: collision with root package name */
    private final ImageButton f24620j;

    /* renamed from: k  reason: collision with root package name */
    private final View f24621k;

    /* renamed from: l  reason: collision with root package name */
    private final TouchObserverFrameLayout f24622l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public SearchBar f24623m;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationEnd(Animator animator) {
            if (!z.this.f24611a.q()) {
                z.this.f24611a.M();
            }
            z.this.f24611a.setTransitionState(SearchView.TransitionState.SHOWN);
        }

        public void onAnimationStart(Animator animator) {
            z.this.f24613c.setVisibility(0);
            z.this.f24623m.D0();
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        public void onAnimationEnd(Animator animator) {
            z.this.f24613c.setVisibility(8);
            if (!z.this.f24611a.q()) {
                z.this.f24611a.m();
            }
            z.this.f24611a.setTransitionState(SearchView.TransitionState.HIDDEN);
        }

        public void onAnimationStart(Animator animator) {
            z.this.f24611a.setTransitionState(SearchView.TransitionState.HIDING);
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        public void onAnimationEnd(Animator animator) {
            if (!z.this.f24611a.q()) {
                z.this.f24611a.M();
            }
            z.this.f24611a.setTransitionState(SearchView.TransitionState.SHOWN);
        }

        public void onAnimationStart(Animator animator) {
            z.this.f24613c.setVisibility(0);
            z.this.f24611a.setTransitionState(SearchView.TransitionState.SHOWING);
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        public void onAnimationEnd(Animator animator) {
            z.this.f24613c.setVisibility(8);
            if (!z.this.f24611a.q()) {
                z.this.f24611a.m();
            }
            z.this.f24611a.setTransitionState(SearchView.TransitionState.HIDDEN);
        }

        public void onAnimationStart(Animator animator) {
            z.this.f24611a.setTransitionState(SearchView.TransitionState.HIDING);
        }
    }

    class e extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f24628a;

        e(boolean z10) {
            this.f24628a = z10;
        }

        public void onAnimationEnd(Animator animator) {
            z.this.Q(this.f24628a ? 1.0f : 0.0f);
            if (this.f24628a) {
                z.this.f24613c.a();
            }
        }

        public void onAnimationStart(Animator animator) {
            z.this.Q(this.f24628a ? 0.0f : 1.0f);
        }
    }

    z(SearchView searchView) {
        this.f24611a = searchView;
        this.f24612b = searchView.f24511a;
        this.f24613c = searchView.f24512b;
        this.f24614d = searchView.f24515e;
        this.f24615e = searchView.f24516f;
        this.f24616f = searchView.f24517g;
        this.f24617g = searchView.f24518h;
        this.f24618h = searchView.f24519i;
        this.f24619i = searchView.f24520j;
        this.f24620j = searchView.f24521k;
        this.f24621k = searchView.f24522l;
        this.f24622l = searchView.f24523m;
    }

    private int A(View view) {
        int c10 = i0.c((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        int k02 = ViewCompat.k0(this.f24623m);
        return j0.q(this.f24623m) ? ((this.f24623m.getWidth() - this.f24623m.getRight()) + c10) - k02 : (this.f24623m.getLeft() - c10) + k02;
    }

    private int B() {
        return ((this.f24623m.getTop() + this.f24623m.getBottom()) / 2) - ((this.f24615e.getTop() + this.f24615e.getBottom()) / 2);
    }

    private Animator C(boolean z10) {
        return H(z10, false, this.f24614d);
    }

    private Animator D(boolean z10) {
        Rect b10 = j0.b(this.f24611a);
        Rect o10 = o();
        Rect rect = new Rect(o10);
        float cornerSize = this.f24623m.getCornerSize();
        ValueAnimator ofObject = ValueAnimator.ofObject(new u(rect), new Object[]{o10, b10});
        ofObject.addUpdateListener(new y(this, cornerSize, rect));
        ofObject.setDuration(z10 ? 300 : 250);
        ofObject.setInterpolator(v.a(z10, com.google.android.material.animation.b.f22512b));
        return ofObject;
    }

    private Animator E(boolean z10) {
        TimeInterpolator timeInterpolator = z10 ? com.google.android.material.animation.b.f22511a : com.google.android.material.animation.b.f22512b;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setDuration(z10 ? 300 : 250);
        ofFloat.setInterpolator(v.a(z10, timeInterpolator));
        ofFloat.addUpdateListener(q.f(this.f24612b));
        return ofFloat;
    }

    private Animator F(boolean z10) {
        return H(z10, true, this.f24618h);
    }

    private AnimatorSet G(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{I()});
        k(animatorSet);
        animatorSet.setInterpolator(v.a(z10, com.google.android.material.animation.b.f22512b));
        animatorSet.setDuration(z10 ? A : 300);
        return animatorSet;
    }

    private Animator H(boolean z10, boolean z11, View view) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{(float) (z11 ? A(view) : z(view)), 0.0f});
        ofFloat.addUpdateListener(q.n(view));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{(float) B(), 0.0f});
        ofFloat2.addUpdateListener(q.p(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        animatorSet.setDuration(z10 ? 300 : 250);
        animatorSet.setInterpolator(v.a(z10, com.google.android.material.animation.b.f22512b));
        return animatorSet;
    }

    private Animator I() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{(float) this.f24613c.getHeight(), 0.0f});
        ofFloat.addUpdateListener(q.p(this.f24613c));
        return ofFloat;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(float f10, Rect rect, ValueAnimator valueAnimator) {
        this.f24613c.c(rect, f10 * (1.0f - valueAnimator.getAnimatedFraction()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N() {
        AnimatorSet y10 = y(true);
        y10.addListener(new a());
        y10.start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O() {
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f24613c;
        clippableRoundedCornerLayout.setTranslationY((float) clippableRoundedCornerLayout.getHeight());
        AnimatorSet G = G(true);
        G.addListener(new c());
        G.start();
    }

    private void P(float f10) {
        ActionMenuView b10;
        if (this.f24611a.t() && (b10 = c0.b(this.f24616f)) != null) {
            b10.setAlpha(f10);
        }
    }

    /* access modifiers changed from: private */
    public void Q(float f10) {
        this.f24620j.setAlpha(f10);
        this.f24621k.setAlpha(f10);
        this.f24622l.setAlpha(f10);
        P(f10);
    }

    private void R(Drawable drawable) {
        if (drawable instanceof DrawerArrowDrawable) {
            ((DrawerArrowDrawable) drawable).setProgress(1.0f);
        }
        if (drawable instanceof h) {
            ((h) drawable).a(1.0f);
        }
    }

    private void S(Toolbar toolbar) {
        ActionMenuView b10 = c0.b(toolbar);
        if (b10 != null) {
            for (int i10 = 0; i10 < b10.getChildCount(); i10++) {
                View childAt = b10.getChildAt(i10);
                childAt.setClickable(false);
                childAt.setFocusable(false);
                childAt.setFocusableInTouchMode(false);
            }
        }
    }

    private void U() {
        int i10;
        Toolbar toolbar;
        Menu menu = this.f24617g.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (this.f24623m.getMenuResId() == -1 || !this.f24611a.t()) {
            toolbar = this.f24617g;
            i10 = 8;
        } else {
            this.f24617g.x(this.f24623m.getMenuResId());
            S(this.f24617g);
            toolbar = this.f24617g;
            i10 = 0;
        }
        toolbar.setVisibility(i10);
    }

    private void W() {
        if (this.f24611a.q()) {
            this.f24611a.m();
        }
        AnimatorSet y10 = y(false);
        y10.addListener(new b());
        y10.start();
    }

    private void X() {
        if (this.f24611a.q()) {
            this.f24611a.m();
        }
        AnimatorSet G = G(false);
        G.addListener(new d());
        G.start();
    }

    private void Y() {
        if (this.f24611a.q()) {
            this.f24611a.M();
        }
        this.f24611a.setTransitionState(SearchView.TransitionState.SHOWING);
        U();
        this.f24619i.setText(this.f24623m.getText());
        EditText editText = this.f24619i;
        editText.setSelection(editText.getText().length());
        this.f24613c.setVisibility(4);
        this.f24613c.post(new v(this));
    }

    private void Z() {
        if (this.f24611a.q()) {
            SearchView searchView = this.f24611a;
            Objects.requireNonNull(searchView);
            searchView.postDelayed(new w(searchView), 150);
        }
        this.f24613c.setVisibility(4);
        this.f24613c.post(new x(this));
    }

    private void j(AnimatorSet animatorSet) {
        ActionMenuView b10 = c0.b(this.f24616f);
        if (b10 != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{(float) z(b10), 0.0f});
            ofFloat.addUpdateListener(q.n(b10));
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{(float) B(), 0.0f});
            ofFloat2.addUpdateListener(q.p(b10));
            animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        }
    }

    private void k(AnimatorSet animatorSet) {
        ImageButton e10 = c0.e(this.f24616f);
        if (e10 != null) {
            Drawable q10 = androidx.core.graphics.drawable.d.q(e10.getDrawable());
            if (this.f24611a.r()) {
                m(animatorSet, q10);
                n(animatorSet, q10);
                return;
            }
            R(q10);
        }
    }

    private void l(AnimatorSet animatorSet) {
        ImageButton e10 = c0.e(this.f24616f);
        if (e10 != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{(float) A(e10), 0.0f});
            ofFloat.addUpdateListener(q.n(e10));
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{(float) B(), 0.0f});
            ofFloat2.addUpdateListener(q.p(e10));
            animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        }
    }

    private void m(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof DrawerArrowDrawable) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
            ofFloat.addUpdateListener(new u((DrawerArrowDrawable) drawable));
            animatorSet.playTogether(new Animator[]{ofFloat});
        }
    }

    private void n(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof h) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
            ofFloat.addUpdateListener(new t((h) drawable));
            animatorSet.playTogether(new Animator[]{ofFloat});
        }
    }

    private Rect o() {
        int[] iArr = new int[2];
        this.f24623m.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        int[] iArr2 = new int[2];
        this.f24613c.getLocationOnScreen(iArr2);
        int i12 = i10 - iArr2[0];
        int i13 = i11 - iArr2[1];
        return new Rect(i12, i13, this.f24623m.getWidth() + i12, this.f24623m.getHeight() + i13);
    }

    private Animator p(boolean z10) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setDuration(z10 ? 300 : 250);
        ofFloat.setInterpolator(v.a(z10, com.google.android.material.animation.b.f22512b));
        if (this.f24611a.t()) {
            ofFloat.addUpdateListener(new i(c0.b(this.f24617g), c0.b(this.f24616f)));
        }
        return ofFloat;
    }

    private Animator q(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        l(animatorSet);
        k(animatorSet);
        j(animatorSet);
        animatorSet.setDuration(z10 ? 300 : 250);
        animatorSet.setInterpolator(v.a(z10, com.google.android.material.animation.b.f22512b));
        return animatorSet;
    }

    private Animator r(boolean z10) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setDuration(z10 ? 50 : 42);
        ofFloat.setStartDelay(z10 ? 250 : 0);
        ofFloat.setInterpolator(v.a(z10, com.google.android.material.animation.b.f22511a));
        ofFloat.addUpdateListener(q.f(this.f24620j));
        return ofFloat;
    }

    private Animator s(boolean z10) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setDuration(z10 ? 150 : f24607w);
        ofFloat.setStartDelay(z10 ? 75 : 0);
        ofFloat.setInterpolator(v.a(z10, com.google.android.material.animation.b.f22511a));
        ofFloat.addUpdateListener(q.f(this.f24621k, this.f24622l));
        return ofFloat;
    }

    private Animator t(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{s(z10), v(z10), u(z10)});
        return animatorSet;
    }

    private Animator u(boolean z10) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{f24610z, 1.0f});
        ofFloat.setDuration(z10 ? 300 : 250);
        ofFloat.setInterpolator(v.a(z10, com.google.android.material.animation.b.f22512b));
        ofFloat.addUpdateListener(q.h(this.f24622l));
        return ofFloat;
    }

    private Animator v(boolean z10) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{(((float) this.f24622l.getHeight()) * 0.050000012f) / 2.0f, 0.0f});
        ofFloat.setDuration(z10 ? 300 : 250);
        ofFloat.setInterpolator(v.a(z10, com.google.android.material.animation.b.f22512b));
        ofFloat.addUpdateListener(q.p(this.f24621k));
        return ofFloat;
    }

    private Animator w(boolean z10) {
        return H(z10, false, this.f24617g);
    }

    private Animator x(boolean z10) {
        return H(z10, true, this.f24619i);
    }

    private AnimatorSet y(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{E(z10), D(z10), r(z10), t(z10), q(z10), C(z10), w(z10), p(z10), x(z10), F(z10)});
        animatorSet.addListener(new e(z10));
        return animatorSet;
    }

    private int z(View view) {
        int b10 = i0.b((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        return j0.q(this.f24623m) ? this.f24623m.getLeft() - b10 : (this.f24623m.getRight() - this.f24611a.getWidth()) + b10;
    }

    /* access modifiers changed from: package-private */
    public void J() {
        if (this.f24623m != null) {
            W();
        } else {
            X();
        }
    }

    /* access modifiers changed from: package-private */
    public void T(SearchBar searchBar) {
        this.f24623m = searchBar;
    }

    /* access modifiers changed from: package-private */
    public void V() {
        if (this.f24623m != null) {
            Y();
        } else {
            Z();
        }
    }
}
