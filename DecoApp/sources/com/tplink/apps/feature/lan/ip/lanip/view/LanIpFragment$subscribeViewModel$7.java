package com.tplink.apps.feature.lan.ip.lanip.view;

import com.tplink.apps.data.lan.ip.lanip.model.d;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "Lcom/tplink/apps/data/lan/ip/lanip/model/d;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/extensions/resource/k;)V"}, k = 3, mv = {1, 7, 1})
final class LanIpFragment$subscribeViewModel$7 extends Lambda implements l<k<d>, d1> {
    final /* synthetic */ LanIpFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LanIpFragment$subscribeViewModel$7(LanIpFragment lanIpFragment) {
        super(1);
        this.this$0 = lanIpFragment;
    }

    public final void a(k<d> kVar) {
        if ((kVar != null ? kVar.c() : null) != null) {
            LanSettingsViewModel A1 = this.this$0.K1();
            d c10 = kVar.c();
            f0.m(c10);
            A1.e0(c10);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((k) obj);
        return d1.f92397a;
    }
}
