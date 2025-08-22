package com.tplink.apps.feature.nat.portforwarding.viewmodel;

import com.tplink.apps.data.nat.portforwarding.model.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/nat/portforwarding/model/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/nat/portforwarding/model/b;)V"}, k = 3, mv = {1, 7, 1})
final class PortForwardingEditViewModel$getLanIpInfo$1 extends Lambda implements l<b, d1> {
    final /* synthetic */ PortForwardingEditViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PortForwardingEditViewModel$getLanIpInfo$1(PortForwardingEditViewModel portForwardingEditViewModel) {
        super(1);
        this.this$0 = portForwardingEditViewModel;
    }

    public final void a(b bVar) {
        PortForwardingEditViewModel portForwardingEditViewModel = this.this$0;
        String b10 = vd.b.b(bVar.e() & (bVar.f() + 1));
        f0.o(b10, "getIPv4StringValue(it.ip and it.subnetMask + 1)");
        portForwardingEditViewModel.v0(b10);
        PortForwardingEditViewModel portForwardingEditViewModel2 = this.this$0;
        String b11 = vd.b.b(((bVar.e() & bVar.f()) + (~bVar.f())) - 1);
        f0.o(b11, "getIPv4StringValue((it.i… it.subnetMask.inv() - 1)");
        portForwardingEditViewModel2.o0(b11);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((b) obj);
        return d1.f92397a;
    }
}
