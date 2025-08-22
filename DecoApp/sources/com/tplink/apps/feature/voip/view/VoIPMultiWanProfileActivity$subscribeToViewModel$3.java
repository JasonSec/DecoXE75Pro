package com.tplink.apps.feature.voip.view;

import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import gm.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
final class VoIPMultiWanProfileActivity$subscribeToViewModel$3 extends Lambda implements l<List<? extends InternetMultiWanProfile>, d1> {
    final /* synthetic */ VoIPMultiWanProfileActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VoIPMultiWanProfileActivity$subscribeToViewModel$3(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity) {
        super(1);
        this.this$0 = voIPMultiWanProfileActivity;
    }

    public final void a(List<InternetMultiWanProfile> list) {
        f0.o(list, "it");
        Iterable iterable = list;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = iterable.iterator();
        while (true) {
            String str = null;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            ProfileInfo profileInfo = ((InternetMultiWanProfile) next).getProfileInfo();
            if (profileInfo != null) {
                str = profileInfo.getIspType();
            }
            if (f0.g(str, "custom")) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next2 : iterable) {
            ProfileInfo profileInfo2 = ((InternetMultiWanProfile) next2).getProfileInfo();
            if (f0.g(profileInfo2 != null ? profileInfo2.getIspType() : null, "isp")) {
                arrayList2.add(next2);
            }
        }
        this.this$0.M2().k(!arrayList.isEmpty());
        this.this$0.L2().p(arrayList.isEmpty());
        this.this$0.K2().i(!arrayList.isEmpty());
        this.this$0.L2().m(arrayList);
        this.this$0.O2().j(arrayList2.isEmpty());
        this.this$0.N2().p(arrayList2.isEmpty());
        this.this$0.N2().m(arrayList2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return d1.f92397a;
    }
}
