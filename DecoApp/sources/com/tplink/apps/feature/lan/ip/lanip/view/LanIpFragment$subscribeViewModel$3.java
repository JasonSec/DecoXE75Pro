package com.tplink.apps.feature.lan.ip.lanip.view;

import android.view.MenuItem;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class LanIpFragment$subscribeViewModel$3 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ LanIpFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LanIpFragment$subscribeViewModel$3(LanIpFragment lanIpFragment) {
        super(1);
        this.this$0 = lanIpFragment;
    }

    public final void a(Boolean bool) {
        MenuItem B1 = this.this$0.f32115r;
        if (B1 != null) {
            f0.o(bool, "it");
            B1.setEnabled(bool.booleanValue() && this.this$0.L1().v());
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
