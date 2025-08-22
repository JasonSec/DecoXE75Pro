package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.camera2.internal.compat.quirk.e0;
import androidx.camera.camera2.internal.compat.quirk.l;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.j0;
import java.util.List;

@RequiresApi(21)
public class r {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f3126a;

    public r() {
        this.f3126a = l.a(e0.class) != null;
    }

    @NonNull
    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public j0 a(@NonNull j0 j0Var) {
        j0.a aVar = new j0.a();
        aVar.u(j0Var.g());
        for (DeferrableSurface f10 : j0Var.e()) {
            aVar.f(f10);
        }
        aVar.e(j0Var.d());
        b.a aVar2 = new b.a();
        aVar2.h(CaptureRequest.FLASH_MODE, 0);
        aVar.e(aVar2.c());
        return aVar.h();
    }

    public boolean b(@NonNull List<CaptureRequest> list, boolean z10) {
        if (!this.f3126a || !z10) {
            return false;
        }
        for (CaptureRequest captureRequest : list) {
            Integer num = (Integer) captureRequest.get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }
}
