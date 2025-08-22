package androidx.core.location;

import androidx.core.location.v;
import java.util.concurrent.Executor;

public final /* synthetic */ class k0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.i f9080a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f9081b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ GnssStatusCompat f9082c;

    public /* synthetic */ k0(v.i iVar, Executor executor, GnssStatusCompat gnssStatusCompat) {
        this.f9080a = iVar;
        this.f9081b = executor;
        this.f9082c = gnssStatusCompat;
    }

    public final void run() {
        this.f9080a.h(this.f9081b, this.f9082c);
    }
}
