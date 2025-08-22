package com.google.mlkit.common.sdkinternal;

import java.lang.ref.ReferenceQueue;
import java.util.Set;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ReferenceQueue f26496a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Set f26497b;

    public /* synthetic */ q(ReferenceQueue referenceQueue, Set set) {
        this.f26496a = referenceQueue;
        this.f26497b = set;
    }

    public final void run() {
        ReferenceQueue referenceQueue = this.f26496a;
        Set set = this.f26497b;
        while (!set.isEmpty()) {
            try {
                ((t) referenceQueue.remove()).a();
            } catch (InterruptedException unused) {
            }
        }
    }
}
