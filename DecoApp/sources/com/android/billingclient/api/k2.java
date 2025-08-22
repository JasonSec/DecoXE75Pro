package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzu;
import java.util.concurrent.Callable;

final class k2 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f18287a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ n f18288b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ f f18289c;

    k2(f fVar, String str, n nVar) {
        this.f18289c = fVar;
        this.f18287a = str;
        this.f18288b = nVar;
    }

    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        d1 G = f.G(this.f18289c, this.f18287a, 9);
        if (G.b() != null) {
            this.f18288b.b(G.a(), G.b());
            return null;
        }
        this.f18288b.b(G.a(), zzu.zzk());
        return null;
    }
}
