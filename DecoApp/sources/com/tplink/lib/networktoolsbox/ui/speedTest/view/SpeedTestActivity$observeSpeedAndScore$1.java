package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.GameView;
import gm.l;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Float;)V"}, k = 3, mv = {1, 7, 1})
final class SpeedTestActivity$observeSpeedAndScore$1 extends Lambda implements l<Float, d1> {
    final /* synthetic */ SpeedTestActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestActivity$observeSpeedAndScore$1(SpeedTestActivity speedTestActivity) {
        super(1);
        this.this$0 = speedTestActivity;
    }

    public final void a(Float f10) {
        GameView gameView = SpeedTestActivity.g3(this.this$0).f66629d;
        f0.o(f10, "it");
        gameView.setDownloadSpeed(f10.floatValue());
        SpeedTestActivity.g3(this.this$0).C.setText(String.valueOf(new BigDecimal((double) f10.floatValue()).setScale(1, 4).floatValue()));
        SpeedTestActivity.g3(this.this$0).f66646u.setText(String.valueOf(new BigDecimal((double) f10.floatValue()).setScale(1, 4).floatValue()));
        SpeedTestActivity.g3(this.this$0).D.setText(this.this$0.getString(c.r.tools_common_download));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Float) obj);
        return d1.f92397a;
    }
}
