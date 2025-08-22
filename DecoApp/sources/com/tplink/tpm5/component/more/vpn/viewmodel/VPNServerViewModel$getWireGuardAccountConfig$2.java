package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.tpm5.component.more.vpn.repository.bo.result.WireGuardAccountConfigResult;
import gm.l;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/reactivex/disposables/b;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "invoke", "(Lio/reactivex/disposables/b;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class VPNServerViewModel$getWireGuardAccountConfig$2 extends Lambda implements l<b, d1> {
    final /* synthetic */ boolean $isAccountPage;
    final /* synthetic */ boolean $isAddAccount;
    final /* synthetic */ VPNServerViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VPNServerViewModel$getWireGuardAccountConfig$2(boolean z10, VPNServerViewModel vPNServerViewModel, boolean z11) {
        super(1);
        this.$isAccountPage = z10;
        this.this$0 = vPNServerViewModel;
        this.$isAddAccount = z11;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((b) obj);
        return d1.f92397a;
    }

    public final void invoke(b bVar) {
        com.tplink.base.lib.b bVar2;
        WireGuardAccountConfigResult wireGuardAccountConfigResult;
        if (this.$isAccountPage) {
            bVar2 = this.this$0.f70147r;
            wireGuardAccountConfigResult = new WireGuardAccountConfigResult(String.valueOf(this.$isAddAccount));
        } else {
            bVar2 = this.this$0.f70148s;
            wireGuardAccountConfigResult = new WireGuardAccountConfigResult(String.valueOf(this.$isAddAccount));
        }
        bVar2.n(wireGuardAccountConfigResult);
    }
}
