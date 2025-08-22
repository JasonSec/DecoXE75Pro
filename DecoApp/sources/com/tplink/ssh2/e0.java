package com.tplink.ssh2;

import com.jcraft.jsch.JSch;
import java.util.concurrent.Callable;

public final /* synthetic */ class e0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k0 f57524a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JSch f57525b;

    public /* synthetic */ e0(k0 k0Var, JSch jSch) {
        this.f57524a = k0Var;
        this.f57525b = jSch;
    }

    public final Object call() {
        return this.f57524a.v(this.f57525b);
    }
}
