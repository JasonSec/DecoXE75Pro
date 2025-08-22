package com.skydoves.progressview;

import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "com/skydoves/progressview/ProgressView$progressAnimate$1$3", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class ProgressView$progressAnimate$$inlined$apply$lambda$3 extends Lambda implements a<d1> {
    final /* synthetic */ ProgressView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ProgressView$progressAnimate$$inlined$apply$lambda$3(ProgressView progressView) {
        super(0);
        this.this$0 = progressView;
    }

    public final void invoke() {
        this.this$0.setAnimating(false);
    }
}
