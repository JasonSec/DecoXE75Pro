package com.tplink.apps.feature.internet.wan.view;

import com.tplink.apps.data.internet.wan.model.b;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class InternetIPv4HomeFragment$subscribeViewModel$1 extends FunctionReferenceImpl implements l<b, d1> {
    InternetIPv4HomeFragment$subscribeViewModel$1(Object obj) {
        super(1, obj, InternetIPv4HomeFragment.class, "updateIPv4Info", "updateIPv4Info(Lcom/tplink/apps/data/internet/wan/model/IPv4Detail;)V", 0);
    }

    public final void i(@Nullable b bVar) {
        ((InternetIPv4HomeFragment) this.receiver).J1(bVar);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((b) obj);
        return d1.f92397a;
    }
}
