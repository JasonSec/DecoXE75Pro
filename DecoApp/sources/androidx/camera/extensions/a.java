package androidx.camera.extensions;

import androidx.annotation.NonNull;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.camera2.interop.j;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.y0;
import androidx.camera.core.p;
import androidx.camera.extensions.internal.m;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
final class a implements p {

    /* renamed from: b  reason: collision with root package name */
    private final y0 f4988b;

    /* renamed from: c  reason: collision with root package name */
    private final m f4989c;

    a(@NonNull String str, @NonNull m mVar) {
        this.f4988b = y0.a(str);
        this.f4989c = mVar;
    }

    @NonNull
    public y0 a() {
        return this.f4988b;
    }

    @NonNull
    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public List<CameraInfo> b(@NonNull List<CameraInfo> list) {
        ArrayList arrayList = new ArrayList();
        for (CameraInfo next : list) {
            r.b(next instanceof b0, "The camera info doesn't contain internal implementation.");
            if (this.f4989c.e(j.b(next).e(), j.b(next).d())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
