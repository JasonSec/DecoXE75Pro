package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class g {

    /* renamed from: a  reason: collision with root package name */
    private final View f24091a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final View f24092b;

    /* renamed from: c  reason: collision with root package name */
    private final List<AnimatorListenerAdapter> f24093c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final List<View> f24094d = new ArrayList();
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private ValueAnimator.AnimatorUpdateListener f24095e;

    /* renamed from: f  reason: collision with root package name */
    private long f24096f;

    /* renamed from: g  reason: collision with root package name */
    private int f24097g;

    /* renamed from: h  reason: collision with root package name */
    private int f24098h;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationStart(Animator animator) {
            g.this.f24092b.setVisibility(0);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        public void onAnimationEnd(Animator animator) {
            g.this.f24092b.setVisibility(8);
        }
    }

    public g(@NonNull View view, @NonNull View view2) {
        this.f24091a = view;
        this.f24092b = view2;
    }

    private void f(Animator animator, List<AnimatorListenerAdapter> list) {
        for (AnimatorListenerAdapter addListener : list) {
            animator.addListener(addListener);
        }
    }

    private AnimatorSet g(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{k(z10), l(z10), i(z10)});
        return animatorSet;
    }

    private Animator i(boolean z10) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{(float) ((this.f24092b.getLeft() - this.f24091a.getLeft()) + (this.f24091a.getRight() - this.f24092b.getRight())), 0.0f});
        ofFloat.addUpdateListener(q.m(this.f24094d));
        ofFloat.setDuration(this.f24096f);
        ofFloat.setInterpolator(v.a(z10, com.google.android.material.animation.b.f22512b));
        return ofFloat;
    }

    private Animator k(boolean z10) {
        Rect c10 = j0.c(this.f24091a, this.f24097g);
        Rect c11 = j0.c(this.f24092b, this.f24098h);
        Rect rect = new Rect(c10);
        ValueAnimator ofObject = ValueAnimator.ofObject(new u(rect), new Object[]{c10, c11});
        ofObject.addUpdateListener(new f(this, rect));
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f24095e;
        if (animatorUpdateListener != null) {
            ofObject.addUpdateListener(animatorUpdateListener);
        }
        ofObject.setDuration(this.f24096f);
        ofObject.setInterpolator(v.a(z10, com.google.android.material.animation.b.f22512b));
        return ofObject;
    }

    private Animator l(boolean z10) {
        List<View> i10 = j0.i(this.f24092b);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(q.e(i10));
        ofFloat.setDuration(this.f24096f);
        ofFloat.setInterpolator(v.a(z10, com.google.android.material.animation.b.f22511a));
        return ofFloat;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(Rect rect, ValueAnimator valueAnimator) {
        j0.w(this.f24092b, rect);
    }

    @NonNull
    @CanIgnoreReturnValue
    public g c(@NonNull Collection<View> collection) {
        this.f24094d.addAll(collection);
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public g d(@NonNull View... viewArr) {
        Collections.addAll(this.f24094d, viewArr);
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public g e(@NonNull AnimatorListenerAdapter animatorListenerAdapter) {
        this.f24093c.add(animatorListenerAdapter);
        return this;
    }

    @NonNull
    public Animator h() {
        AnimatorSet g10 = g(false);
        g10.addListener(new b());
        f(g10, this.f24093c);
        return g10;
    }

    @NonNull
    public Animator j() {
        AnimatorSet g10 = g(true);
        g10.addListener(new a());
        f(g10, this.f24093c);
        return g10;
    }

    @NonNull
    @CanIgnoreReturnValue
    public g n(@Nullable ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f24095e = animatorUpdateListener;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public g o(int i10) {
        this.f24097g = i10;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public g p(long j10) {
        this.f24096f = j10;
        return this;
    }

    @NonNull
    @CanIgnoreReturnValue
    public g q(int i10) {
        this.f24098h = i10;
        return this;
    }
}
