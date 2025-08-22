package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.camera2.internal.compat.params.c;
import androidx.camera.camera2.internal.compat.workaround.g;
import androidx.camera.camera2.internal.compat.workaround.h;
import androidx.camera.camera2.internal.compat.workaround.v;
import androidx.camera.camera2.internal.k3;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.a2;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

@RequiresApi(21)
final class w3 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final b f3433a;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f3434a;

        /* renamed from: b  reason: collision with root package name */
        private final ScheduledExecutorService f3435b;

        /* renamed from: c  reason: collision with root package name */
        private final Handler f3436c;

        /* renamed from: d  reason: collision with root package name */
        private final f2 f3437d;

        /* renamed from: e  reason: collision with root package name */
        private final a2 f3438e;

        /* renamed from: f  reason: collision with root package name */
        private final a2 f3439f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f3440g;

        a(@NonNull Executor executor, @NonNull ScheduledExecutorService scheduledExecutorService, @NonNull Handler handler, @NonNull f2 f2Var, @NonNull a2 a2Var, @NonNull a2 a2Var2) {
            this.f3434a = executor;
            this.f3435b = scheduledExecutorService;
            this.f3436c = handler;
            this.f3437d = f2Var;
            this.f3438e = a2Var;
            this.f3439f = a2Var2;
            this.f3440g = new h(a2Var, a2Var2).b() || new v(a2Var).i() || new g(a2Var2).d();
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: androidx.camera.camera2.internal.v3} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: androidx.camera.camera2.internal.q3} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: androidx.camera.camera2.internal.v3} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: androidx.camera.camera2.internal.v3} */
        /* access modifiers changed from: package-private */
        /* JADX WARNING: Multi-variable type inference failed */
        @androidx.annotation.NonNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public androidx.camera.camera2.internal.w3 a() {
            /*
                r9 = this;
                androidx.camera.camera2.internal.w3 r0 = new androidx.camera.camera2.internal.w3
                boolean r1 = r9.f3440g
                if (r1 == 0) goto L_0x0019
                androidx.camera.camera2.internal.v3 r1 = new androidx.camera.camera2.internal.v3
                androidx.camera.core.impl.a2 r3 = r9.f3438e
                androidx.camera.core.impl.a2 r4 = r9.f3439f
                androidx.camera.camera2.internal.f2 r5 = r9.f3437d
                java.util.concurrent.Executor r6 = r9.f3434a
                java.util.concurrent.ScheduledExecutorService r7 = r9.f3435b
                android.os.Handler r8 = r9.f3436c
                r2 = r1
                r2.<init>(r3, r4, r5, r6, r7, r8)
                goto L_0x0026
            L_0x0019:
                androidx.camera.camera2.internal.q3 r1 = new androidx.camera.camera2.internal.q3
                androidx.camera.camera2.internal.f2 r2 = r9.f3437d
                java.util.concurrent.Executor r3 = r9.f3434a
                java.util.concurrent.ScheduledExecutorService r4 = r9.f3435b
                android.os.Handler r5 = r9.f3436c
                r1.<init>(r2, r3, r4, r5)
            L_0x0026:
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.w3.a.a():androidx.camera.camera2.internal.w3");
        }
    }

    interface b {
        @NonNull
        Executor a();

        @NonNull
        e3.a<Void> m(@NonNull CameraDevice cameraDevice, @NonNull SessionConfigurationCompat sessionConfigurationCompat, @NonNull List<DeferrableSurface> list);

        @NonNull
        SessionConfigurationCompat n(int i10, @NonNull List<c> list, @NonNull k3.a aVar);

        @NonNull
        e3.a<List<Surface>> o(@NonNull List<DeferrableSurface> list, long j10);

        boolean stop();
    }

    w3(@NonNull b bVar) {
        this.f3433a = bVar;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public SessionConfigurationCompat a(int i10, @NonNull List<c> list, @NonNull k3.a aVar) {
        return this.f3433a.n(i10, list, aVar);
    }

    @NonNull
    public Executor b() {
        return this.f3433a.a();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public e3.a<Void> c(@NonNull CameraDevice cameraDevice, @NonNull SessionConfigurationCompat sessionConfigurationCompat, @NonNull List<DeferrableSurface> list) {
        return this.f3433a.m(cameraDevice, sessionConfigurationCompat, list);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public e3.a<List<Surface>> d(@NonNull List<DeferrableSurface> list, long j10) {
        return this.f3433a.o(list, j10);
    }

    /* access modifiers changed from: package-private */
    public boolean e() {
        return this.f3433a.stop();
    }
}
