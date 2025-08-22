package com.google.android.material.circularreveal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewAnimationUtils;
import androidx.annotation.NonNull;
import com.google.android.material.circularreveal.b;

public final class a {

    /* renamed from: com.google.android.material.circularreveal.a$a  reason: collision with other inner class name */
    class C0258a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f23273a;

        C0258a(b bVar) {
            this.f23273a = bVar;
        }

        public void onAnimationEnd(Animator animator) {
            this.f23273a.b();
        }

        public void onAnimationStart(Animator animator) {
            this.f23273a.a();
        }
    }

    private a() {
    }

    @NonNull
    public static Animator a(@NonNull b bVar, float f10, float f11, float f12) {
        ObjectAnimator ofObject = ObjectAnimator.ofObject(bVar, b.c.f23276a, b.C0259b.f23274b, new b.e[]{new b.e(f10, f11, f12)});
        b.e revealInfo = bVar.getRevealInfo();
        if (revealInfo != null) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal((View) bVar, (int) f10, (int) f11, revealInfo.f23281c, f12);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(new Animator[]{ofObject, createCircularReveal});
            return animatorSet;
        }
        throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
    }

    @NonNull
    public static Animator b(b bVar, float f10, float f11, float f12, float f13) {
        ObjectAnimator ofObject = ObjectAnimator.ofObject(bVar, b.c.f23276a, b.C0259b.f23274b, new b.e[]{new b.e(f10, f11, f12), new b.e(f10, f11, f13)});
        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal((View) bVar, (int) f10, (int) f11, f12, f13);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{ofObject, createCircularReveal});
        return animatorSet;
    }

    @NonNull
    public static Animator.AnimatorListener c(@NonNull b bVar) {
        return new C0258a(bVar);
    }
}
