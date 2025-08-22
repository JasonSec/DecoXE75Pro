package com.tplink.apps.feature.iptv.multiwan.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class IPTVConnectionIPv4Fragment$subscribeViewModel$3 extends FunctionReferenceImpl implements l<Boolean, d1> {
    IPTVConnectionIPv4Fragment$subscribeViewModel$3(Object obj) {
        super(1, obj, IPTVConnectionIPv4Fragment.class, "handleIpv4StatusEvent", "handleIpv4StatusEvent(Ljava/lang/Boolean;)V", 0);
    }

    public final void i(@Nullable Boolean bool) {
        ((IPTVConnectionIPv4Fragment) this.receiver).C1(bool);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Boolean) obj);
        return d1.f92397a;
    }
}
