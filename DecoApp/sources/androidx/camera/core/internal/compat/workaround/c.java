package androidx.camera.core.internal.compat.workaround;

import android.media.MediaCodec;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.VideoCapture;
import androidx.camera.core.i2;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.internal.compat.quirk.a;
import androidx.camera.core.internal.compat.quirk.f;
import java.util.Collections;
import java.util.List;

@RequiresApi(21)
public class c {

    /* renamed from: b  reason: collision with root package name */
    private static final int f4571b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static final int f4572c = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final int f4573d = 2;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f4574a;

    public c() {
        this.f4574a = a.a(f.class) != null;
    }

    private int b(@NonNull DeferrableSurface deferrableSurface) {
        if (deferrableSurface.e() == MediaCodec.class || deferrableSurface.e() == VideoCapture.class) {
            return 2;
        }
        return deferrableSurface.e() == i2.class ? 0 : 1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int c(SessionConfig.e eVar, SessionConfig.e eVar2) {
        return b(eVar.d()) - b(eVar2.d());
    }

    public void d(@NonNull List<SessionConfig.e> list) {
        if (this.f4574a) {
            Collections.sort(list, new b(this));
        }
    }
}
