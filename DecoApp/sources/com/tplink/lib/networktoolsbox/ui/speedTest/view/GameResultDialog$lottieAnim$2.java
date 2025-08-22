package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import com.airbnb.lottie.LottieAnimationView;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/airbnb/lottie/LottieAnimationView;", "kotlin.jvm.PlatformType", "a", "()Lcom/airbnb/lottie/LottieAnimationView;"}, k = 3, mv = {1, 7, 1})
final class GameResultDialog$lottieAnim$2 extends Lambda implements a<LottieAnimationView> {
    final /* synthetic */ GameResultDialog this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GameResultDialog$lottieAnim$2(GameResultDialog gameResultDialog) {
        super(0);
        this.this$0 = gameResultDialog;
    }

    /* renamed from: a */
    public final LottieAnimationView invoke() {
        return (LottieAnimationView) this.this$0.findViewById(c.i.back_anim);
    }
}
