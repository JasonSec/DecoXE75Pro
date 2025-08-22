package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestHistoryItem;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestHistoryItem;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestHistoryItem;)V"}, k = 3, mv = {1, 7, 1})
final class SpeedTestHistoryFragment$initView$1 extends Lambda implements l<SpeedTestHistoryItem, d1> {
    final /* synthetic */ SpeedTestHistoryFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestHistoryFragment$initView$1(SpeedTestHistoryFragment speedTestHistoryFragment) {
        super(1);
        this.this$0 = speedTestHistoryFragment;
    }

    public final void a(@NotNull SpeedTestHistoryItem speedTestHistoryItem) {
        f0.p(speedTestHistoryItem, "it");
        this.this$0.N2().clickHistoryItem(speedTestHistoryItem);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((SpeedTestHistoryItem) obj);
        return d1.f92397a;
    }
}
