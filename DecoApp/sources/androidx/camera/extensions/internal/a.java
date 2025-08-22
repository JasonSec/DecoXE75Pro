package androidx.camera.extensions.internal;

import android.util.Size;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.k0;
import androidx.camera.extensions.impl.CaptureProcessorImpl;

@RequiresApi(21)
public final class a implements k0, n {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CaptureProcessorImpl f4999a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private volatile Surface f5000b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f5001c;

    /* renamed from: d  reason: collision with root package name */
    private volatile Size f5002d;

    /* renamed from: e  reason: collision with root package name */
    private final Object f5003e = new Object();
    @GuardedBy("mLock")

    /* renamed from: f  reason: collision with root package name */
    private boolean f5004f = false;

    /* renamed from: g  reason: collision with root package name */
    private h f5005g = new h();

    public a(@NonNull CaptureProcessorImpl captureProcessorImpl) {
        this.f4999a = captureProcessorImpl;
    }

    public void a(@NonNull Surface surface, int i10) {
        this.f5000b = surface;
        this.f5001c = i10;
    }

    public void c(@NonNull Size size) {
        this.f5002d = size;
    }

    public void close() {
        this.f5005g.b();
        this.f5000b = null;
        this.f5002d = null;
    }

    /* JADX INFO: finally extract failed */
    public void d() {
        if (this.f5005g.c()) {
            try {
                this.f4999a.onOutputSurface(this.f5000b, this.f5001c);
                this.f4999a.onImageFormatUpdate(this.f5001c);
                this.f4999a.onResolutionUpdate(this.f5002d);
                this.f5005g.a();
                synchronized (this.f5003e) {
                    this.f5004f = true;
                }
            } catch (Throwable th2) {
                this.f5005g.a();
                throw th2;
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:29|30|31|32|33) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x005f */
    @androidx.camera.core.ExperimentalGetImage
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(@androidx.annotation.NonNull androidx.camera.core.impl.e1 r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f5003e
            monitor-enter(r0)
            boolean r1 = r8.f5004f     // Catch:{ all -> 0x007e }
            if (r1 != 0) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x007e }
            return
        L_0x0009:
            java.util.List r1 = r9.a()     // Catch:{ all -> 0x007e }
            java.util.HashMap r2 = new java.util.HashMap     // Catch:{ all -> 0x007e }
            r2.<init>()     // Catch:{ all -> 0x007e }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x007e }
        L_0x0016:
            boolean r3 = r1.hasNext()     // Catch:{ all -> 0x007e }
            if (r3 == 0) goto L_0x0061
            java.lang.Object r3 = r1.next()     // Catch:{ all -> 0x007e }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x007e }
            int r4 = r3.intValue()     // Catch:{ all -> 0x007e }
            e3.a r4 = r9.b(r4)     // Catch:{ all -> 0x007e }
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x005f }
            r6 = 5
            java.lang.Object r4 = r4.get(r6, r5)     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x005f }
            androidx.camera.core.q1 r4 = (androidx.camera.core.q1) r4     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x005f }
            android.media.Image r5 = r4.v3()     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x005f }
            if (r5 != 0) goto L_0x003c
            monitor-exit(r0)     // Catch:{ all -> 0x007e }
            return
        L_0x003c:
            androidx.camera.core.m1 r5 = r4.e3()     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x005f }
            androidx.camera.core.impl.q r5 = androidx.camera.core.impl.r.a(r5)     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x005f }
            if (r5 != 0) goto L_0x0048
            monitor-exit(r0)     // Catch:{ all -> 0x007e }
            return
        L_0x0048:
            android.hardware.camera2.CaptureResult r5 = androidx.camera.camera2.impl.a.b(r5)     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x005f }
            if (r5 != 0) goto L_0x0050
            monitor-exit(r0)     // Catch:{ all -> 0x007e }
            return
        L_0x0050:
            android.hardware.camera2.TotalCaptureResult r5 = (android.hardware.camera2.TotalCaptureResult) r5     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x005f }
            android.util.Pair r6 = new android.util.Pair     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x005f }
            android.media.Image r4 = r4.v3()     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x005f }
            r6.<init>(r4, r5)     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x005f }
            r2.put(r3, r6)     // Catch:{ InterruptedException | ExecutionException | TimeoutException -> 0x005f }
            goto L_0x0016
        L_0x005f:
            monitor-exit(r0)     // Catch:{ all -> 0x007e }
            return
        L_0x0061:
            androidx.camera.extensions.internal.h r9 = r8.f5005g     // Catch:{ all -> 0x007e }
            boolean r9 = r9.c()     // Catch:{ all -> 0x007e }
            if (r9 != 0) goto L_0x006b
            monitor-exit(r0)     // Catch:{ all -> 0x007e }
            return
        L_0x006b:
            androidx.camera.extensions.impl.CaptureProcessorImpl r9 = r8.f4999a     // Catch:{ all -> 0x0077 }
            r9.process(r2)     // Catch:{ all -> 0x0077 }
            androidx.camera.extensions.internal.h r9 = r8.f5005g     // Catch:{ all -> 0x007e }
            r9.a()     // Catch:{ all -> 0x007e }
            monitor-exit(r0)     // Catch:{ all -> 0x007e }
            return
        L_0x0077:
            r9 = move-exception
            androidx.camera.extensions.internal.h r1 = r8.f5005g     // Catch:{ all -> 0x007e }
            r1.a()     // Catch:{ all -> 0x007e }
            throw r9     // Catch:{ all -> 0x007e }
        L_0x007e:
            r9 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x007e }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.extensions.internal.a.e(androidx.camera.core.impl.e1):void");
    }

    public void f() {
        synchronized (this.f5003e) {
            this.f5004f = false;
        }
    }
}
