package androidx.camera.camera2.internal;

import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.o2;

public final /* synthetic */ class m0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Camera2CameraImpl f3278a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3279b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SessionConfig f3280c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ o2 f3281d;

    public /* synthetic */ m0(Camera2CameraImpl camera2CameraImpl, String str, SessionConfig sessionConfig, o2 o2Var) {
        this.f3278a = camera2CameraImpl;
        this.f3279b = str;
        this.f3280c = sessionConfig;
        this.f3281d = o2Var;
    }

    public final void run() {
        this.f3278a.g0(this.f3279b, this.f3280c, this.f3281d);
    }
}
