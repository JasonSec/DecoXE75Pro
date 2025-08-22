package com.tplink.tpm5.component.more.vpn.view.client.config;

import com.tplink.tpm5.component.more.vpn.repository.bo.ServerSettingBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;", "analyzeResult", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/ServerSettingBean;)V"}, k = 3, mv = {1, 7, 1})
final class WireGuardBaseFragment$subscribeToViewModel$1 extends Lambda implements l<ServerSettingBean, d1> {
    final /* synthetic */ WireGuardBaseFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WireGuardBaseFragment$subscribeToViewModel$1(WireGuardBaseFragment wireGuardBaseFragment) {
        super(1);
        this.this$0 = wireGuardBaseFragment;
    }

    public final void a(@Nullable ServerSettingBean serverSettingBean) {
        d1 d1Var;
        if (serverSettingBean != null) {
            this.this$0.y4(serverSettingBean);
            d1Var = d1.f92397a;
        } else {
            d1Var = null;
        }
        if (d1Var == null) {
            this.this$0.j5();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ServerSettingBean) obj);
        return d1.f92397a;
    }
}
