package androidx.camera.view;

import androidx.camera.core.SurfaceRequest;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.d;

public final /* synthetic */ class f0 implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.a f5256a;

    public /* synthetic */ f0(CallbackToFutureAdapter.a aVar) {
        this.f5256a = aVar;
    }

    public final void accept(Object obj) {
        this.f5256a.c((SurfaceRequest.Result) obj);
    }
}
