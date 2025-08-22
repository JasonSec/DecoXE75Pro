package com.tplink.apps.feature.nat.dmz.viewmodel;

import com.tplink.apps.feature.nat.dmz.bean.analysis.DmzAnalysis;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import w5.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw5/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lw5/b;)V"}, k = 3, mv = {1, 7, 1})
final class DmzSettingViewModel$initData$3 extends Lambda implements l<b, d1> {
    final /* synthetic */ DmzSettingViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DmzSettingViewModel$initData$3(DmzSettingViewModel dmzSettingViewModel) {
        super(1);
        this.this$0 = dmzSettingViewModel;
    }

    public final void a(b bVar) {
        this.this$0.b0(bVar);
        this.this$0.w().n(Boolean.TRUE);
        this.this$0.e(DmzAnalysis.CATEGORY_DMZ, "Entry", rd.b.a().z(bVar));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((b) obj);
        return d1.f92397a;
    }
}
