package androidx.camera.core.processing;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.impl.utils.futures.a;

public final /* synthetic */ class y implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f4850a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceOutput.GlTransformOptions f4851b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Size f4852c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Rect f4853d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4854e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f4855f;

    public /* synthetic */ y(z zVar, SurfaceOutput.GlTransformOptions glTransformOptions, Size size, Rect rect, int i10, boolean z10) {
        this.f4850a = zVar;
        this.f4851b = glTransformOptions;
        this.f4852c = size;
        this.f4853d = rect;
        this.f4854e = i10;
        this.f4855f = z10;
    }

    public final e3.a apply(Object obj) {
        return this.f4850a.G(this.f4851b, this.f4852c, this.f4853d, this.f4854e, this.f4855f, (Surface) obj);
    }
}
