package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.i;
import com.google.android.datatransport.runtime.j;
import com.google.android.datatransport.runtime.r;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f21223a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f21224b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ i f21225c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j f21226d;

    public /* synthetic */ b(c cVar, r rVar, i iVar, j jVar) {
        this.f21223a = cVar;
        this.f21224b = rVar;
        this.f21225c = iVar;
        this.f21226d = jVar;
    }

    public final void run() {
        this.f21223a.e(this.f21224b, this.f21225c, this.f21226d);
    }
}
