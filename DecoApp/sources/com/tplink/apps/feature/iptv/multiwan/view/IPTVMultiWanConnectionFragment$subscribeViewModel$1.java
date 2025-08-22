package com.tplink.apps.feature.iptv.multiwan.view;

import com.tplink.apps.data.internet.wan.model.e;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class IPTVMultiWanConnectionFragment$subscribeViewModel$1 extends FunctionReferenceImpl implements l<e, d1> {
    IPTVMultiWanConnectionFragment$subscribeViewModel$1(Object obj) {
        super(1, obj, IPTVMultiWanConnectionFragment.class, "updateInternetTabView", "updateInternetTabView(Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanInfo;)V", 0);
    }

    public final void i(@Nullable e eVar) {
        ((IPTVMultiWanConnectionFragment) this.receiver).J1(eVar);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((e) obj);
        return d1.f92397a;
    }
}
