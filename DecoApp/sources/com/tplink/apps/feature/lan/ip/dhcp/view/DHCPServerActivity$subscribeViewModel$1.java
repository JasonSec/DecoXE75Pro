package com.tplink.apps.feature.lan.ip.dhcp.view;

import com.tplink.apps.data.lan.ip.dhcp.model.a;
import fr.bmartel.protocol.http.utils.c;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import rd.b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class DHCPServerActivity$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ DHCPServerActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DHCPServerActivity$subscribeViewModel$1(DHCPServerActivity dHCPServerActivity) {
        super(1);
        this.this$0 = dHCPServerActivity;
    }

    public final void a(Boolean bool) {
        f0.o(bool, "it");
        if (bool.booleanValue()) {
            a f10 = this.this$0.o2().w().f();
            if (f10 != null) {
                DHCPServerActivity dHCPServerActivity = this.this$0;
                dHCPServerActivity.o2().k0(a.n(f10, false, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, c.f80366b, (Object) null));
                dHCPServerActivity.o2().d0(a.n(f10, false, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, c.f80366b, (Object) null));
            }
            this.this$0.W1("DHCPServer", "Entry", b.a().z(this.this$0.o2().H()));
            return;
        }
        this.this$0.finish();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
