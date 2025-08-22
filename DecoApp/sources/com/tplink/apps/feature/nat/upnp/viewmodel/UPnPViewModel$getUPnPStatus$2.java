package com.tplink.apps.feature.nat.upnp.viewmodel;

import com.google.gson.Gson;
import com.tplink.apps.feature.nat.upnp.bean.analysis.UPnPAnalysis;
import com.tplink.apps.feature.nat.upnp.bean.analysis.UPnPGetInfoReportBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import rd.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class UPnPViewModel$getUPnPStatus$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ UPnPViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UPnPViewModel$getUPnPStatus$2(UPnPViewModel uPnPViewModel) {
        super(1);
        this.this$0 = uPnPViewModel;
    }

    public final void a(Boolean bool) {
        this.this$0.x().n(bool);
        this.this$0.y().n(Boolean.TRUE);
        UPnPViewModel uPnPViewModel = this.this$0;
        Gson a10 = b.a();
        f0.o(bool, "it");
        uPnPViewModel.e(UPnPAnalysis.CATEGORY_UPNP, "Entry", a10.z(new UPnPGetInfoReportBean(bool.booleanValue())));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
