package com.tplink.ssh2;

import com.jcraft.jsch.Session;
import ol.o;

public final /* synthetic */ class d0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k0 f57519a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Session f57520b;

    public /* synthetic */ d0(k0 k0Var, Session session) {
        this.f57519a = k0Var;
        this.f57520b = session;
    }

    public final Object apply(Object obj) {
        return this.f57519a.u(this.f57520b, (o) obj);
    }
}
