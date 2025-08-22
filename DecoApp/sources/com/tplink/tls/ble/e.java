package com.tplink.tls.ble;

import io.netty.util.internal.ObjectUtil;

public class e {

    /* renamed from: b  reason: collision with root package name */
    public static final e f57685b = new e();

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f57686a;

    private e() {
        this.f57686a = null;
    }

    public e(Throwable th2) {
        this.f57686a = (Throwable) ObjectUtil.checkNotNull(th2, "cause");
    }

    public final Throwable a() {
        return this.f57686a;
    }

    public final boolean b() {
        return this.f57686a == null;
    }
}
