package androidx.camera.core;

import android.util.Size;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.z0;

public final /* synthetic */ class l0 implements SessionConfig.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageAnalysis f4626a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f4627b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ z0 f4628c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Size f4629d;

    public /* synthetic */ l0(ImageAnalysis imageAnalysis, String str, z0 z0Var, Size size) {
        this.f4626a = imageAnalysis;
        this.f4627b = str;
        this.f4628c = z0Var;
        this.f4629d = size;
    }

    public final void a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        this.f4626a.d0(this.f4627b, this.f4628c, this.f4629d, sessionConfig, sessionError);
    }
}
