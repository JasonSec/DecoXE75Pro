package com.tplink.base.ndt7;

import gb.h;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class NDTTest$startTest$downloadCbRegistry$2 extends FunctionReferenceImpl implements l<h, d1> {
    NDTTest$startTest$downloadCbRegistry$2(Object obj) {
        super(1, obj, NDTTest.class, "onMeasurementDownloadProgress", "onMeasurementDownloadProgress(Lcom/tplink/base/ndt7/models/Measurement;)V", 0);
    }

    public final void i(@NotNull h hVar) {
        f0.p(hVar, "p0");
        ((NDTTest) this.receiver).onMeasurementDownloadProgress(hVar);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((h) obj);
        return d1.f92397a;
    }
}
