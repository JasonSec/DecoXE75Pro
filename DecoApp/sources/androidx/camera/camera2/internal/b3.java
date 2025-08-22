package androidx.camera.camera2.internal;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.camera2.internal.compat.workaround.q;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.utils.futures.c;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.y1;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@RequiresApi(21)
class b3 {

    /* renamed from: e  reason: collision with root package name */
    private static final String f2923e = "MeteringRepeating";

    /* renamed from: a  reason: collision with root package name */
    private DeferrableSurface f2924a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final SessionConfig f2925b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final b f2926c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final q f2927d = new q();

    class a implements c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Surface f2928a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SurfaceTexture f2929b;

        a(Surface surface, SurfaceTexture surfaceTexture) {
            this.f2928a = surface;
            this.f2929b = surfaceTexture;
        }

        public void a(@NonNull Throwable th2) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th2);
        }

        /* renamed from: b */
        public void onSuccess(@Nullable Void voidR) {
            this.f2928a.release();
            this.f2929b.release();
        }
    }

    private static class b implements o2<UseCase> {
        @NonNull
        private final Config E;

        b() {
            r1 k02 = r1.k0();
            k02.t(o2.f4323t, new o1());
            this.E = k02;
        }

        @NonNull
        public Config b() {
            return this.E;
        }
    }

    b3(@NonNull b0 b0Var, @NonNull h2 h2Var) {
        b bVar = new b();
        this.f2926c = bVar;
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        Size d10 = d(b0Var, h2Var);
        y1.a(f2923e, "MeteringSession SurfaceTexture size: " + d10);
        surfaceTexture.setDefaultBufferSize(d10.getWidth(), d10.getHeight());
        Surface surface = new Surface(surfaceTexture);
        SessionConfig.b q10 = SessionConfig.b.q(bVar);
        q10.w(1);
        g1 g1Var = new g1(surface);
        this.f2924a = g1Var;
        f.b(g1Var.i(), new a(surface, surfaceTexture), androidx.camera.core.impl.utils.executor.a.a());
        q10.m(this.f2924a);
        this.f2925b = q10.o();
    }

    @NonNull
    private Size d(@NonNull b0 b0Var, @NonNull h2 h2Var) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) b0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            y1.c(f2923e, "Can not retrieve SCALER_STREAM_CONFIGURATION_MAP.");
            return new Size(0, 0);
        }
        Size[] outputSizes = streamConfigurationMap.getOutputSizes(34);
        if (outputSizes == null) {
            y1.c(f2923e, "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] a10 = this.f2927d.a(outputSizes);
        List asList = Arrays.asList(a10);
        Collections.sort(asList, new a3());
        Size d10 = h2Var.d();
        long min = Math.min(((long) d10.getWidth()) * ((long) d10.getHeight()), 307200);
        int length = a10.length;
        Size size = null;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Size size2 = a10[i10];
            int i11 = ((((long) size2.getWidth()) * ((long) size2.getHeight())) > min ? 1 : ((((long) size2.getWidth()) * ((long) size2.getHeight())) == min ? 0 : -1));
            if (i11 == 0) {
                return size2;
            }
            if (i11 <= 0) {
                i10++;
                size = size2;
            } else if (size != null) {
                return size;
            }
        }
        return (Size) asList.get(0);
    }

    /* access modifiers changed from: package-private */
    public void b() {
        y1.a(f2923e, "MeteringRepeating clear!");
        DeferrableSurface deferrableSurface = this.f2924a;
        if (deferrableSurface != null) {
            deferrableSurface.c();
        }
        this.f2924a = null;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String c() {
        return f2923e;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public SessionConfig e() {
        return this.f2925b;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public o2<?> f() {
        return this.f2926c;
    }
}
