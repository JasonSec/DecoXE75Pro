package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(I)V"}, k = 3, mv = {1, 7, 1})
final class SpeedTestActivity$initGameView$1 extends Lambda implements l<Integer, d1> {
    final /* synthetic */ SpeedTestActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestActivity$initGameView$1(SpeedTestActivity speedTestActivity) {
        super(1);
        this.this$0 = speedTestActivity;
    }

    public final void a(int i10) {
        this.this$0.t3().getCurrentScore().q(Integer.valueOf(i10));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Number) obj).intValue());
        return d1.f92397a;
    }
}
