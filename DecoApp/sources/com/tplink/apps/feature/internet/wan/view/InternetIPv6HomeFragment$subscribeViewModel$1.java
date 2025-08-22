package com.tplink.apps.feature.internet.wan.view;

import com.tplink.apps.data.internet.wan.model.c;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class InternetIPv6HomeFragment$subscribeViewModel$1 extends FunctionReferenceImpl implements l<c, d1> {
    InternetIPv6HomeFragment$subscribeViewModel$1(Object obj) {
        super(1, obj, InternetIPv6HomeFragment.class, "updateIPv6Info", "updateIPv6Info(Lcom/tplink/apps/data/internet/wan/model/IPv6Detail;)V", 0);
    }

    public final void i(@Nullable c cVar) {
        ((InternetIPv6HomeFragment) this.receiver).L1(cVar);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((c) obj);
        return d1.f92397a;
    }
}
