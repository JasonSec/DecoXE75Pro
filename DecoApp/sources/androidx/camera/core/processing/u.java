package androidx.camera.core.processing;

import android.util.Size;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class u implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f4845a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Size f4846b;

    public /* synthetic */ u(z zVar, Size size) {
        this.f4845a = zVar;
        this.f4846b = size;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f4845a.H(this.f4846b, aVar);
    }
}
