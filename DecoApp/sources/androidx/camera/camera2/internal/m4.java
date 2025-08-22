package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.core.b2;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.utils.i;
import androidx.camera.core.internal.utils.f;
import androidx.camera.core.q1;
import androidx.camera.core.x2;
import androidx.camera.core.y1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

@RequiresApi(23)
final class m4 implements i4 {

    /* renamed from: k  reason: collision with root package name */
    private static final String f3290k = "ZslControlImpl";
    @VisibleForTesting

    /* renamed from: l  reason: collision with root package name */
    static final int f3291l = 3;
    @VisibleForTesting

    /* renamed from: m  reason: collision with root package name */
    static final int f3292m = 9;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<Integer, Size> f3293a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final b0 f3294b;
    @VisibleForTesting
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final f f3295c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3296d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f3297e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f3298f = false;

    /* renamed from: g  reason: collision with root package name */
    x2 f3299g;

    /* renamed from: h  reason: collision with root package name */
    private o f3300h;

    /* renamed from: i  reason: collision with root package name */
    private DeferrableSurface f3301i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    ImageWriter f3302j;

    class a extends CameraCaptureSession.StateCallback {
        a() {
        }

        public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                m4.this.f3302j = androidx.camera.core.internal.compat.a.c(inputSurface, 1);
            }
        }
    }

    m4(@NonNull b0 b0Var) {
        this.f3294b = b0Var;
        this.f3298f = o4.a(b0Var, 4);
        this.f3293a = k(b0Var);
        this.f3295c = new f(3, new l4());
    }

    private void j() {
        f fVar = this.f3295c;
        while (!fVar.isEmpty()) {
            ((q1) fVar.b()).close();
        }
        DeferrableSurface deferrableSurface = this.f3301i;
        if (deferrableSurface != null) {
            x2 x2Var = this.f3299g;
            if (x2Var != null) {
                deferrableSurface.i().addListener(new k4(x2Var), androidx.camera.core.impl.utils.executor.a.e());
                this.f3299g = null;
            }
            deferrableSurface.c();
            this.f3301i = null;
        }
        ImageWriter imageWriter = this.f3302j;
        if (imageWriter != null) {
            imageWriter.close();
            this.f3302j = null;
        }
    }

    @NonNull
    private Map<Integer, Size> k(@NonNull b0 b0Var) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) b0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap();
        for (int i10 : streamConfigurationMap.getInputFormats()) {
            Size[] inputSizes = streamConfigurationMap.getInputSizes(i10);
            if (inputSizes != null) {
                Arrays.sort(inputSizes, new i(true));
                hashMap.put(Integer.valueOf(i10), inputSizes[0]);
            }
        }
        return hashMap;
    }

    private boolean l(@NonNull b0 b0Var, int i10) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) b0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(i10)) == null) {
            return false;
        }
        for (int i11 : validOutputFormatsForInput) {
            if (i11 == 256) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(f1 f1Var) {
        try {
            q1 b10 = f1Var.b();
            if (b10 != null) {
                this.f3295c.c(b10);
            }
        } catch (IllegalStateException e10) {
            y1.c(f3290k, "Failed to acquire latest image IllegalStateException = " + e10.getMessage());
        }
    }

    public void a(boolean z10) {
        this.f3296d = z10;
    }

    public void b(@NonNull SessionConfig.b bVar) {
        j();
        if (!this.f3296d && this.f3298f && !this.f3293a.isEmpty() && this.f3293a.containsKey(34) && l(this.f3294b, 34)) {
            Size size = this.f3293a.get(34);
            b2 b2Var = new b2(size.getWidth(), size.getHeight(), 34, 9);
            this.f3300h = b2Var.n();
            this.f3299g = new x2(b2Var);
            b2Var.g(new j4(this), androidx.camera.core.impl.utils.executor.a.c());
            g1 g1Var = new g1(this.f3299g.c(), new Size(this.f3299g.getWidth(), this.f3299g.getHeight()), 34);
            this.f3301i = g1Var;
            x2 x2Var = this.f3299g;
            e3.a<Void> i10 = g1Var.i();
            Objects.requireNonNull(x2Var);
            i10.addListener(new k4(x2Var), androidx.camera.core.impl.utils.executor.a.e());
            bVar.m(this.f3301i);
            bVar.e(this.f3300h);
            bVar.l(new a());
            bVar.v(new InputConfiguration(this.f3299g.getWidth(), this.f3299g.getHeight(), this.f3299g.d()));
        }
    }

    public boolean c() {
        return this.f3296d;
    }

    public void d(boolean z10) {
        this.f3297e = z10;
    }

    @Nullable
    public q1 e() {
        try {
            return (q1) this.f3295c.b();
        } catch (NoSuchElementException unused) {
            y1.c(f3290k, "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    public boolean f(@NonNull q1 q1Var) {
        Image v32 = q1Var.v3();
        ImageWriter imageWriter = this.f3302j;
        if (!(imageWriter == null || v32 == null)) {
            try {
                androidx.camera.core.internal.compat.a.e(imageWriter, v32);
                return true;
            } catch (IllegalStateException e10) {
                y1.c(f3290k, "enqueueImageToImageWriter throws IllegalStateException = " + e10.getMessage());
            }
        }
        return false;
    }

    public boolean g() {
        return this.f3297e;
    }
}
