package com.google.mlkit.common.sdkinternal;

import com.google.mlkit.common.sdkinternal.a;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

final class t extends PhantomReference implements a.C0276a {

    /* renamed from: a  reason: collision with root package name */
    private final Set f26499a;

    /* renamed from: b  reason: collision with root package name */
    private final Runnable f26500b;

    /* synthetic */ t(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, s sVar) {
        super(obj, referenceQueue);
        this.f26499a = set;
        this.f26500b = runnable;
    }

    public final void a() {
        if (this.f26499a.remove(this)) {
            clear();
            this.f26500b.run();
        }
    }
}
