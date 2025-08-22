package com.skydoves.progressview;

import android.animation.Animator;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0005\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¨\u0006\u0006"}, d2 = {"Landroid/animation/Animator;", "Lkotlin/Function0;", "Lkotlin/d1;", "start", "finish", "doStartAndFinish", "progressview_release"}, k = 2, mv = {1, 4, 0})
public final class AnimatorExtensionKt {
    public static final void doStartAndFinish(@NotNull Animator animator, @NotNull a<d1> aVar, @NotNull a<d1> aVar2) {
        f0.q(animator, "$this$doStartAndFinish");
        f0.q(aVar, "start");
        f0.q(aVar2, "finish");
        animator.addListener(new AnimatorExtensionKt$doStartAndFinish$1(aVar, aVar2));
    }
}
