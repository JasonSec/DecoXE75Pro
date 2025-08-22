package com.tplink.apps.feature.lan.ip.dhcp.view;

import com.tplink.apps.data.lan.ip.dhcp.model.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class DHCPServerConfigFragment$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ DHCPServerConfigFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DHCPServerConfigFragment$subscribeViewModel$1(DHCPServerConfigFragment dHCPServerConfigFragment) {
        super(1);
        this.this$0 = dHCPServerConfigFragment;
    }

    public final void a(Boolean bool) {
        a s10 = this.this$0.M1().s();
        if (s10 != null) {
            DHCPServerConfigFragment dHCPServerConfigFragment = this.this$0;
            DHCPServerConfigFragment.B1(dHCPServerConfigFragment).f34821c.setVisibility(8);
            DHCPServerConfigFragment.B1(dHCPServerConfigFragment).f34822d.setVisibility(0);
            if (dHCPServerConfigFragment.M1().P()) {
                dHCPServerConfigFragment.P1(s10);
            } else {
                dHCPServerConfigFragment.Q1(s10);
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
