package com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel;

import gm.a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class WirelessExamineViewModel$increatePercentByPoll$1 extends Lambda implements a<Boolean> {
    final /* synthetic */ WirelessExamineViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineViewModel$increatePercentByPoll$1(WirelessExamineViewModel wirelessExamineViewModel) {
        super(0);
        this.this$0 = wirelessExamineViewModel;
    }

    @NotNull
    public final Boolean invoke() {
        Object f10 = this.this$0.progress.f();
        f0.m(f10);
        int intValue = ((Number) ((Pair) f10).getFirst()).intValue();
        Object obj = this.this$0.percentList.get(this.this$0.currentPercentIndex);
        f0.o(obj, "percentList[currentPercentIndex]");
        return Boolean.valueOf(intValue >= ((Number) obj).intValue());
    }
}
