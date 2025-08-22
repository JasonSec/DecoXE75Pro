package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config;

import android.content.Context;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class SurfSharkVpnFragment$subscribeToViewModel$2 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ SurfSharkVpnFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SurfSharkVpnFragment$subscribeToViewModel$2(SurfSharkVpnFragment surfSharkVpnFragment) {
        super(1);
        this.this$0 = surfSharkVpnFragment;
    }

    public final void a(Boolean bool) {
        if (f0.g(bool, Boolean.TRUE)) {
            this.this$0.g5();
        } else if (f0.g(bool, Boolean.FALSE)) {
            b.a aVar = b.f46261a;
            Context requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            aVar.u(requireContext, Integer.valueOf(R.string.vpn_client_select_server_failed), (CharSequence) null);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}
