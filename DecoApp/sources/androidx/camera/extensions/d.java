package androidx.camera.extensions;

import android.content.Context;
import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.x0;
import androidx.camera.core.impl.y0;
import androidx.camera.core.p;
import androidx.camera.core.q;
import androidx.camera.extensions.b;
import androidx.camera.extensions.internal.e;
import androidx.camera.extensions.internal.g;
import androidx.camera.extensions.internal.i;
import androidx.camera.extensions.internal.j;
import androidx.camera.extensions.internal.m;
import androidx.camera.extensions.internal.o;
import java.util.Iterator;
import java.util.List;

@RequiresApi(21)
final class d {

    /* renamed from: b  reason: collision with root package name */
    private static final String f4993b = ":camera:camera-extensions-";

    /* renamed from: a  reason: collision with root package name */
    private final q f4994a;

    d(@NonNull q qVar) {
        this.f4994a = qVar;
    }

    private static String c(int i10) {
        if (i10 == 0) {
            return ":camera:camera-extensions-EXTENSION_MODE_NONE";
        }
        if (i10 == 1) {
            return ":camera:camera-extensions-EXTENSION_MODE_BOKEH";
        }
        if (i10 == 2) {
            return ":camera:camera-extensions-EXTENSION_MODE_HDR";
        }
        if (i10 == 3) {
            return ":camera:camera-extensions-EXTENSION_MODE_NIGHT";
        }
        if (i10 == 4) {
            return ":camera:camera-extensions-EXTENSION_MODE_FACE_RETOUCH";
        }
        if (i10 == 5) {
            return ":camera:camera-extensions-EXTENSION_MODE_AUTO";
        }
        throw new IllegalArgumentException("Invalid extension mode!");
    }

    private static p e(int i10) {
        return new a(c(i10), f(i10));
    }

    @NonNull
    private static m f(int i10) {
        return h() ? new e(i10) : new g(i10);
    }

    private static void g(int i10) {
        y0 a10 = y0.a(c(i10));
        if (x0.b(a10) == t.f4341a) {
            x0.a(a10, new c(i10, a10));
        }
    }

    private static boolean h() {
        if (i.b().compareTo(o.f5069c) < 0) {
            return false;
        }
        return i.d();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CameraConfig j(int i10, y0 y0Var, CameraInfo cameraInfo, Context context) {
        m f10 = f(i10);
        f10.g(cameraInfo);
        b.a j10 = new b.a().h(i10).b(new j(i10, f10, context)).c(y0Var).a(true).e(1);
        d2 c10 = f10.c(context);
        if (c10 != null) {
            j10.d(c10);
        }
        return j10.f();
    }

    /* access modifiers changed from: package-private */
    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    @Nullable
    public Range<Long> b(@NonNull CameraSelector cameraSelector, int i10, @Nullable Size size) {
        List<CameraInfo> b10 = CameraSelector.a.c(cameraSelector).a(e(i10)).b().b(this.f4994a.d());
        if (!b10.isEmpty()) {
            CameraInfo cameraInfo = b10.get(0);
            if (i.b().compareTo(o.f5069c) < 0) {
                return null;
            }
            try {
                m f10 = f(i10);
                f10.g(cameraInfo);
                return f10.d(size);
            } catch (NoSuchMethodError unused) {
                return null;
            }
        } else {
            throw new IllegalArgumentException("No cameras found for given CameraSelector");
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public CameraSelector d(@NonNull CameraSelector cameraSelector, int i10) {
        if (i(cameraSelector, i10)) {
            Iterator<p> it2 = cameraSelector.c().iterator();
            while (it2.hasNext()) {
                if (it2.next() instanceof a) {
                    throw new IllegalArgumentException("An extension is already applied to the base CameraSelector.");
                }
            }
            g(i10);
            CameraSelector.a c10 = CameraSelector.a.c(cameraSelector);
            c10.a(e(i10));
            return c10.b();
        }
        throw new IllegalArgumentException("No camera can be found to support the specified extensions mode! isExtensionAvailable should be checked first before calling getExtensionEnabledCameraSelector.");
    }

    /* access modifiers changed from: package-private */
    public boolean i(@NonNull CameraSelector cameraSelector, int i10) {
        CameraSelector.a c10 = CameraSelector.a.c(cameraSelector);
        c10.a(e(i10));
        return !c10.b().b(this.f4994a.d()).isEmpty();
    }
}
