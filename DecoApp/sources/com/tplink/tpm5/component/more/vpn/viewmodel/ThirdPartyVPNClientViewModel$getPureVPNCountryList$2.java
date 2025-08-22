package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnCountryBean;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnCountryListResult;
import com.tplink.libtpnetwork.vpn.bean.purevpn.PureVpnResult;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import gm.l;
import java.util.ArrayList;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnResult;", "Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnCountryListResult;", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/libtpnetwork/vpn/bean/purevpn/PureVpnResult;)V"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$getPureVPNCountryList$2 extends Lambda implements l<PureVpnResult<PureVpnCountryListResult>, d1> {
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(((ThirdPartyServerBean) t10).getDisplayName(), ((ThirdPartyServerBean) t11).getDisplayName());
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$getPureVPNCountryList$2(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
    }

    public final void a(@NotNull PureVpnResult<PureVpnCountryListResult> pureVpnResult) {
        f0.p(pureVpnResult, "it");
        if (pureVpnResult.getHeader().getResponseCode() == 200) {
            ArrayList arrayList = new ArrayList();
            for (PureVpnCountryBean next : pureVpnResult.getBody().getCountries()) {
                if (!ArraysKt___ArraysKt.T8(ThirdPartyVPNClientViewModel.f70078id, next.getName())) {
                    arrayList.add(new ThirdPartyServerBean(0, next.getName(), next.getIsoCode(), (String) null, (String) null, next.getProtocols().get(0).getDns().get(0).getName(), 0.0f, 0, 0, 473, (u) null));
                }
            }
            if (arrayList.size() > 1) {
                y.n0(arrayList, new a());
            }
            this.this$0.Z.n(arrayList);
            return;
        }
        this.this$0.Z.n(new ArrayList());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((PureVpnResult) obj);
        return d1.f92397a;
    }
}
