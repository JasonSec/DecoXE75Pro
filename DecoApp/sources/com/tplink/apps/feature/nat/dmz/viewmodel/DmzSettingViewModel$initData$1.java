package com.tplink.apps.feature.nat.dmz.viewmodel;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import w5.c;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw5/c;", "kotlin.jvm.PlatformType", "lanIpInfo", "Lkotlin/d1;", "a", "(Lw5/c;)V"}, k = 3, mv = {1, 7, 1})
final class DmzSettingViewModel$initData$1 extends Lambda implements l<c, d1> {
    final /* synthetic */ DmzSettingViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DmzSettingViewModel$initData$1(DmzSettingViewModel dmzSettingViewModel) {
        super(1);
        this.this$0 = dmzSettingViewModel;
    }

    public final void a(c cVar) {
        DmzSettingViewModel dmzSettingViewModel = this.this$0;
        f0.o(cVar, "lanIpInfo");
        dmzSettingViewModel.E(cVar);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((c) obj);
        return d1.f92397a;
    }
}
