package com.tplink.apps.feature.nat.upnp.view;

import d6.a;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class UPnPPortMapTableActivity$doSubscribeViewModel$1 extends FunctionReferenceImpl implements l<List<? extends a>, d1> {
    UPnPPortMapTableActivity$doSubscribeViewModel$1(Object obj) {
        super(1, obj, UPnPPortMapTableActivity.class, "handleRefreshStatus", "handleRefreshStatus(Ljava/util/List;)V", 0);
    }

    public final void i(@NotNull List<a> list) {
        f0.p(list, "p0");
        ((UPnPPortMapTableActivity) this.receiver).r2(list);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((List) obj);
        return d1.f92397a;
    }
}
