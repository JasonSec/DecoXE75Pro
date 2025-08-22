package com.tplink.apps.feature.lan.ip.lanip.view;

import com.tplink.apps.data.lan.ip.lanip.model.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class LanIpIpv6Fragment$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ LanIpIpv6Fragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LanIpIpv6Fragment$subscribeViewModel$1(LanIpIpv6Fragment lanIpIpv6Fragment) {
        super(1);
        this.this$0 = lanIpIpv6Fragment;
    }

    public final void a(Boolean bool) {
        c f10;
        f0.o(bool, "it");
        if (bool.booleanValue() && (f10 = this.this$0.g2().N().f()) != null) {
            this.this$0.r2(f10);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
