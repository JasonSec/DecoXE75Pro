package com.tplink.tdp.socket;

import com.tplink.tdp.socket.l;
import io.reactivex.subjects.c;
import ol.g;

public final /* synthetic */ class b implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f57646a;

    public /* synthetic */ b(c cVar) {
        this.f57646a = cVar;
    }

    public final void accept(Object obj) {
        this.f57646a.onNext((l.a) obj);
    }
}
