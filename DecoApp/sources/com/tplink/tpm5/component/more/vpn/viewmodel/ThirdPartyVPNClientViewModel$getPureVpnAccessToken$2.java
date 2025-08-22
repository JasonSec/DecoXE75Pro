package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnAccessTokenResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnUserInfoResult;
import gm.l;
import io.reactivex.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003 \u0005* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnAccessTokenResult;", "it", "Lio/reactivex/e0;", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnResult;", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnUserInfoResult;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnAccessTokenResult;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$getPureVpnAccessToken$2 extends Lambda implements l<PureVpnAccessTokenResult, e0<? extends PureVpnResult<PureVpnUserInfoResult>>> {
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$getPureVpnAccessToken$2(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
    }

    /* renamed from: a */
    public final e0<? extends PureVpnResult<PureVpnUserInfoResult>> invoke(@NotNull PureVpnAccessTokenResult pureVpnAccessTokenResult) {
        f0.p(pureVpnAccessTokenResult, "it");
        this.this$0.f70108z = pureVpnAccessTokenResult.getAccessToken();
        return this.this$0.c0().O(this.this$0.f70108z);
    }
}
