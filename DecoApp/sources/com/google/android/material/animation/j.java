package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private long f22527a;

    /* renamed from: b  reason: collision with root package name */
    private long f22528b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private TimeInterpolator f22529c;

    /* renamed from: d  reason: collision with root package name */
    private int f22530d;

    /* renamed from: e  reason: collision with root package name */
    private int f22531e;

    public j(long j10, long j11) {
        this.f22529c = null;
        this.f22530d = 0;
        this.f22531e = 1;
        this.f22527a = j10;
        this.f22528b = j11;
    }

    public j(long j10, long j11, @NonNull TimeInterpolator timeInterpolator) {
        this.f22530d = 0;
        this.f22531e = 1;
        this.f22527a = j10;
        this.f22528b = j11;
        this.f22529c = timeInterpolator;
    }

    @NonNull
    static j b(@NonNull ValueAnimator valueAnimator) {
        j jVar = new j(valueAnimator.getStartDelay(), valueAnimator.getDuration(), f(valueAnimator));
        jVar.f22530d = valueAnimator.getRepeatCount();
        jVar.f22531e = valueAnimator.getRepeatMode();
        return jVar;
    }

    private static TimeInterpolator f(@NonNull ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        return ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) ? b.f22512b : interpolator instanceof AccelerateInterpolator ? b.f22513c : interpolator instanceof DecelerateInterpolator ? b.f22514d : interpolator;
    }

    public void a(@NonNull Animator animator) {
        animator.setStartDelay(c());
        animator.setDuration(d());
        animator.setInterpolator(e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(g());
            valueAnimator.setRepeatMode(h());
        }
    }

    public long c() {
        return this.f22527a;
    }

    public long d() {
        return this.f22528b;
    }

    @Nullable
    public TimeInterpolator e() {
        TimeInterpolator timeInterpolator = this.f22529c;
        return timeInterpolator != null ? timeInterpolator : b.f22512b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (c() == jVar.c() && d() == jVar.d() && g() == jVar.g() && h() == jVar.h()) {
            return e().getClass().equals(jVar.e().getClass());
        }
        return false;
    }

    public int g() {
        return this.f22530d;
    }

    public int h() {
        return this.f22531e;
    }

    public int hashCode() {
        return (((((((((int) (c() ^ (c() >>> 32))) * 31) + ((int) (d() ^ (d() >>> 32)))) * 31) + e().getClass().hashCode()) * 31) + g()) * 31) + h();
    }

    @NonNull
    public String toString() {
        return 10 + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + c() + " duration: " + d() + " interpolator: " + e().getClass() + " repeatCount: " + g() + " repeatMode: " + h() + "}\n";
    }
}
