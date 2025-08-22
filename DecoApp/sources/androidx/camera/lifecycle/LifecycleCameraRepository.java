package androidx.camera.lifecycle;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraEffect;
import androidx.camera.core.UseCase;
import androidx.camera.core.ViewPort;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.core.util.r;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import com.google.auto.value.AutoValue;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RequiresApi(21)
final class LifecycleCameraRepository {

    /* renamed from: a  reason: collision with root package name */
    private final Object f5130a = new Object();
    @GuardedBy("mLock")

    /* renamed from: b  reason: collision with root package name */
    private final Map<a, LifecycleCamera> f5131b = new HashMap();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private final Map<LifecycleCameraRepositoryObserver, Set<a>> f5132c = new HashMap();
    @GuardedBy("mLock")

    /* renamed from: d  reason: collision with root package name */
    private final ArrayDeque<x> f5133d = new ArrayDeque<>();

    private static class LifecycleCameraRepositoryObserver implements w {

        /* renamed from: a  reason: collision with root package name */
        private final LifecycleCameraRepository f5134a;

        /* renamed from: b  reason: collision with root package name */
        private final x f5135b;

        LifecycleCameraRepositoryObserver(x xVar, LifecycleCameraRepository lifecycleCameraRepository) {
            this.f5135b = xVar;
            this.f5134a = lifecycleCameraRepository;
        }

        /* access modifiers changed from: package-private */
        public x b() {
            return this.f5135b;
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void onDestroy(x xVar) {
            this.f5134a.n(xVar);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStart(x xVar) {
            this.f5134a.i(xVar);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public void onStop(x xVar) {
            this.f5134a.j(xVar);
        }
    }

    @AutoValue
    static abstract class a {
        a() {
        }

        static a a(@NonNull x xVar, @NonNull CameraUseCaseAdapter.a aVar) {
            return new a(xVar, aVar);
        }

        @NonNull
        public abstract CameraUseCaseAdapter.a b();

        @NonNull
        public abstract x c();
    }

    LifecycleCameraRepository() {
    }

    private LifecycleCameraRepositoryObserver e(x xVar) {
        synchronized (this.f5130a) {
            for (LifecycleCameraRepositoryObserver next : this.f5132c.keySet()) {
                if (xVar.equals(next.b())) {
                    return next;
                }
            }
            return null;
        }
    }

    private boolean g(x xVar) {
        synchronized (this.f5130a) {
            LifecycleCameraRepositoryObserver e10 = e(xVar);
            if (e10 == null) {
                return false;
            }
            for (a aVar : this.f5132c.get(e10)) {
                if (!((LifecycleCamera) r.l(this.f5131b.get(aVar))).r().isEmpty()) {
                    return true;
                }
            }
            return false;
        }
    }

    private void h(LifecycleCamera lifecycleCamera) {
        synchronized (this.f5130a) {
            x q10 = lifecycleCamera.q();
            a a10 = a.a(q10, lifecycleCamera.p().z());
            LifecycleCameraRepositoryObserver e10 = e(q10);
            Set hashSet = e10 != null ? this.f5132c.get(e10) : new HashSet();
            hashSet.add(a10);
            this.f5131b.put(a10, lifecycleCamera);
            if (e10 == null) {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver = new LifecycleCameraRepositoryObserver(q10, this);
                this.f5132c.put(lifecycleCameraRepositoryObserver, hashSet);
                q10.getLifecycle().a(lifecycleCameraRepositoryObserver);
            }
        }
    }

    private void k(x xVar) {
        synchronized (this.f5130a) {
            LifecycleCameraRepositoryObserver e10 = e(xVar);
            if (e10 != null) {
                for (a aVar : this.f5132c.get(e10)) {
                    ((LifecycleCamera) r.l(this.f5131b.get(aVar))).v();
                }
            }
        }
    }

    private void o(x xVar) {
        synchronized (this.f5130a) {
            for (a aVar : this.f5132c.get(e(xVar))) {
                LifecycleCamera lifecycleCamera = this.f5131b.get(aVar);
                if (!((LifecycleCamera) r.l(lifecycleCamera)).r().isEmpty()) {
                    lifecycleCamera.y();
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull LifecycleCamera lifecycleCamera, @Nullable ViewPort viewPort, @NonNull List<CameraEffect> list, @NonNull Collection<UseCase> collection) {
        synchronized (this.f5130a) {
            r.a(!collection.isEmpty());
            x q10 = lifecycleCamera.q();
            for (a aVar : this.f5132c.get(e(q10))) {
                LifecycleCamera lifecycleCamera2 = (LifecycleCamera) r.l(this.f5131b.get(aVar));
                if (!lifecycleCamera2.equals(lifecycleCamera)) {
                    if (!lifecycleCamera2.r().isEmpty()) {
                        throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                    }
                }
            }
            try {
                lifecycleCamera.p().N(viewPort);
                lifecycleCamera.p().M(list);
                lifecycleCamera.n(collection);
                if (q10.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
                    i(q10);
                }
            } catch (CameraUseCaseAdapter.CameraException e10) {
                throw new IllegalArgumentException(e10.getMessage());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        synchronized (this.f5130a) {
            for (LifecycleCameraRepositoryObserver b10 : new HashSet(this.f5132c.keySet())) {
                n(b10.b());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public LifecycleCamera c(@NonNull x xVar, @NonNull CameraUseCaseAdapter cameraUseCaseAdapter) {
        LifecycleCamera lifecycleCamera;
        synchronized (this.f5130a) {
            r.b(this.f5131b.get(a.a(xVar, cameraUseCaseAdapter.z())) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
            if (xVar.getLifecycle().b() != Lifecycle.State.DESTROYED) {
                lifecycleCamera = new LifecycleCamera(xVar, cameraUseCaseAdapter);
                if (cameraUseCaseAdapter.B().isEmpty()) {
                    lifecycleCamera.v();
                }
                h(lifecycleCamera);
            } else {
                throw new IllegalArgumentException("Trying to create LifecycleCamera with destroyed lifecycle.");
            }
        }
        return lifecycleCamera;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public LifecycleCamera d(x xVar, CameraUseCaseAdapter.a aVar) {
        LifecycleCamera lifecycleCamera;
        synchronized (this.f5130a) {
            lifecycleCamera = this.f5131b.get(a.a(xVar, aVar));
        }
        return lifecycleCamera;
    }

    /* access modifiers changed from: package-private */
    public Collection<LifecycleCamera> f() {
        Collection<LifecycleCamera> unmodifiableCollection;
        synchronized (this.f5130a) {
            unmodifiableCollection = Collections.unmodifiableCollection(this.f5131b.values());
        }
        return unmodifiableCollection;
    }

    /* access modifiers changed from: package-private */
    public void i(x xVar) {
        ArrayDeque<x> arrayDeque;
        synchronized (this.f5130a) {
            if (g(xVar)) {
                if (this.f5133d.isEmpty()) {
                    arrayDeque = this.f5133d;
                } else {
                    x peek = this.f5133d.peek();
                    if (!xVar.equals(peek)) {
                        k(peek);
                        this.f5133d.remove(xVar);
                        arrayDeque = this.f5133d;
                    }
                    o(xVar);
                }
                arrayDeque.push(xVar);
                o(xVar);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void j(x xVar) {
        synchronized (this.f5130a) {
            this.f5133d.remove(xVar);
            k(xVar);
            if (!this.f5133d.isEmpty()) {
                o(this.f5133d.peek());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void l(@NonNull Collection<UseCase> collection) {
        synchronized (this.f5130a) {
            for (a aVar : this.f5131b.keySet()) {
                LifecycleCamera lifecycleCamera = this.f5131b.get(aVar);
                boolean z10 = !lifecycleCamera.r().isEmpty();
                lifecycleCamera.w(collection);
                if (z10 && lifecycleCamera.r().isEmpty()) {
                    j(lifecycleCamera.q());
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void m() {
        synchronized (this.f5130a) {
            for (a aVar : this.f5131b.keySet()) {
                LifecycleCamera lifecycleCamera = this.f5131b.get(aVar);
                lifecycleCamera.x();
                j(lifecycleCamera.q());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void n(x xVar) {
        synchronized (this.f5130a) {
            LifecycleCameraRepositoryObserver e10 = e(xVar);
            if (e10 != null) {
                j(xVar);
                for (a remove : this.f5132c.get(e10)) {
                    this.f5131b.remove(remove);
                }
                this.f5132c.remove(e10);
                e10.b().getLifecycle().c(e10);
            }
        }
    }
}
