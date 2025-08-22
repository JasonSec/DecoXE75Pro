package com.tplink.tmp.business;

import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ short f57785a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ byte[] f57786b;

    public /* synthetic */ a(short s10, byte[] bArr) {
        this.f57785a = s10;
        this.f57786b = bArr;
    }

    public final Object call() {
        return g.j(this.f57785a, this.f57786b);
    }
}
