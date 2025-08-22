package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import androidx.annotation.Nullable;

class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Animator f23867a;

    a() {
    }

    public void a() {
        Animator animator = this.f23867a;
        if (animator != null) {
            animator.cancel();
        }
    }

    public void b() {
        this.f23867a = null;
    }

    public void c(Animator animator) {
        a();
        this.f23867a = animator;
    }
}
