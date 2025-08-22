package androidx.camera.core;

import androidx.camera.core.impl.SessionConfig;

public final /* synthetic */ class f1 implements SessionConfig.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageCapture f3962a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3963b;

    public /* synthetic */ f1(ImageCapture imageCapture, String str) {
        this.f3962a = imageCapture;
        this.f3963b = str;
    }

    public final void a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        this.f3962a.A0(this.f3963b, sessionConfig, sessionError);
    }
}
