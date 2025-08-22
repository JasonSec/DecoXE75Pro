package androidx.camera.camera2.internal.compat.workaround;

import android.annotation.SuppressLint;
import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.internal.compat.quirk.l;
import androidx.camera.camera2.internal.compat.quirk.u;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;

@RequiresApi(21)
@OptIn(markerClass = {ExperimentalCamera2Interop.class})
public class j {
    @SuppressLint({"NewApi"})
    public void a(int i10, @NonNull b.a aVar) {
        CaptureRequest.Key key;
        Boolean bool;
        if (((u) l.a(u.class)) != null) {
            if (i10 == 0) {
                key = CaptureRequest.CONTROL_ENABLE_ZSL;
                bool = Boolean.TRUE;
            } else if (i10 == 1) {
                key = CaptureRequest.CONTROL_ENABLE_ZSL;
                bool = Boolean.FALSE;
            } else {
                return;
            }
            aVar.h(key, bool);
        }
    }
}
