package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.libtpnetwork.vpn.bean.nordvpn.NordVpnCityBean;
import com.tplink.libtpnetwork.vpn.bean.nordvpn.NordVpnCountryResult;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import gm.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.u;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/libtpnetwork/vpn/bean/nordvpn/NordVpnCountryResult;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$getCountryList$2 extends Lambda implements l<List<? extends NordVpnCountryResult>, d1> {
    final /* synthetic */ ThirdPartyVPNClientViewModel this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(((ThirdPartyServerBean) t10).getDisplayName(), ((ThirdPartyServerBean) t11).getDisplayName());
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ThirdPartyVPNClientViewModel$getCountryList$2(ThirdPartyVPNClientViewModel thirdPartyVPNClientViewModel) {
        super(1);
        this.this$0 = thirdPartyVPNClientViewModel;
    }

    public final void a(List<? extends NordVpnCountryResult> list) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            this.this$0.H.n(new ArrayList());
            return;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (NordVpnCountryResult nordVpnCountryResult : list) {
            Collection cities = nordVpnCountryResult.getCities();
            if (!(cities == null || cities.isEmpty())) {
                for (NordVpnCityBean next : nordVpnCountryResult.getCities()) {
                    String str = nordVpnCountryResult.getName() + " - " + next.getName();
                    if (!ArraysKt___ArraysKt.T8(ThirdPartyVPNClientViewModel.f70076hd, str) && hashSet.add(str)) {
                        arrayList.add(new ThirdPartyServerBean(0, nordVpnCountryResult.getName(), nordVpnCountryResult.getCode(), next.getName(), (String) null, (String) null, 0.0f, nordVpnCountryResult.getId(), next.getId(), 113, (u) null));
                    }
                }
            }
        }
        if (arrayList.size() > 1) {
            y.n0(arrayList, new a());
        }
        this.this$0.H.n(arrayList);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return d1.f92397a;
    }
}
