package androidx.camera.core.impl;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.y1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import e3.a;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

@RequiresApi(21)
public final class e0 {

    /* renamed from: f  reason: collision with root package name */
    private static final String f4208f = "CameraRepository";

    /* renamed from: a  reason: collision with root package name */
    private final Object f4209a = new Object();
    @GuardedBy("mCamerasLock")

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, CameraInternal> f4210b = new LinkedHashMap();
    @GuardedBy("mCamerasLock")

    /* renamed from: c  reason: collision with root package name */
    private final Set<CameraInternal> f4211c = new HashSet();
    @GuardedBy("mCamerasLock")

    /* renamed from: d  reason: collision with root package name */
    private a<Void> f4212d;
    @GuardedBy("mCamerasLock")

    /* renamed from: e  reason: collision with root package name */
    private CallbackToFutureAdapter.a<Void> f4213e;

    /* access modifiers changed from: private */
    public /* synthetic */ Object h(CallbackToFutureAdapter.a aVar) throws Exception {
        synchronized (this.f4209a) {
            this.f4213e = aVar;
        }
        return "CameraRepository-deinit";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(CameraInternal cameraInternal) {
        synchronized (this.f4209a) {
            this.f4211c.remove(cameraInternal);
            if (this.f4211c.isEmpty()) {
                r.l(this.f4213e);
                this.f4213e.c(null);
                this.f4213e = null;
                this.f4212d = null;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0015, code lost:
        return r1;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e3.a<java.lang.Void> c() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f4209a
            monitor-enter(r0)
            java.util.Map<java.lang.String, androidx.camera.core.impl.CameraInternal> r1 = r6.f4210b     // Catch:{ all -> 0x005e }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x005e }
            if (r1 == 0) goto L_0x0016
            e3.a<java.lang.Void> r1 = r6.f4212d     // Catch:{ all -> 0x005e }
            if (r1 != 0) goto L_0x0014
            r1 = 0
            e3.a r1 = androidx.camera.core.impl.utils.futures.f.h(r1)     // Catch:{ all -> 0x005e }
        L_0x0014:
            monitor-exit(r0)     // Catch:{ all -> 0x005e }
            return r1
        L_0x0016:
            e3.a<java.lang.Void> r1 = r6.f4212d     // Catch:{ all -> 0x005e }
            if (r1 != 0) goto L_0x0025
            androidx.camera.core.impl.c0 r1 = new androidx.camera.core.impl.c0     // Catch:{ all -> 0x005e }
            r1.<init>(r6)     // Catch:{ all -> 0x005e }
            e3.a r1 = androidx.concurrent.futures.CallbackToFutureAdapter.a(r1)     // Catch:{ all -> 0x005e }
            r6.f4212d = r1     // Catch:{ all -> 0x005e }
        L_0x0025:
            java.util.Set<androidx.camera.core.impl.CameraInternal> r2 = r6.f4211c     // Catch:{ all -> 0x005e }
            java.util.Map<java.lang.String, androidx.camera.core.impl.CameraInternal> r3 = r6.f4210b     // Catch:{ all -> 0x005e }
            java.util.Collection r3 = r3.values()     // Catch:{ all -> 0x005e }
            r2.addAll(r3)     // Catch:{ all -> 0x005e }
            java.util.Map<java.lang.String, androidx.camera.core.impl.CameraInternal> r2 = r6.f4210b     // Catch:{ all -> 0x005e }
            java.util.Collection r2 = r2.values()     // Catch:{ all -> 0x005e }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x005e }
        L_0x003a:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x005e }
            if (r3 == 0) goto L_0x0057
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x005e }
            androidx.camera.core.impl.CameraInternal r3 = (androidx.camera.core.impl.CameraInternal) r3     // Catch:{ all -> 0x005e }
            e3.a r4 = r3.release()     // Catch:{ all -> 0x005e }
            androidx.camera.core.impl.d0 r5 = new androidx.camera.core.impl.d0     // Catch:{ all -> 0x005e }
            r5.<init>(r6, r3)     // Catch:{ all -> 0x005e }
            java.util.concurrent.Executor r3 = androidx.camera.core.impl.utils.executor.a.a()     // Catch:{ all -> 0x005e }
            r4.addListener(r5, r3)     // Catch:{ all -> 0x005e }
            goto L_0x003a
        L_0x0057:
            java.util.Map<java.lang.String, androidx.camera.core.impl.CameraInternal> r2 = r6.f4210b     // Catch:{ all -> 0x005e }
            r2.clear()     // Catch:{ all -> 0x005e }
            monitor-exit(r0)     // Catch:{ all -> 0x005e }
            return r1
        L_0x005e:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x005e }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.e0.c():e3.a");
    }

    @NonNull
    public CameraInternal d(@NonNull String str) {
        CameraInternal cameraInternal;
        synchronized (this.f4209a) {
            cameraInternal = this.f4210b.get(str);
            if (cameraInternal == null) {
                throw new IllegalArgumentException("Invalid camera: " + str);
            }
        }
        return cameraInternal;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Set<String> e() {
        LinkedHashSet linkedHashSet;
        synchronized (this.f4209a) {
            linkedHashSet = new LinkedHashSet(this.f4210b.keySet());
        }
        return linkedHashSet;
    }

    @NonNull
    public LinkedHashSet<CameraInternal> f() {
        LinkedHashSet<CameraInternal> linkedHashSet;
        synchronized (this.f4209a) {
            linkedHashSet = new LinkedHashSet<>(this.f4210b.values());
        }
        return linkedHashSet;
    }

    public void g(@NonNull w wVar) throws InitializationException {
        synchronized (this.f4209a) {
            try {
                for (String next : wVar.c()) {
                    y1.a(f4208f, "Added camera: " + next);
                    this.f4210b.put(next, wVar.b(next));
                }
            } catch (CameraUnavailableException e10) {
                throw new InitializationException((Throwable) e10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
