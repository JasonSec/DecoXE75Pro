package androidx.camera.camera2.internal;

import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.o2;

public final /* synthetic */ class p0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Camera2CameraImpl f3334a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3335b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SessionConfig f3336c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ o2 f3337d;

    public /* synthetic */ p0(Camera2CameraImpl camera2CameraImpl, String str, SessionConfig sessionConfig, o2 o2Var) {
        this.f3334a = camera2CameraImpl;
        this.f3335b = str;
        this.f3336c = sessionConfig;
        this.f3337d = o2Var;
    }

    public final void run() {
        this.f3334a.j0(this.f3335b, this.f3336c, this.f3337d);
    }
}
