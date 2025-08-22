package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.j0;
import com.google.android.material.internal.q;
import com.google.android.material.search.SearchBar;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

class i {

    /* renamed from: j  reason: collision with root package name */
    private static final long f24551j = 250;

    /* renamed from: k  reason: collision with root package name */
    private static final long f24552k = 500;

    /* renamed from: l  reason: collision with root package name */
    private static final long f24553l = 750;

    /* renamed from: m  reason: collision with root package name */
    private static final long f24554m = 250;

    /* renamed from: n  reason: collision with root package name */
    private static final long f24555n = 250;

    /* renamed from: o  reason: collision with root package name */
    private static final long f24556o = 300;

    /* renamed from: p  reason: collision with root package name */
    private static final long f24557p = 75;

    /* renamed from: q  reason: collision with root package name */
    private static final long f24558q = 250;

    /* renamed from: r  reason: collision with root package name */
    private static final long f24559r = 100;

    /* renamed from: a  reason: collision with root package name */
    private final Set<SearchBar.b> f24560a = new LinkedHashSet();

    /* renamed from: b  reason: collision with root package name */
    private final Set<AnimatorListenerAdapter> f24561b = new LinkedHashSet();

    /* renamed from: c  reason: collision with root package name */
    private final Set<AnimatorListenerAdapter> f24562c = new LinkedHashSet();
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Animator f24563d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Animator f24564e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f24565f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f24566g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f24567h = true;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public Animator f24568i = null;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationEnd(Animator animator) {
            i.this.k(new h());
        }
    }

    class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f24570a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Animator f24571b;

        b(View view, Animator animator) {
            this.f24570a = view;
            this.f24571b = animator;
        }

        public void onAnimationEnd(Animator animator) {
            this.f24570a.setVisibility(8);
            this.f24571b.start();
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        public void onAnimationEnd(Animator animator) {
            Animator unused = i.this.f24568i = null;
        }
    }

    class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchBar f24574a;

        d(SearchBar searchBar) {
            this.f24574a = searchBar;
        }

        public void onAnimationEnd(Animator animator) {
            boolean unused = i.this.f24565f = false;
        }

        public void onAnimationStart(Animator animator) {
            this.f24574a.setVisibility(4);
        }
    }

    class e extends AnimatorListenerAdapter {
        e() {
        }

        public void onAnimationEnd(Animator animator) {
            Animator unused = i.this.f24568i = null;
        }
    }

    class f extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchBar f24577a;

        f(SearchBar searchBar) {
            this.f24577a = searchBar;
        }

        public void onAnimationEnd(Animator animator) {
            this.f24577a.setVisibility(0);
            boolean unused = i.this.f24566g = false;
        }

        public void onAnimationStart(Animator animator) {
            this.f24577a.D0();
        }
    }

    private interface g {
        void a(SearchBar.b bVar);
    }

    i() {
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void A(MaterialShapeDrawable materialShapeDrawable, View view, ValueAnimator valueAnimator) {
        materialShapeDrawable.p0(1.0f - valueAnimator.getAnimatedFraction());
        ViewCompat.I1(view, materialShapeDrawable);
        view.setAlpha(1.0f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(SearchBar searchBar, View view, AppBarLayout appBarLayout, boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(new Animator[]{t(searchBar, view), o(searchBar, view, appBarLayout)});
        animatorSet.addListener(new c());
        for (AnimatorListenerAdapter addListener : this.f24561b) {
            animatorSet.addListener(addListener);
        }
        if (z10) {
            animatorSet.setDuration(0);
        }
        animatorSet.start();
        this.f24568i = animatorSet;
    }

    /* access modifiers changed from: private */
    public void k(g gVar) {
        for (SearchBar.b a10 : this.f24560a) {
            gVar.a(a10);
        }
    }

    private Animator l(SearchBar searchBar, View view, AppBarLayout appBarLayout) {
        return p(searchBar, view, appBarLayout).p(250).e(new f(searchBar)).h();
    }

    private Animator m(@Nullable View view) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(q.f(view));
        TimeInterpolator timeInterpolator = com.google.android.material.animation.b.f22511a;
        ofFloat.setInterpolator(timeInterpolator);
        long j10 = 0;
        ofFloat.setDuration(this.f24567h ? 250 : 0);
        if (this.f24567h) {
            j10 = 500;
        }
        ofFloat.setStartDelay(j10);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        ofFloat2.addUpdateListener(q.f(view));
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration(250);
        ofFloat2.setStartDelay(f24553l);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(new Animator[]{ofFloat, ofFloat2});
        return animatorSet;
    }

    private List<View> n(View view) {
        boolean q10 = j0.q(view);
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if ((!q10 && (childAt instanceof ActionMenuView)) || (q10 && !(childAt instanceof ActionMenuView))) {
                    arrayList.add(childAt);
                }
            }
        }
        return arrayList;
    }

    private Animator o(SearchBar searchBar, View view, @Nullable AppBarLayout appBarLayout) {
        return p(searchBar, view, appBarLayout).p(300).e(new d(searchBar)).j();
    }

    private com.google.android.material.internal.g p(SearchBar searchBar, View view, @Nullable AppBarLayout appBarLayout) {
        return new com.google.android.material.internal.g(searchBar, view).n(q(searchBar, view)).o(appBarLayout != null ? appBarLayout.getTop() : 0).c(n(view));
    }

    private ValueAnimator.AnimatorUpdateListener q(SearchBar searchBar, View view) {
        MaterialShapeDrawable m10 = MaterialShapeDrawable.m(view.getContext());
        m10.k0(searchBar.getCornerSize());
        m10.n0(ViewCompat.R(searchBar));
        return new d(m10, view);
    }

    private List<View> r(SearchBar searchBar) {
        List<View> i10 = j0.i(searchBar);
        if (searchBar.getCenterView() != null) {
            i10.remove(searchBar.getCenterView());
        }
        return i10;
    }

    private Animator s(SearchBar searchBar) {
        List<View> r10 = r(searchBar);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(q.e(r10));
        ofFloat.setDuration(f24559r);
        ofFloat.setInterpolator(com.google.android.material.animation.b.f22511a);
        return ofFloat;
    }

    private Animator t(SearchBar searchBar, View view) {
        List<View> r10 = r(searchBar);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        ofFloat.addUpdateListener(q.e(r10));
        ofFloat.addUpdateListener(new e(view));
        ofFloat.setDuration(75);
        ofFloat.setInterpolator(com.google.android.material.animation.b.f22511a);
        return ofFloat;
    }

    private Animator u(@Nullable View view) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(q.f(view));
        ofFloat.setInterpolator(com.google.android.material.animation.b.f22511a);
        ofFloat.setDuration(250);
        return ofFloat;
    }

    private Animator v(TextView textView, @Nullable View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(250);
        animatorSet.play(w(textView));
        if (view != null) {
            animatorSet.play(u(view));
        }
        return animatorSet;
    }

    private Animator w(TextView textView) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(q.f(textView));
        ofFloat.setInterpolator(com.google.android.material.animation.b.f22511a);
        ofFloat.setDuration(250);
        return ofFloat;
    }

    /* access modifiers changed from: package-private */
    public boolean D(@NonNull AnimatorListenerAdapter animatorListenerAdapter) {
        return this.f24562c.remove(animatorListenerAdapter);
    }

    /* access modifiers changed from: package-private */
    public boolean E(@NonNull AnimatorListenerAdapter animatorListenerAdapter) {
        return this.f24561b.remove(animatorListenerAdapter);
    }

    /* access modifiers changed from: package-private */
    public boolean F(SearchBar.b bVar) {
        return this.f24560a.remove(bVar);
    }

    /* access modifiers changed from: package-private */
    public void G(boolean z10) {
        this.f24567h = z10;
    }

    /* access modifiers changed from: package-private */
    public void H(SearchBar searchBar, View view, @Nullable AppBarLayout appBarLayout, boolean z10) {
        Animator animator;
        if (y() && (animator = this.f24568i) != null) {
            animator.cancel();
        }
        this.f24566g = true;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(new Animator[]{l(searchBar, view, appBarLayout), s(searchBar)});
        animatorSet.addListener(new e());
        for (AnimatorListenerAdapter addListener : this.f24562c) {
            animatorSet.addListener(addListener);
        }
        if (z10) {
            animatorSet.setDuration(0);
        }
        animatorSet.start();
        this.f24568i = animatorSet;
    }

    /* access modifiers changed from: package-private */
    public void I(SearchBar searchBar, View view, @Nullable AppBarLayout appBarLayout, boolean z10) {
        Animator animator;
        if (x() && (animator = this.f24568i) != null) {
            animator.cancel();
        }
        this.f24565f = true;
        view.setVisibility(4);
        view.post(new c(this, searchBar, view, appBarLayout, z10));
    }

    /* access modifiers changed from: package-private */
    public void J(SearchBar searchBar) {
        k(new f());
        TextView textView = searchBar.getTextView();
        View centerView = searchBar.getCenterView();
        View f10 = c0.f(searchBar);
        Animator v10 = v(textView, f10);
        v10.addListener(new a());
        this.f24563d = v10;
        textView.setAlpha(0.0f);
        if (f10 != null) {
            f10.setAlpha(0.0f);
        }
        if (centerView instanceof com.google.android.material.animation.a) {
            ((com.google.android.material.animation.a) centerView).a(new g(v10));
        } else if (centerView != null) {
            centerView.setAlpha(0.0f);
            centerView.setVisibility(0);
            Animator m10 = m(centerView);
            this.f24564e = m10;
            m10.addListener(new b(centerView, v10));
            m10.start();
        } else {
            v10.start();
        }
    }

    /* access modifiers changed from: package-private */
    public void K(SearchBar searchBar) {
        Animator animator = this.f24563d;
        if (animator != null) {
            animator.end();
        }
        Animator animator2 = this.f24564e;
        if (animator2 != null) {
            animator2.end();
        }
        View centerView = searchBar.getCenterView();
        if (centerView instanceof com.google.android.material.animation.a) {
            ((com.google.android.material.animation.a) centerView).stopAnimation();
        }
        if (centerView != null) {
            centerView.setAlpha(0.0f);
        }
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull AnimatorListenerAdapter animatorListenerAdapter) {
        this.f24562c.add(animatorListenerAdapter);
    }

    /* access modifiers changed from: package-private */
    public void i(@NonNull AnimatorListenerAdapter animatorListenerAdapter) {
        this.f24561b.add(animatorListenerAdapter);
    }

    /* access modifiers changed from: package-private */
    public void j(SearchBar.b bVar) {
        this.f24560a.add(bVar);
    }

    /* access modifiers changed from: package-private */
    public boolean x() {
        return this.f24566g;
    }

    /* access modifiers changed from: package-private */
    public boolean y() {
        return this.f24565f;
    }

    /* access modifiers changed from: package-private */
    public boolean z() {
        return this.f24567h;
    }
}
