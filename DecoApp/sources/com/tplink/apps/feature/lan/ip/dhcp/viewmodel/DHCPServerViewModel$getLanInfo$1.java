package com.tplink.apps.feature.lan.ip.dhcp.viewmodel;

import com.tplink.apps.data.lan.ip.dhcp.model.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/lan/ip/dhcp/model/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/lan/ip/dhcp/model/b;)V"}, k = 3, mv = {1, 7, 1})
final class DHCPServerViewModel$getLanInfo$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ DHCPServerViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DHCPServerViewModel$getLanInfo$1(DHCPServerViewModel dHCPServerViewModel) {
        super(1);
        this.this$0 = dHCPServerViewModel;
    }

    public final void a(b bVar) {
        this.this$0.j0(bVar.e());
        this.this$0.l0(bVar.f());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((b) obj);
        return d1.f92397a;
    }
}
