package com.tplink.apps.feature.iptv.multiwan.view;

import com.tplink.apps.data.internet.wan.model.e;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class IPTVMultiWanFragment$subscribeToViewModel$1 extends FunctionReferenceImpl implements l<e, d1> {
    IPTVMultiWanFragment$subscribeToViewModel$1(Object obj) {
        super(1, obj, IPTVMultiWanFragment.class, "handleIPTVInfo", "handleIPTVInfo(Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanInfo;)V", 0);
    }

    public final void i(@NotNull e eVar) {
        f0.p(eVar, "p0");
        ((IPTVMultiWanFragment) this.receiver).i2(eVar);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((e) obj);
        return d1.f92397a;
    }
}
