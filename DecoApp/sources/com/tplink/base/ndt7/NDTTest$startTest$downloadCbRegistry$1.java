package com.tplink.base.ndt7;

import gb.d;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class NDTTest$startTest$downloadCbRegistry$1 extends FunctionReferenceImpl implements l<d, d1> {
    NDTTest$startTest$downloadCbRegistry$1(Object obj) {
        super(1, obj, NDTTest.class, "onDownloadProgress", "onDownloadProgress(Lcom/tplink/base/ndt7/models/ClientResponse;)V", 0);
    }

    public final void i(@NotNull d dVar) {
        f0.p(dVar, "p0");
        ((NDTTest) this.receiver).onDownloadProgress(dVar);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((d) obj);
        return d1.f92397a;
    }
}
