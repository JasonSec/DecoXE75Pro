package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.impl.b;
import androidx.camera.core.impl.a2;

@RequiresApi(21)
public class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Range<Integer> f3105a;

    public a(@NonNull a2 a2Var) {
        androidx.camera.camera2.internal.compat.quirk.a aVar = (androidx.camera.camera2.internal.compat.quirk.a) a2Var.b(androidx.camera.camera2.internal.compat.quirk.a.class);
        this.f3105a = aVar == null ? null : aVar.b();
    }

    public void a(@NonNull b.a aVar) {
        Range<Integer> range = this.f3105a;
        if (range != null) {
            aVar.h(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
        }
    }
}
