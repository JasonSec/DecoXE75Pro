package androidx.camera.extensions.internal;

import android.hardware.camera2.CaptureRequest;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.l0;
import androidx.camera.extensions.impl.CaptureStageImpl;

@RequiresApi(21)
public final class b implements l0 {

    /* renamed from: a  reason: collision with root package name */
    private final j0 f5006a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5007b;

    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public b(@NonNull CaptureStageImpl captureStageImpl) {
        this.f5007b = captureStageImpl.getId();
        b.a aVar = new b.a();
        for (Pair pair : captureStageImpl.getParameters()) {
            aVar.h((CaptureRequest.Key) pair.first, pair.second);
        }
        j0.a aVar2 = new j0.a();
        aVar2.e(aVar.c());
        this.f5006a = aVar2.h();
    }

    @NonNull
    public j0 a() {
        return this.f5006a;
    }

    public int getId() {
        return this.f5007b;
    }
}
