package com.skydoves.progressview;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/skydoves/progressview/ProgressViewAnimation;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "getInterpolator", "Landroid/view/animation/Interpolator;", "NORMAL", "BOUNCE", "DECELERATE", "ACCELERATEDECELERATE", "progressview_release"}, k = 1, mv = {1, 1, 16})
public enum ProgressViewAnimation {
    NORMAL(0),
    BOUNCE(1),
    DECELERATE(2),
    ACCELERATEDECELERATE(3);
    
    private final int value;

    private ProgressViewAnimation(int i10) {
        this.value = i10;
    }

    @NotNull
    public final Interpolator getInterpolator() {
        int i10 = this.value;
        return i10 == BOUNCE.value ? new BounceInterpolator() : i10 == DECELERATE.value ? new DecelerateInterpolator() : i10 == ACCELERATEDECELERATE.value ? new AccelerateDecelerateInterpolator() : new AccelerateInterpolator();
    }

    public final int getValue() {
        return this.value;
    }
}
