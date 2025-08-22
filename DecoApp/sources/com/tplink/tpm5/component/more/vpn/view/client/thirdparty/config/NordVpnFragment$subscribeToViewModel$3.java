package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config;

import android.content.Context;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.VpnServerConfigBean;
import com.tplink.tpm5.component.more.vpn.viewmodel.ThirdPartyVPNClientViewModel;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 7, 1})
final class NordVpnFragment$subscribeToViewModel$3 extends Lambda implements l<Long, d1> {
    final /* synthetic */ NordVpnFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NordVpnFragment$subscribeToViewModel$3(NordVpnFragment nordVpnFragment) {
        super(1);
        this.this$0 = nordVpnFragment;
    }

    public final void a(@Nullable Long l10) {
        String str;
        if (l10 == null) {
            b.a aVar = b.f46261a;
            Context requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, Integer.valueOf(R.string.vpn_client_set_up_loading), (CharSequence) null, (Integer) null, 8, (Object) null);
        } else if (l10.longValue() == -1) {
            b.a aVar2 = b.f46261a;
            Context requireContext2 = this.this$0.requireContext();
            f0.o(requireContext2, "requireContext()");
            aVar2.u(requireContext2, Integer.valueOf(R.string.vpn_client_select_server_failed), (CharSequence) null);
        } else {
            ThirdPartyVPNClientViewModel j52 = this.this$0.l4();
            VpnServerConfigBean vpnServerInfo = this.this$0.g4().getVpnServerInfo();
            if (vpnServerInfo == null || (str = vpnServerInfo.getToken()) == null) {
                str = "";
            }
            j52.u4(str, l10.longValue());
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Long) obj);
        return d1.f92397a;
    }
}
