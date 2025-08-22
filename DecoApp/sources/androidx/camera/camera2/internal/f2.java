package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

@RequiresApi(21)
class f2 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final Executor f3173a;

    /* renamed from: b  reason: collision with root package name */
    final Object f3174b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    final Set<k3> f3175c = new LinkedHashSet();
    @GuardedBy("mLock")

    /* renamed from: d  reason: collision with root package name */
    final Set<k3> f3176d = new LinkedHashSet();
    @GuardedBy("mLock")

    /* renamed from: e  reason: collision with root package name */
    final Set<k3> f3177e = new LinkedHashSet();

    /* renamed from: f  reason: collision with root package name */
    private final CameraDevice.StateCallback f3178f = new a();

    class a extends CameraDevice.StateCallback {
        a() {
        }

        private void b() {
            List<k3> g10;
            synchronized (f2.this.f3174b) {
                g10 = f2.this.g();
                f2.this.f3177e.clear();
                f2.this.f3175c.clear();
                f2.this.f3176d.clear();
            }
            for (k3 i10 : g10) {
                i10.i();
            }
        }

        private void c() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (f2.this.f3174b) {
                linkedHashSet.addAll(f2.this.f3177e);
                linkedHashSet.addAll(f2.this.f3175c);
            }
            f2.this.f3173a.execute(new e2(linkedHashSet));
        }

        public void onClosed(@NonNull CameraDevice cameraDevice) {
            b();
        }

        public void onDisconnected(@NonNull CameraDevice cameraDevice) {
            c();
            b();
        }

        public void onError(@NonNull CameraDevice cameraDevice, int i10) {
            c();
            b();
        }

        public void onOpened(@NonNull CameraDevice cameraDevice) {
        }
    }

    f2(@NonNull Executor executor) {
        this.f3173a = executor;
    }

    private void a(@NonNull k3 k3Var) {
        k3 next;
        Iterator<k3> it2 = g().iterator();
        while (it2.hasNext() && (next = it2.next()) != k3Var) {
            next.i();
        }
    }

    /* access modifiers changed from: package-private */
    public static void b(@NonNull Set<k3> set) {
        for (k3 next : set) {
            next.h().w(next);
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public CameraDevice.StateCallback c() {
        return this.f3178f;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<k3> d() {
        ArrayList arrayList;
        synchronized (this.f3174b) {
            arrayList = new ArrayList(this.f3175c);
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<k3> e() {
        ArrayList arrayList;
        synchronized (this.f3174b) {
            arrayList = new ArrayList(this.f3176d);
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<k3> f() {
        ArrayList arrayList;
        synchronized (this.f3174b) {
            arrayList = new ArrayList(this.f3177e);
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<k3> g() {
        ArrayList arrayList;
        synchronized (this.f3174b) {
            arrayList = new ArrayList();
            arrayList.addAll(d());
            arrayList.addAll(f());
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull k3 k3Var) {
        synchronized (this.f3174b) {
            this.f3175c.remove(k3Var);
            this.f3176d.remove(k3Var);
        }
    }

    /* access modifiers changed from: package-private */
    public void i(@NonNull k3 k3Var) {
        synchronized (this.f3174b) {
            this.f3176d.add(k3Var);
        }
    }

    /* access modifiers changed from: package-private */
    public void j(@NonNull k3 k3Var) {
        a(k3Var);
        synchronized (this.f3174b) {
            this.f3177e.remove(k3Var);
        }
    }

    /* access modifiers changed from: package-private */
    public void k(@NonNull k3 k3Var) {
        synchronized (this.f3174b) {
            this.f3175c.add(k3Var);
            this.f3177e.remove(k3Var);
        }
        a(k3Var);
    }

    /* access modifiers changed from: package-private */
    public void l(@NonNull k3 k3Var) {
        synchronized (this.f3174b) {
            this.f3177e.add(k3Var);
        }
    }
}
