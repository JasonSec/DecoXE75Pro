package androidx.camera.core;

import android.util.Size;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.a1;

public final /* synthetic */ class d1 implements SessionConfig.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageCapture f3926a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3927b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a1 f3928c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Size f3929d;

    public /* synthetic */ d1(ImageCapture imageCapture, String str, a1 a1Var, Size size) {
        this.f3926a = imageCapture;
        this.f3927b = str;
        this.f3928c = a1Var;
        this.f3929d = size;
    }

    public final void a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        this.f3926a.z0(this.f3927b, this.f3928c, this.f3929d, sessionConfig, sessionError);
    }
}
