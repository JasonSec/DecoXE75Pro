package androidx.camera.core;

import android.content.Context;
import androidx.concurrent.futures.CallbackToFutureAdapter;

public final /* synthetic */ class v implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CameraX f4920a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f4921b;

    public /* synthetic */ v(CameraX cameraX, Context context) {
        this.f4920a = cameraX;
        this.f4921b = context;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f4920a.s(this.f4921b, aVar);
    }
}
