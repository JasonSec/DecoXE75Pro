package com.tplink.tpm5.component.more.vpn.view.client.thirdparty.config;

import android.content.Context;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;)V"}, k = 3, mv = {1, 7, 1})
final class IpVanishVpnFragment$subscribeToViewModel$3 extends Lambda implements l<ServerSettingBean, d1> {
    final /* synthetic */ IpVanishVpnFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IpVanishVpnFragment$subscribeToViewModel$3(IpVanishVpnFragment ipVanishVpnFragment) {
        super(1);
        this.this$0 = ipVanishVpnFragment;
    }

    public final void a(@Nullable ServerSettingBean serverSettingBean) {
        if (serverSettingBean == null) {
            b.a aVar = b.f46261a;
            Context requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            aVar.u(requireContext, Integer.valueOf(R.string.vpn_client_select_server_failed), (CharSequence) null);
            return;
        }
        this.this$0.i5(serverSettingBean);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ServerSettingBean) obj);
        return d1.f92397a;
    }
}
