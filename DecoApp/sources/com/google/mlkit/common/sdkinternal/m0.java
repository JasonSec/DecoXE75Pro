package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.internal.Preconditions;
import java.io.Closeable;

final class m0 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ p f26393a;

    /* synthetic */ m0(p pVar, l0 l0Var) {
        this.f26393a = pVar;
        Preconditions.checkState(((Thread) pVar.f26495d.getAndSet(Thread.currentThread())) == null);
    }

    public final void close() {
        this.f26393a.f26495d.set((Object) null);
        this.f26393a.e();
    }
}
