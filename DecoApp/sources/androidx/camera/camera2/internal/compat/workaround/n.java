package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.internal.compat.quirk.a0;
import androidx.camera.camera2.internal.compat.quirk.l;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.core.impl.SessionConfig;

@RequiresApi(21)
public class n {
    private n() {
    }

    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public static void a(@NonNull SessionConfig.b bVar) {
        if (((a0) l.a(a0.class)) != null) {
            b.a aVar = new b.a();
            aVar.h(CaptureRequest.TONEMAP_MODE, 2);
            bVar.h(aVar.c());
        }
    }
}
