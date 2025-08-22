package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.Visibility;
import androidx.transition.p0;

public final class i extends Visibility {
    @NonNull
    public Animator I0(@NonNull ViewGroup viewGroup, @NonNull View view, @Nullable p0 p0Var, @Nullable p0 p0Var2) {
        return ValueAnimator.ofFloat(new float[]{0.0f});
    }

    @NonNull
    public Animator K0(@NonNull ViewGroup viewGroup, @NonNull View view, @Nullable p0 p0Var, @Nullable p0 p0Var2) {
        return ValueAnimator.ofFloat(new float[]{0.0f});
    }
}
