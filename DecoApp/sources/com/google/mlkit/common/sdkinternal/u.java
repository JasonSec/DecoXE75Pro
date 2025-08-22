package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.internal.mlkit_common.zzpr;

public final /* synthetic */ class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f26501a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f26502b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ zzpr f26503c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Runnable f26504d;

    public /* synthetic */ u(b bVar, int i10, zzpr zzpr, Runnable runnable) {
        this.f26501a = bVar;
        this.f26502b = i10;
        this.f26503c = zzpr;
        this.f26504d = runnable;
    }

    public final void run() {
        this.f26501a.a(this.f26502b, this.f26503c, this.f26504d);
    }
}
