package androidx.camera.core.processing;

import androidx.camera.core.SurfaceOutput;
import androidx.core.util.d;

public final /* synthetic */ class i implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f4781a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceOutput f4782b;

    public /* synthetic */ i(k kVar, SurfaceOutput surfaceOutput) {
        this.f4781a = kVar;
        this.f4782b = surfaceOutput;
    }

    public final void accept(Object obj) {
        this.f4781a.p(this.f4782b, (SurfaceOutput.Event) obj);
    }
}
