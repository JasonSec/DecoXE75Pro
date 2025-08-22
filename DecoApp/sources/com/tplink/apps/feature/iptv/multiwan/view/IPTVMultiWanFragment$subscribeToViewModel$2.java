package com.tplink.apps.feature.iptv.multiwan.view;

import com.tplink.apps.data.iptv.model.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class IPTVMultiWanFragment$subscribeToViewModel$2 extends FunctionReferenceImpl implements l<b, d1> {
    IPTVMultiWanFragment$subscribeToViewModel$2(Object obj) {
        super(1, obj, IPTVMultiWanFragment.class, "handlePortInfo", "handlePortInfo(Lcom/tplink/apps/data/iptv/model/IPTVPortInfo;)V", 0);
    }

    public final void i(@NotNull b bVar) {
        f0.p(bVar, "p0");
        ((IPTVMultiWanFragment) this.receiver).j2(bVar);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((b) obj);
        return d1.f92397a;
    }
}
