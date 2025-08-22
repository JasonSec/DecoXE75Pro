package com.tplink.apps.feature.lan.ip.dhcp.viewmodel;

import com.tplink.apps.data.lan.ip.dhcp.model.a;
import com.tplink.apps.feature.lan.ip.dhcp.view.DHCPModeFragment;
import fr.bmartel.protocol.http.utils.c;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/lan/ip/dhcp/model/a;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/lan/ip/dhcp/model/a;)V"}, k = 3, mv = {1, 7, 1})
final class DHCPServerViewModel$getDHCPConfig$1 extends Lambda implements l<a, d1> {
    final /* synthetic */ DHCPServerViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DHCPServerViewModel$getDHCPConfig$1(DHCPServerViewModel dHCPServerViewModel) {
        super(1);
        this.this$0 = dHCPServerViewModel;
    }

    public final void a(a aVar) {
        a aVar2 = aVar;
        if (f0.g(aVar.p(), "0.0.0.0")) {
            aVar2.B("");
        }
        if (f0.g(aVar.q(), "0.0.0.0")) {
            aVar2.C("");
        }
        if (f0.g(aVar.u(), "0.0.0.0")) {
            aVar2.G("");
        }
        this.this$0.h0(aVar.r());
        this.this$0.i0(f0.g(aVar.o(), DHCPModeFragment.f31941s));
        this.this$0.w().n(aVar2);
        this.this$0.k0(a.n(aVar, false, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, c.f80366b, (Object) null));
        this.this$0.d0(a.n(aVar, false, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, c.f80366b, (Object) null));
        androidx.lifecycle.f0<Boolean> F = this.this$0.F();
        Boolean bool = Boolean.TRUE;
        F.n(bool);
        this.this$0.y().n(bool);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((a) obj);
        return d1.f92397a;
    }
}
