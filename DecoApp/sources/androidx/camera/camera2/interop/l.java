package androidx.camera.camera2.interop;

import androidx.camera.camera2.interop.m;
import androidx.camera.core.impl.Config;

public final /* synthetic */ class l implements Config.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m.a f3585a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Config f3586b;

    public /* synthetic */ l(m.a aVar, Config config) {
        this.f3585a = aVar;
        this.f3586b = config;
    }

    public final boolean a(Config.a aVar) {
        return this.f3585a.e().q(aVar, this.f3586b.j(aVar), this.f3586b.c(aVar));
    }
}
