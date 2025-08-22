package com.tplink.tpm5.component.more.vpn.viewmodel;

import com.tplink.libtpnetwork.vpn.bean.surfshark.SurfSharkServerBean;
import com.tplink.tpm5.component.more.vpn.bean.ThirdPartyServerBean;
import gm.l;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "Lcom/tplink/libtpnetwork/vpn/bean/surfshark/SurfSharkServerBean;", "it", "Ljava/util/ArrayList;", "Lcom/tplink/tpm5/component/more/vpn/bean/ThirdPartyServerBean;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "a", "(Ljava/util/List;)Ljava/util/ArrayList;"}, k = 3, mv = {1, 7, 1})
final class ThirdPartyVPNClientViewModel$getSurfSharkVPNServerList$2 extends Lambda implements l<List<? extends SurfSharkServerBean>, ArrayList<ThirdPartyServerBean>> {

    /* renamed from: a  reason: collision with root package name */
    public static final ThirdPartyVPNClientViewModel$getSurfSharkVPNServerList$2 f70109a = new ThirdPartyVPNClientViewModel$getSurfSharkVPNServerList$2();

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(((ThirdPartyServerBean) t10).getDisplayName(), ((ThirdPartyServerBean) t11).getDisplayName());
        }
    }

    ThirdPartyVPNClientViewModel$getSurfSharkVPNServerList$2() {
        super(1);
    }

    /* renamed from: a */
    public final ArrayList<ThirdPartyServerBean> invoke(@NotNull List<? extends SurfSharkServerBean> list) {
        f0.p(list, "it");
        HashSet hashSet = new HashSet();
        ArrayList<ThirdPartyServerBean> arrayList = new ArrayList<>();
        for (SurfSharkServerBean surfSharkServerBean : list) {
            if (hashSet.add(surfSharkServerBean.getCountry() + " - " + surfSharkServerBean.getLocation())) {
                arrayList.add(new ThirdPartyServerBean(0, surfSharkServerBean.getCountry(), surfSharkServerBean.getCountryCode(), surfSharkServerBean.getLocation(), surfSharkServerBean.getPubKey(), surfSharkServerBean.getConnectionName(), 0.0f, 0, 0, 449, (u) null));
            }
        }
        if (arrayList.size() > 1) {
            y.n0(arrayList, new a());
        }
        return arrayList;
    }
}
