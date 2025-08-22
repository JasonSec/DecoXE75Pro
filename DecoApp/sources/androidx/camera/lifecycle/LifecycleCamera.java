package androidx.camera.lifecycle;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.core.m;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;

@RequiresApi(21)
final class LifecycleCamera implements w, m {

    /* renamed from: a  reason: collision with root package name */
    private final Object f5124a = new Object();
    @GuardedBy("mLock")

    /* renamed from: b  reason: collision with root package name */
    private final x f5125b;

    /* renamed from: c  reason: collision with root package name */
    private final CameraUseCaseAdapter f5126c;
    @GuardedBy("mLock")

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f5127d = false;
    @GuardedBy("mLock")

    /* renamed from: e  reason: collision with root package name */
    private boolean f5128e = false;
    @GuardedBy("mLock")

    /* renamed from: f  reason: collision with root package name */
    private boolean f5129f = false;

    LifecycleCamera(x xVar, CameraUseCaseAdapter cameraUseCaseAdapter) {
        this.f5125b = xVar;
        this.f5126c = cameraUseCaseAdapter;
        if (xVar.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
            cameraUseCaseAdapter.p();
        } else {
            cameraUseCaseAdapter.x();
        }
        xVar.getLifecycle().a(this);
    }

    @NonNull
    public CameraControl b() {
        return this.f5126c.b();
    }

    @NonNull
    public CameraConfig c() {
        return this.f5126c.c();
    }

    @NonNull
    public CameraInfo d() {
        return this.f5126c.d();
    }

    public void e(@Nullable CameraConfig cameraConfig) {
        this.f5126c.e(cameraConfig);
    }

    @NonNull
    public LinkedHashSet<CameraInternal> g() {
        return this.f5126c.g();
    }

    /* access modifiers changed from: package-private */
    public void n(Collection<UseCase> collection) throws CameraUseCaseAdapter.CameraException {
        synchronized (this.f5124a) {
            this.f5126c.n(collection);
        }
    }

    public boolean o(@NonNull UseCase... useCaseArr) {
        return this.f5126c.o(useCaseArr);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(x xVar) {
        synchronized (this.f5124a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f5126c;
            cameraUseCaseAdapter.K(cameraUseCaseAdapter.B());
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause(x xVar) {
        this.f5126c.j(false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume(x xVar) {
        this.f5126c.j(true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(x xVar) {
        synchronized (this.f5124a) {
            if (!this.f5128e && !this.f5129f) {
                this.f5126c.p();
                this.f5127d = true;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(x xVar) {
        synchronized (this.f5124a) {
            if (!this.f5128e && !this.f5129f) {
                this.f5126c.x();
                this.f5127d = false;
            }
        }
    }

    public CameraUseCaseAdapter p() {
        return this.f5126c;
    }

    public x q() {
        x xVar;
        synchronized (this.f5124a) {
            xVar = this.f5125b;
        }
        return xVar;
    }

    @NonNull
    public List<UseCase> r() {
        List<UseCase> unmodifiableList;
        synchronized (this.f5124a) {
            unmodifiableList = Collections.unmodifiableList(this.f5126c.B());
        }
        return unmodifiableList;
    }

    public boolean s() {
        boolean z10;
        synchronized (this.f5124a) {
            z10 = this.f5127d;
        }
        return z10;
    }

    public boolean t(@NonNull UseCase useCase) {
        boolean contains;
        synchronized (this.f5124a) {
            contains = this.f5126c.B().contains(useCase);
        }
        return contains;
    }

    /* access modifiers changed from: package-private */
    public void u() {
        synchronized (this.f5124a) {
            this.f5129f = true;
            this.f5127d = false;
            this.f5125b.getLifecycle().c(this);
        }
    }

    public void v() {
        synchronized (this.f5124a) {
            if (!this.f5128e) {
                onStop(this.f5125b);
                this.f5128e = true;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void w(Collection<UseCase> collection) {
        synchronized (this.f5124a) {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.retainAll(this.f5126c.B());
            this.f5126c.K(arrayList);
        }
    }

    /* access modifiers changed from: package-private */
    public void x() {
        synchronized (this.f5124a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f5126c;
            cameraUseCaseAdapter.K(cameraUseCaseAdapter.B());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0024, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void y() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f5124a
            monitor-enter(r0)
            boolean r1 = r3.f5128e     // Catch:{ all -> 0x0025 }
            if (r1 != 0) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x0025 }
            return
        L_0x0009:
            r1 = 0
            r3.f5128e = r1     // Catch:{ all -> 0x0025 }
            androidx.lifecycle.x r1 = r3.f5125b     // Catch:{ all -> 0x0025 }
            androidx.lifecycle.Lifecycle r1 = r1.getLifecycle()     // Catch:{ all -> 0x0025 }
            androidx.lifecycle.Lifecycle$State r1 = r1.b()     // Catch:{ all -> 0x0025 }
            androidx.lifecycle.Lifecycle$State r2 = androidx.lifecycle.Lifecycle.State.STARTED     // Catch:{ all -> 0x0025 }
            boolean r1 = r1.isAtLeast(r2)     // Catch:{ all -> 0x0025 }
            if (r1 == 0) goto L_0x0023
            androidx.lifecycle.x r1 = r3.f5125b     // Catch:{ all -> 0x0025 }
            r3.onStart(r1)     // Catch:{ all -> 0x0025 }
        L_0x0023:
            monitor-exit(r0)     // Catch:{ all -> 0x0025 }
            return
        L_0x0025:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0025 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.lifecycle.LifecycleCamera.y():void");
    }
}
