package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class w {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<b> f24183a = new ArrayList<>();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private b f24184b = null;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    ValueAnimator f24185c = null;

    /* renamed from: d  reason: collision with root package name */
    private final Animator.AnimatorListener f24186d = new a();

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationEnd(Animator animator) {
            w wVar = w.this;
            if (wVar.f24185c == animator) {
                wVar.f24185c = null;
            }
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        final int[] f24188a;

        /* renamed from: b  reason: collision with root package name */
        final ValueAnimator f24189b;

        b(int[] iArr, ValueAnimator valueAnimator) {
            this.f24188a = iArr;
            this.f24189b = valueAnimator;
        }
    }

    private void b() {
        ValueAnimator valueAnimator = this.f24185c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f24185c = null;
        }
    }

    private void e(@NonNull b bVar) {
        ValueAnimator valueAnimator = bVar.f24189b;
        this.f24185c = valueAnimator;
        valueAnimator.start();
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f24186d);
        this.f24183a.add(bVar);
    }

    public void c() {
        ValueAnimator valueAnimator = this.f24185c;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f24185c = null;
        }
    }

    public void d(int[] iArr) {
        b bVar;
        int size = this.f24183a.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                bVar = null;
                break;
            }
            bVar = this.f24183a.get(i10);
            if (StateSet.stateSetMatches(bVar.f24188a, iArr)) {
                break;
            }
            i10++;
        }
        b bVar2 = this.f24184b;
        if (bVar != bVar2) {
            if (bVar2 != null) {
                b();
            }
            this.f24184b = bVar;
            if (bVar != null) {
                e(bVar);
            }
        }
    }
}
