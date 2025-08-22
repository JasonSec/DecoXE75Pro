package com.skydoves.progressview;

import android.animation.Animator;
import gm.a;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/skydoves/progressview/AnimatorExtensionKt$doStartAndFinish$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lkotlin/d1;", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "progressview_release"}, k = 1, mv = {1, 4, 0})
public final class AnimatorExtensionKt$doStartAndFinish$1 implements Animator.AnimatorListener {
    final /* synthetic */ a $finish;
    final /* synthetic */ a $start;

    AnimatorExtensionKt$doStartAndFinish$1(a aVar, a aVar2) {
        this.$start = aVar;
        this.$finish = aVar2;
    }

    public void onAnimationCancel(@Nullable Animator animator) {
    }

    public void onAnimationEnd(@Nullable Animator animator) {
        this.$finish.invoke();
    }

    public void onAnimationRepeat(@Nullable Animator animator) {
    }

    public void onAnimationStart(@Nullable Animator animator) {
        this.$start.invoke();
    }
}
