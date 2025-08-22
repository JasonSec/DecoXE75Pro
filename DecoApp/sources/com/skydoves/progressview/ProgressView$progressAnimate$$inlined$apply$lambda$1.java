package com.skydoves.progressview;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "com/skydoves/progressview/ProgressView$progressAnimate$1$1", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class ProgressView$progressAnimate$$inlined$apply$lambda$1 implements ValueAnimator.AnimatorUpdateListener {
    final /* synthetic */ ProgressView this$0;

    ProgressView$progressAnimate$$inlined$apply$lambda$1(ProgressView progressView) {
        this.this$0 = progressView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        f0.h(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            final float floatValue = ((Float) animatedValue).floatValue();
            ProgressView progressView = this.this$0;
            ProgressView.setLabelViewPosition$default(progressView, progressView.getPreviousMergedLabelPosition(floatValue), (a) null, 2, (Object) null);
            ViewExtensionKt.updateLayoutParams(this.this$0.getHighlightView(), new l<ViewGroup.LayoutParams, d1>(this) {
                final /* synthetic */ ProgressView$progressAnimate$$inlined$apply$lambda$1 this$0;

                {
                    this.this$0 = r1;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ViewGroup.LayoutParams) obj);
                    return d1.f92397a;
                }

                public final void invoke(@NotNull ViewGroup.LayoutParams layoutParams) {
                    f0.q(layoutParams, "$receiver");
                    if (this.this$0.this$0.isVertical()) {
                        layoutParams.height = (int) this.this$0.this$0.getPreviousMergedProgressSize(floatValue);
                    } else {
                        layoutParams.width = (int) this.this$0.this$0.getPreviousMergedProgressSize(floatValue);
                    }
                }
            });
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
    }
}
