package androidx.camera.core.impl;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.m;
import androidx.camera.core.y1;
import androidx.core.util.r;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

@RequiresApi(21)
public final class g0 {

    /* renamed from: f  reason: collision with root package name */
    private static final String f4223f = "CameraStateRegistry";

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f4224a = new StringBuilder();

    /* renamed from: b  reason: collision with root package name */
    private final Object f4225b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final int f4226c;
    @GuardedBy("mLock")

    /* renamed from: d  reason: collision with root package name */
    private final Map<m, a> f4227d = new HashMap();
    @GuardedBy("mLock")

    /* renamed from: e  reason: collision with root package name */
    private int f4228e;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private CameraInternal.State f4229a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f4230b;

        /* renamed from: c  reason: collision with root package name */
        private final b f4231c;

        a(@Nullable CameraInternal.State state, @NonNull Executor executor, @NonNull b bVar) {
            this.f4229a = state;
            this.f4230b = executor;
            this.f4231c = bVar;
        }

        /* access modifiers changed from: package-private */
        public CameraInternal.State a() {
            return this.f4229a;
        }

        /* access modifiers changed from: package-private */
        public void b() {
            try {
                Executor executor = this.f4230b;
                b bVar = this.f4231c;
                Objects.requireNonNull(bVar);
                executor.execute(new f0(bVar));
            } catch (RejectedExecutionException e10) {
                y1.d(g0.f4223f, "Unable to notify camera.", e10);
            }
        }

        /* access modifiers changed from: package-private */
        public CameraInternal.State c(@Nullable CameraInternal.State state) {
            CameraInternal.State state2 = this.f4229a;
            this.f4229a = state;
            return state2;
        }
    }

    public interface b {
        void a();
    }

    public g0(int i10) {
        this.f4226c = i10;
        synchronized ("mLock") {
            this.f4228e = i10;
        }
    }

    private static boolean b(@Nullable CameraInternal.State state) {
        return state != null && state.holdsCameraSlot();
    }

    @WorkerThread
    @GuardedBy("mLock")
    private void e() {
        if (y1.h(f4223f)) {
            this.f4224a.setLength(0);
            this.f4224a.append("Recalculating open cameras:\n");
            this.f4224a.append(String.format(Locale.US, "%-45s%-22s\n", new Object[]{"Camera", "State"}));
            this.f4224a.append("-------------------------------------------------------------------\n");
        }
        int i10 = 0;
        for (Map.Entry next : this.f4227d.entrySet()) {
            if (y1.h(f4223f)) {
                this.f4224a.append(String.format(Locale.US, "%-45s%-22s\n", new Object[]{((m) next.getKey()).toString(), ((a) next.getValue()).a() != null ? ((a) next.getValue()).a().toString() : AntivirusInfoType.UNKNOWN}));
            }
            if (b(((a) next.getValue()).a())) {
                i10++;
            }
        }
        if (y1.h(f4223f)) {
            this.f4224a.append("-------------------------------------------------------------------\n");
            this.f4224a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", new Object[]{Integer.valueOf(i10), Integer.valueOf(this.f4226c)}));
            y1.a(f4223f, this.f4224a.toString());
        }
        this.f4228e = Math.max(this.f4226c - i10, 0);
    }

    @GuardedBy("mLock")
    @Nullable
    private CameraInternal.State h(m mVar) {
        a remove = this.f4227d.remove(mVar);
        if (remove == null) {
            return null;
        }
        e();
        return remove.a();
    }

    @GuardedBy("mLock")
    @Nullable
    private CameraInternal.State i(@NonNull m mVar, @NonNull CameraInternal.State state) {
        CameraInternal.State c10 = ((a) r.m(this.f4227d.get(mVar), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).c(state);
        CameraInternal.State state2 = CameraInternal.State.OPENING;
        if (state == state2) {
            r.o(b(state) || c10 == state2, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (c10 != state) {
            e();
        }
        return c10;
    }

    public boolean a() {
        synchronized (this.f4225b) {
            for (Map.Entry<m, a> value : this.f4227d.entrySet()) {
                if (((a) value.getValue()).a() == CameraInternal.State.CLOSING) {
                    return true;
                }
            }
            return false;
        }
    }

    public void c(@NonNull m mVar, @NonNull CameraInternal.State state) {
        d(mVar, state, true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0078, code lost:
        if (r7 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x007a, code lost:
        r6 = r7.values().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0086, code lost:
        if (r6.hasNext() == false) goto L_0x0092;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0088, code lost:
        ((androidx.camera.core.impl.g0.a) r6.next()).b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(@androidx.annotation.NonNull androidx.camera.core.m r6, @androidx.annotation.NonNull androidx.camera.core.impl.CameraInternal.State r7, boolean r8) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f4225b
            monitor-enter(r0)
            int r1 = r5.f4228e     // Catch:{ all -> 0x0093 }
            androidx.camera.core.impl.CameraInternal$State r2 = androidx.camera.core.impl.CameraInternal.State.RELEASED     // Catch:{ all -> 0x0093 }
            if (r7 != r2) goto L_0x000e
            androidx.camera.core.impl.CameraInternal$State r2 = r5.h(r6)     // Catch:{ all -> 0x0093 }
            goto L_0x0012
        L_0x000e:
            androidx.camera.core.impl.CameraInternal$State r2 = r5.i(r6, r7)     // Catch:{ all -> 0x0093 }
        L_0x0012:
            if (r2 != r7) goto L_0x0016
            monitor-exit(r0)     // Catch:{ all -> 0x0093 }
            return
        L_0x0016:
            r2 = 1
            if (r1 >= r2) goto L_0x0056
            int r1 = r5.f4228e     // Catch:{ all -> 0x0093 }
            if (r1 <= 0) goto L_0x0056
            java.util.HashMap r7 = new java.util.HashMap     // Catch:{ all -> 0x0093 }
            r7.<init>()     // Catch:{ all -> 0x0093 }
            java.util.Map<androidx.camera.core.m, androidx.camera.core.impl.g0$a> r1 = r5.f4227d     // Catch:{ all -> 0x0093 }
            java.util.Set r1 = r1.entrySet()     // Catch:{ all -> 0x0093 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x0093 }
        L_0x002c:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x0093 }
            if (r2 == 0) goto L_0x0070
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x0093 }
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch:{ all -> 0x0093 }
            java.lang.Object r3 = r2.getValue()     // Catch:{ all -> 0x0093 }
            androidx.camera.core.impl.g0$a r3 = (androidx.camera.core.impl.g0.a) r3     // Catch:{ all -> 0x0093 }
            androidx.camera.core.impl.CameraInternal$State r3 = r3.a()     // Catch:{ all -> 0x0093 }
            androidx.camera.core.impl.CameraInternal$State r4 = androidx.camera.core.impl.CameraInternal.State.PENDING_OPEN     // Catch:{ all -> 0x0093 }
            if (r3 != r4) goto L_0x002c
            java.lang.Object r3 = r2.getKey()     // Catch:{ all -> 0x0093 }
            androidx.camera.core.m r3 = (androidx.camera.core.m) r3     // Catch:{ all -> 0x0093 }
            java.lang.Object r2 = r2.getValue()     // Catch:{ all -> 0x0093 }
            androidx.camera.core.impl.g0$a r2 = (androidx.camera.core.impl.g0.a) r2     // Catch:{ all -> 0x0093 }
            r7.put(r3, r2)     // Catch:{ all -> 0x0093 }
            goto L_0x002c
        L_0x0056:
            androidx.camera.core.impl.CameraInternal$State r1 = androidx.camera.core.impl.CameraInternal.State.PENDING_OPEN     // Catch:{ all -> 0x0093 }
            if (r7 != r1) goto L_0x006f
            int r7 = r5.f4228e     // Catch:{ all -> 0x0093 }
            if (r7 <= 0) goto L_0x006f
            java.util.HashMap r7 = new java.util.HashMap     // Catch:{ all -> 0x0093 }
            r7.<init>()     // Catch:{ all -> 0x0093 }
            java.util.Map<androidx.camera.core.m, androidx.camera.core.impl.g0$a> r1 = r5.f4227d     // Catch:{ all -> 0x0093 }
            java.lang.Object r1 = r1.get(r6)     // Catch:{ all -> 0x0093 }
            androidx.camera.core.impl.g0$a r1 = (androidx.camera.core.impl.g0.a) r1     // Catch:{ all -> 0x0093 }
            r7.put(r6, r1)     // Catch:{ all -> 0x0093 }
            goto L_0x0070
        L_0x006f:
            r7 = 0
        L_0x0070:
            if (r7 == 0) goto L_0x0077
            if (r8 != 0) goto L_0x0077
            r7.remove(r6)     // Catch:{ all -> 0x0093 }
        L_0x0077:
            monitor-exit(r0)     // Catch:{ all -> 0x0093 }
            if (r7 == 0) goto L_0x0092
            java.util.Collection r6 = r7.values()
            java.util.Iterator r6 = r6.iterator()
        L_0x0082:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0092
            java.lang.Object r7 = r6.next()
            androidx.camera.core.impl.g0$a r7 = (androidx.camera.core.impl.g0.a) r7
            r7.b()
            goto L_0x0082
        L_0x0092:
            return
        L_0x0093:
            r6 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0093 }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.g0.d(androidx.camera.core.m, androidx.camera.core.impl.CameraInternal$State, boolean):void");
    }

    public void f(@NonNull m mVar, @NonNull Executor executor, @NonNull b bVar) {
        synchronized (this.f4225b) {
            boolean z10 = !this.f4227d.containsKey(mVar);
            r.o(z10, "Camera is already registered: " + mVar);
            this.f4227d.put(mVar, new a((CameraInternal.State) null, executor, bVar));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0096  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean g(@androidx.annotation.NonNull androidx.camera.core.m r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.f4225b
            monitor-enter(r0)
            java.util.Map<androidx.camera.core.m, androidx.camera.core.impl.g0$a> r1 = r9.f4227d     // Catch:{ all -> 0x009b }
            java.lang.Object r1 = r1.get(r10)     // Catch:{ all -> 0x009b }
            androidx.camera.core.impl.g0$a r1 = (androidx.camera.core.impl.g0.a) r1     // Catch:{ all -> 0x009b }
            java.lang.String r2 = "Camera must first be registered with registerCamera()"
            java.lang.Object r1 = androidx.core.util.r.m(r1, r2)     // Catch:{ all -> 0x009b }
            androidx.camera.core.impl.g0$a r1 = (androidx.camera.core.impl.g0.a) r1     // Catch:{ all -> 0x009b }
            java.lang.String r2 = "CameraStateRegistry"
            boolean r2 = androidx.camera.core.y1.h(r2)     // Catch:{ all -> 0x009b }
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0052
            java.lang.StringBuilder r2 = r9.f4224a     // Catch:{ all -> 0x009b }
            r2.setLength(r4)     // Catch:{ all -> 0x009b }
            java.lang.StringBuilder r2 = r9.f4224a     // Catch:{ all -> 0x009b }
            java.util.Locale r5 = java.util.Locale.US     // Catch:{ all -> 0x009b }
            java.lang.String r6 = "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]"
            r7 = 4
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch:{ all -> 0x009b }
            r7[r4] = r10     // Catch:{ all -> 0x009b }
            int r10 = r9.f4228e     // Catch:{ all -> 0x009b }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x009b }
            r7[r3] = r10     // Catch:{ all -> 0x009b }
            androidx.camera.core.impl.CameraInternal$State r10 = r1.a()     // Catch:{ all -> 0x009b }
            boolean r10 = b(r10)     // Catch:{ all -> 0x009b }
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)     // Catch:{ all -> 0x009b }
            r8 = 2
            r7[r8] = r10     // Catch:{ all -> 0x009b }
            androidx.camera.core.impl.CameraInternal$State r10 = r1.a()     // Catch:{ all -> 0x009b }
            r8 = 3
            r7[r8] = r10     // Catch:{ all -> 0x009b }
            java.lang.String r10 = java.lang.String.format(r5, r6, r7)     // Catch:{ all -> 0x009b }
            r2.append(r10)     // Catch:{ all -> 0x009b }
        L_0x0052:
            int r10 = r9.f4228e     // Catch:{ all -> 0x009b }
            if (r10 > 0) goto L_0x0063
            androidx.camera.core.impl.CameraInternal$State r10 = r1.a()     // Catch:{ all -> 0x009b }
            boolean r10 = b(r10)     // Catch:{ all -> 0x009b }
            if (r10 == 0) goto L_0x0061
            goto L_0x0063
        L_0x0061:
            r10 = r4
            goto L_0x0069
        L_0x0063:
            androidx.camera.core.impl.CameraInternal$State r10 = androidx.camera.core.impl.CameraInternal.State.OPENING     // Catch:{ all -> 0x009b }
            r1.c(r10)     // Catch:{ all -> 0x009b }
            r10 = r3
        L_0x0069:
            java.lang.String r1 = "CameraStateRegistry"
            boolean r1 = androidx.camera.core.y1.h(r1)     // Catch:{ all -> 0x009b }
            if (r1 == 0) goto L_0x0094
            java.lang.StringBuilder r1 = r9.f4224a     // Catch:{ all -> 0x009b }
            java.util.Locale r2 = java.util.Locale.US     // Catch:{ all -> 0x009b }
            java.lang.String r5 = " --> %s"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ all -> 0x009b }
            if (r10 == 0) goto L_0x007e
            java.lang.String r6 = "SUCCESS"
            goto L_0x0080
        L_0x007e:
            java.lang.String r6 = "FAIL"
        L_0x0080:
            r3[r4] = r6     // Catch:{ all -> 0x009b }
            java.lang.String r2 = java.lang.String.format(r2, r5, r3)     // Catch:{ all -> 0x009b }
            r1.append(r2)     // Catch:{ all -> 0x009b }
            java.lang.String r1 = "CameraStateRegistry"
            java.lang.StringBuilder r2 = r9.f4224a     // Catch:{ all -> 0x009b }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x009b }
            androidx.camera.core.y1.a(r1, r2)     // Catch:{ all -> 0x009b }
        L_0x0094:
            if (r10 == 0) goto L_0x0099
            r9.e()     // Catch:{ all -> 0x009b }
        L_0x0099:
            monitor-exit(r0)     // Catch:{ all -> 0x009b }
            return r10
        L_0x009b:
            r10 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x009b }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.g0.g(androidx.camera.core.m):boolean");
    }
}
