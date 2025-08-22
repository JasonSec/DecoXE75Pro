package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.core.util.r;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

@RequiresApi(21)
public interface b0 extends CameraInfo {
    /* access modifiers changed from: private */
    /* synthetic */ List e(List list) {
        String b10 = b();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CameraInfo cameraInfo = (CameraInfo) it2.next();
            r.a(cameraInfo instanceof b0);
            if (((b0) cameraInfo).b().equals(b10)) {
                return Collections.singletonList(cameraInfo);
            }
        }
        throw new IllegalStateException("Unable to find camera with id " + b10 + " from list of available cameras.");
    }

    @NonNull
    CameraSelector a() {
        return new CameraSelector.a().a(new a0(this)).b();
    }

    @NonNull
    String b();

    void c(@NonNull Executor executor, @NonNull o oVar);

    @Nullable
    Integer d();

    @NonNull
    m j();

    @NonNull
    a2 k();

    void l(@NonNull o oVar);

    @NonNull
    Timebase p();
}
