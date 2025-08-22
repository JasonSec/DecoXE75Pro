package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.utils.futures.a;
import java.util.List;

public final /* synthetic */ class e3 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProcessingCaptureSession f3164a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SessionConfig f3165b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f3166c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ w3 f3167d;

    public /* synthetic */ e3(ProcessingCaptureSession processingCaptureSession, SessionConfig sessionConfig, CameraDevice cameraDevice, w3 w3Var) {
        this.f3164a = processingCaptureSession;
        this.f3165b = sessionConfig;
        this.f3166c = cameraDevice;
        this.f3167d = w3Var;
    }

    public final e3.a apply(Object obj) {
        return this.f3164a.q(this.f3165b, this.f3166c, this.f3167d, (List) obj);
    }
}
