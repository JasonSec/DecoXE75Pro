package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Collection;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class q implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    private final a f24133a;

    /* renamed from: b  reason: collision with root package name */
    private final View[] f24134b;

    interface a {
        void a(@NonNull ValueAnimator valueAnimator, @NonNull View view);
    }

    @SuppressLint({"LambdaLast"})
    public q(@NonNull a aVar, @NonNull Collection<View> collection) {
        this.f24133a = aVar;
        this.f24134b = (View[]) collection.toArray(new View[0]);
    }

    @SuppressLint({"LambdaLast"})
    public q(@NonNull a aVar, @NonNull View... viewArr) {
        this.f24133a = aVar;
        this.f24134b = viewArr;
    }

    @NonNull
    public static q e(@NonNull Collection<View> collection) {
        return new q((a) new p(), collection);
    }

    @NonNull
    public static q f(@NonNull View... viewArr) {
        return new q((a) new p(), viewArr);
    }

    @NonNull
    public static q g(@NonNull Collection<View> collection) {
        return new q((a) new n(), collection);
    }

    @NonNull
    public static q h(@NonNull View... viewArr) {
        return new q((a) new n(), viewArr);
    }

    /* access modifiers changed from: private */
    public static void i(@NonNull ValueAnimator valueAnimator, @NonNull View view) {
        view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* access modifiers changed from: private */
    public static void j(@NonNull ValueAnimator valueAnimator, @NonNull View view) {
        Float f10 = (Float) valueAnimator.getAnimatedValue();
        view.setScaleX(f10.floatValue());
        view.setScaleY(f10.floatValue());
    }

    /* access modifiers changed from: private */
    public static void k(@NonNull ValueAnimator valueAnimator, @NonNull View view) {
        view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* access modifiers changed from: private */
    public static void l(@NonNull ValueAnimator valueAnimator, @NonNull View view) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @NonNull
    public static q m(@NonNull Collection<View> collection) {
        return new q((a) new m(), collection);
    }

    @NonNull
    public static q n(@NonNull View... viewArr) {
        return new q((a) new m(), viewArr);
    }

    @NonNull
    public static q o(@NonNull Collection<View> collection) {
        return new q((a) new o(), collection);
    }

    @NonNull
    public static q p(@NonNull View... viewArr) {
        return new q((a) new o(), viewArr);
    }

    public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        for (View a10 : this.f24134b) {
            this.f24133a.a(valueAnimator, a10);
        }
    }
}
