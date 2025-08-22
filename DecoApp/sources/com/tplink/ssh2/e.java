package com.tplink.ssh2;

import java.util.concurrent.Callable;

public final /* synthetic */ class e implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f57521a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f57522b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f57523c;

    public /* synthetic */ e(k kVar, String str, String str2) {
        this.f57521a = kVar;
        this.f57522b = str;
        this.f57523c = str2;
    }

    public final Object call() {
        return this.f57521a.p(this.f57522b, this.f57523c);
    }
}
