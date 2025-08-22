package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardAccountConfigResult;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardAccountConfigResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardAccountConfigResult;)V"}, k = 3, mv = {1, 7, 1})
final class VPNServerViewModel$getWireGuardAccountConfig$3 extends Lambda implements l<WireGuardAccountConfigResult, d1> {
    final /* synthetic */ boolean $isAccountPage;
    final /* synthetic */ VPNServerViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNServerViewModel$getWireGuardAccountConfig$3(boolean z10, VPNServerViewModel vPNServerViewModel) {
        super(1);
        this.$isAccountPage = z10;
        this.this$0 = vPNServerViewModel;
    }

    public final void a(WireGuardAccountConfigResult wireGuardAccountConfigResult) {
        (this.$isAccountPage ? this.this$0.f70147r : this.this$0.f70148s).n(wireGuardAccountConfigResult);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((WireGuardAccountConfigResult) obj);
        return d1.f92397a;
    }
}
