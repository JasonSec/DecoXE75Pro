package androidx.camera.core;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.utils.futures.c;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

@RequiresApi(21)
final class r0 extends p0 {

    /* renamed from: u  reason: collision with root package name */
    final Executor f4878u;

    /* renamed from: v  reason: collision with root package name */
    private final Object f4879v = new Object();
    @VisibleForTesting
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    q1 f4880w;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    private b f4881x;

    class a implements c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f4882a;

        a(b bVar) {
            this.f4882a = bVar;
        }

        public void a(@NonNull Throwable th2) {
            this.f4882a.close();
        }

        /* renamed from: b */
        public void onSuccess(Void voidR) {
        }
    }

    static class b extends j0 {

        /* renamed from: d  reason: collision with root package name */
        final WeakReference<r0> f4884d;

        b(@NonNull q1 q1Var, @NonNull r0 r0Var) {
            super(q1Var);
            this.f4884d = new WeakReference<>(r0Var);
            a(new t0(this));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void j(q1 q1Var) {
            r0 r0Var = this.f4884d.get();
            if (r0Var != null) {
                r0Var.f4878u.execute(new s0(r0Var));
            }
        }
    }

    r0(Executor executor) {
        this.f4878u = executor;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public q1 d(@NonNull f1 f1Var) {
        return f1Var.b();
    }

    /* access modifiers changed from: package-private */
    public void g() {
        synchronized (this.f4879v) {
            q1 q1Var = this.f4880w;
            if (q1Var != null) {
                q1Var.close();
                this.f4880w = null;
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0034, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void o(@androidx.annotation.NonNull androidx.camera.core.q1 r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f4879v
            monitor-enter(r0)
            boolean r1 = r5.f4728s     // Catch:{ all -> 0x004e }
            if (r1 != 0) goto L_0x000c
            r6.close()     // Catch:{ all -> 0x004e }
            monitor-exit(r0)     // Catch:{ all -> 0x004e }
            return
        L_0x000c:
            androidx.camera.core.r0$b r1 = r5.f4881x     // Catch:{ all -> 0x004e }
            if (r1 == 0) goto L_0x0035
            androidx.camera.core.m1 r1 = r6.e3()     // Catch:{ all -> 0x004e }
            long r1 = r1.d()     // Catch:{ all -> 0x004e }
            androidx.camera.core.r0$b r3 = r5.f4881x     // Catch:{ all -> 0x004e }
            androidx.camera.core.m1 r3 = r3.e3()     // Catch:{ all -> 0x004e }
            long r3 = r3.d()     // Catch:{ all -> 0x004e }
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x002a
            r6.close()     // Catch:{ all -> 0x004e }
            goto L_0x0033
        L_0x002a:
            androidx.camera.core.q1 r1 = r5.f4880w     // Catch:{ all -> 0x004e }
            if (r1 == 0) goto L_0x0031
            r1.close()     // Catch:{ all -> 0x004e }
        L_0x0031:
            r5.f4880w = r6     // Catch:{ all -> 0x004e }
        L_0x0033:
            monitor-exit(r0)     // Catch:{ all -> 0x004e }
            return
        L_0x0035:
            androidx.camera.core.r0$b r1 = new androidx.camera.core.r0$b     // Catch:{ all -> 0x004e }
            r1.<init>(r6, r5)     // Catch:{ all -> 0x004e }
            r5.f4881x = r1     // Catch:{ all -> 0x004e }
            e3.a r6 = r5.e(r1)     // Catch:{ all -> 0x004e }
            androidx.camera.core.r0$a r2 = new androidx.camera.core.r0$a     // Catch:{ all -> 0x004e }
            r2.<init>(r1)     // Catch:{ all -> 0x004e }
            java.util.concurrent.Executor r1 = androidx.camera.core.impl.utils.executor.a.a()     // Catch:{ all -> 0x004e }
            androidx.camera.core.impl.utils.futures.f.b(r6, r2, r1)     // Catch:{ all -> 0x004e }
            monitor-exit(r0)     // Catch:{ all -> 0x004e }
            return
        L_0x004e:
            r6 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x004e }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.r0.o(androidx.camera.core.q1):void");
    }

    /* access modifiers changed from: package-private */
    public void z() {
        synchronized (this.f4879v) {
            this.f4881x = null;
            q1 q1Var = this.f4880w;
            if (q1Var != null) {
                this.f4880w = null;
                o(q1Var);
            }
        }
    }
}
