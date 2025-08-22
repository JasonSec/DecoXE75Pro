package androidx.camera.camera2.internal;

import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.o2;

public final /* synthetic */ class h0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Camera2CameraImpl f3210a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3211b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SessionConfig f3212c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ o2 f3213d;

    public /* synthetic */ h0(Camera2CameraImpl camera2CameraImpl, String str, SessionConfig sessionConfig, o2 o2Var) {
        this.f3210a = camera2CameraImpl;
        this.f3211b = str;
        this.f3212c = sessionConfig;
        this.f3213d = o2Var;
    }

    public final void run() {
        this.f3210a.i0(this.f3211b, this.f3212c, this.f3213d);
    }
}
