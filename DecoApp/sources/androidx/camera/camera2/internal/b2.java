package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.utils.futures.a;
import java.util.List;

public final /* synthetic */ class b2 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CaptureSession f2920a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SessionConfig f2921b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f2922c;

    public /* synthetic */ b2(CaptureSession captureSession, SessionConfig sessionConfig, CameraDevice cameraDevice) {
        this.f2920a = captureSession;
        this.f2921b = sessionConfig;
        this.f2922c = cameraDevice;
    }

    public final e3.a apply(Object obj) {
        return this.f2920a.u(this.f2921b, this.f2922c, (List) obj);
    }
}
