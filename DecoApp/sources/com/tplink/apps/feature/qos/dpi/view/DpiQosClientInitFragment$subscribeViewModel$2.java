package com.tplink.apps.feature.qos.dpi.view;

import android.os.Bundle;
import androidx.navigation.fragment.f;
import com.tplink.apps.feature.qos.dpi.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class DpiQosClientInitFragment$subscribeViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ DpiQosClientInitFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosClientInitFragment$subscribeViewModel$2(DpiQosClientInitFragment dpiQosClientInitFragment) {
        super(1);
        this.this$0 = dpiQosClientInitFragment;
    }

    public final void a(Boolean bool) {
        this.this$0.M1().U().clear();
        Bundle bundle = new Bundle();
        bundle.putBoolean(DpiQosClientInitFragment.f38447s, false);
        f.a(this.this$0).W(c.C0337c.action_fragment_qos_client_init_high_to_fragment_qos_client_init, bundle);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
