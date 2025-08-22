package androidx.camera.view;

import androidx.camera.core.CameraInfo;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.List;

public final /* synthetic */ class k implements CallbackToFutureAdapter.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f5288a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraInfo f5289b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f5290c;

    public /* synthetic */ k(l lVar, CameraInfo cameraInfo, List list) {
        this.f5288a = lVar;
        this.f5289b = cameraInfo;
        this.f5290c = list;
    }

    public final Object a(CallbackToFutureAdapter.a aVar) {
        return this.f5288a.i(this.f5289b, this.f5290c, aVar);
    }
}
