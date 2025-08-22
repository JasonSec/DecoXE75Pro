package com.tplink.ssh2;

import com.jcraft.jsch.Session;
import java.util.concurrent.Callable;

public final /* synthetic */ class j0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k0 f57537a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Session f57538b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f57539c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f57540d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f57541e;

    public /* synthetic */ j0(k0 k0Var, Session session, int i10, String str, int i11) {
        this.f57537a = k0Var;
        this.f57538b = session;
        this.f57539c = i10;
        this.f57540d = str;
        this.f57541e = i11;
    }

    public final Object call() {
        return this.f57537a.z(this.f57538b, this.f57539c, this.f57540d, this.f57541e);
    }
}
