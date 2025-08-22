package com.tplink.tmp.business.v2;

import com.tplink.tmp.business.v2.o;
import java.util.concurrent.Callable;

public final /* synthetic */ class p implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o.b f57828a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ short f57829b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ byte[] f57830c;

    public /* synthetic */ p(o.b bVar, short s10, byte[] bArr) {
        this.f57828a = bVar;
        this.f57829b = s10;
        this.f57830c = bArr;
    }

    public final Object call() {
        return this.f57828a.l(this.f57829b, this.f57830c);
    }
}
