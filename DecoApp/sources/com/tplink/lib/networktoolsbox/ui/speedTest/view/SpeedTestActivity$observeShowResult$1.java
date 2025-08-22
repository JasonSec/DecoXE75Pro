package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class SpeedTestActivity$observeShowResult$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ SpeedTestActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestActivity$observeShowResult$1(SpeedTestActivity speedTestActivity) {
        super(1);
        this.this$0 = speedTestActivity;
    }

    public final void a(Boolean bool) {
        f0.o(bool, "it");
        if (bool.booleanValue()) {
            this.this$0.W = true;
            SpeedTestActivity.g3(this.this$0).f66641p.setVisibility(8);
            GameResultDialog d32 = this.this$0.r3();
            Integer f10 = this.this$0.t3().getCurrentScore().f();
            f0.m(f10);
            d32.f(f10.intValue());
            GameResultDialog d33 = this.this$0.r3();
            final SpeedTestActivity speedTestActivity = this.this$0;
            d33.e(new a<d1>() {
                public final void invoke() {
                    speedTestActivity.t3().getShowScoreTvGroup().q(Boolean.FALSE);
                    SpeedTestActivity speedTestActivity = speedTestActivity;
                    float avgPing = speedTestActivity.t3().getAvgPing();
                    Float f10 = speedTestActivity.t3().getUploadSpeed().f();
                    f0.m(f10);
                    float floatValue = f10.floatValue();
                    Float f11 = speedTestActivity.t3().getDownloadSpeed().f();
                    f0.m(f11);
                    speedTestActivity.U3(avgPing, floatValue, f11.floatValue());
                }
            });
            if (!this.this$0.r3().isShowing()) {
                this.this$0.r3().show();
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
