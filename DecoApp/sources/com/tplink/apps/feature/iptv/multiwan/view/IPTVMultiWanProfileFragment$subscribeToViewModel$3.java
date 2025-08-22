package com.tplink.apps.feature.iptv.multiwan.view;

import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import u7.d;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 7, 1})
final class IPTVMultiWanProfileFragment$subscribeToViewModel$3 extends Lambda implements l<List<? extends InternetMultiWanProfile>, d1> {
    final /* synthetic */ IPTVMultiWanProfileFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    IPTVMultiWanProfileFragment$subscribeToViewModel$3(IPTVMultiWanProfileFragment iPTVMultiWanProfileFragment) {
        super(1);
        this.this$0 = iPTVMultiWanProfileFragment;
    }

    public final void a(List<InternetMultiWanProfile> list) {
        d D1 = this.this$0.Q1();
        f0.o(list, "it");
        D1.n(list);
        this.this$0.R1().k(!list.isEmpty());
        this.this$0.Q1().q(list.isEmpty());
        this.this$0.P1().i(!list.isEmpty());
        this.this$0.U1().p(this.this$0.W1());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((List) obj);
        return d1.f92397a;
    }
}
