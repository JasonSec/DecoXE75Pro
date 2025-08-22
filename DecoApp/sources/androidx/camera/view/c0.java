package androidx.camera.view;

import android.view.Surface;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class c0 implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i0 f5246a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Surface f5247b;

    public /* synthetic */ c0(i0 i0Var, Surface surface) {
        this.f5246a = i0Var;
        this.f5247b = surface;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f5246a.q(this.f5247b, aVar);
    }
}
