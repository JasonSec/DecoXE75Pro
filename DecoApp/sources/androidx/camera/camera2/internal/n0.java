package androidx.camera.camera2.internal;

import androidx.camera.core.impl.SessionConfig;

public final /* synthetic */ class n0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SessionConfig.c f3304a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SessionConfig f3305b;

    public /* synthetic */ n0(SessionConfig.c cVar, SessionConfig sessionConfig) {
        this.f3304a = cVar;
        this.f3305b = sessionConfig;
    }

    public final void run() {
        this.f3304a.a(this.f3305b, SessionConfig.SessionError.SESSION_ERROR_SURFACE_NEEDS_RESET);
    }
}
