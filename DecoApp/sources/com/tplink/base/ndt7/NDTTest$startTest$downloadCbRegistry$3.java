package com.tplink.base.ndt7;

import com.tplink.base.ndt7.NDTTest;
import gb.d;
import gm.q;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class NDTTest$startTest$downloadCbRegistry$3 extends FunctionReferenceImpl implements q<d, Throwable, NDTTest.TestType, d1> {
    NDTTest$startTest$downloadCbRegistry$3(Object obj) {
        super(3, obj, NDTTest.class, "onFinished", "onFinished(Lcom/tplink/base/ndt7/models/ClientResponse;Ljava/lang/Throwable;Lcom/tplink/base/ndt7/NDTTest$TestType;)V", 0);
    }

    public final void i(@Nullable d dVar, @Nullable Throwable th2, @Nullable NDTTest.TestType testType) {
        ((NDTTest) this.receiver).onFinished(dVar, th2, testType);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        i((d) obj, (Throwable) obj2, (NDTTest.TestType) obj3);
        return d1.f92397a;
    }
}
