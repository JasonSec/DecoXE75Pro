package com.tplink.apps.feature.iptv.multiwan.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class IPTVMultiWanInitialSheet$subscribeViewModel$1 extends FunctionReferenceImpl implements l<String, d1> {
    IPTVMultiWanInitialSheet$subscribeViewModel$1(Object obj) {
        super(1, obj, IPTVMultiWanInitialSheet.class, "switchModalPage", "switchModalPage(Ljava/lang/String;)V", 0);
    }

    public final void i(@NotNull String str) {
        f0.p(str, "p0");
        ((IPTVMultiWanInitialSheet) this.receiver).J3(str);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((String) obj);
        return d1.f92397a;
    }
}
