package androidx.camera.core.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraEffect;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.UseCase;
import androidx.camera.core.ViewPort;
import androidx.camera.core.c3;
import androidx.camera.core.i2;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v;
import androidx.camera.core.m;
import androidx.camera.core.processing.f0;
import androidx.camera.core.processing.l0;
import androidx.camera.core.y1;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RequiresApi(21)
public final class CameraUseCaseAdapter implements m {

    /* renamed from: n  reason: collision with root package name */
    private static final String f4544n = "CameraUseCaseAdapter";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private CameraInternal f4545a;

    /* renamed from: b  reason: collision with root package name */
    private final LinkedHashSet<CameraInternal> f4546b;

    /* renamed from: c  reason: collision with root package name */
    private final v f4547c;

    /* renamed from: d  reason: collision with root package name */
    private final UseCaseConfigFactory f4548d;

    /* renamed from: e  reason: collision with root package name */
    private final a f4549e;
    @GuardedBy("mLock")

    /* renamed from: f  reason: collision with root package name */
    private final List<UseCase> f4550f = new ArrayList();
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private ViewPort f4551g;
    @GuardedBy("mLock")
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private List<CameraEffect> f4552h = Collections.emptyList();
    @GuardedBy("mLock")
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    private CameraConfig f4553i = u.a();

    /* renamed from: j  reason: collision with root package name */
    private final Object f4554j = new Object();
    @GuardedBy("mLock")

    /* renamed from: k  reason: collision with root package name */
    private boolean f4555k = true;
    @GuardedBy("mLock")

    /* renamed from: l  reason: collision with root package name */
    private Config f4556l = null;
    @GuardedBy("mLock")

    /* renamed from: m  reason: collision with root package name */
    private List<UseCase> f4557m = new ArrayList();

    public static final class CameraException extends Exception {
        public CameraException() {
        }

        public CameraException(@NonNull String str) {
            super(str);
        }

        public CameraException(@NonNull Throwable th2) {
            super(th2);
        }
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f4558a = new ArrayList();

        a(LinkedHashSet<CameraInternal> linkedHashSet) {
            Iterator<CameraInternal> it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                this.f4558a.add(it2.next().m().b());
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return this.f4558a.equals(((a) obj).f4558a);
            }
            return false;
        }

        public int hashCode() {
            return this.f4558a.hashCode() * 53;
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        o2<?> f4559a;

        /* renamed from: b  reason: collision with root package name */
        o2<?> f4560b;

        b(o2<?> o2Var, o2<?> o2Var2) {
            this.f4559a = o2Var;
            this.f4560b = o2Var2;
        }
    }

    public CameraUseCaseAdapter(@NonNull LinkedHashSet<CameraInternal> linkedHashSet, @NonNull v vVar, @NonNull UseCaseConfigFactory useCaseConfigFactory) {
        this.f4545a = linkedHashSet.iterator().next();
        LinkedHashSet<CameraInternal> linkedHashSet2 = new LinkedHashSet<>(linkedHashSet);
        this.f4546b = linkedHashSet2;
        this.f4549e = new a(linkedHashSet2);
        this.f4547c = vVar;
        this.f4548d = useCaseConfigFactory;
    }

    private Map<UseCase, b> A(List<UseCase> list, UseCaseConfigFactory useCaseConfigFactory, UseCaseConfigFactory useCaseConfigFactory2) {
        HashMap hashMap = new HashMap();
        for (UseCase next : list) {
            hashMap.put(next, new b(next.h(false, useCaseConfigFactory), next.h(true, useCaseConfigFactory2)));
        }
        return hashMap;
    }

    private boolean C() {
        boolean z10;
        synchronized (this.f4554j) {
            z10 = true;
            if (this.f4553i.y() != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    private boolean E(@NonNull List<UseCase> list) {
        boolean z10 = false;
        boolean z11 = false;
        for (UseCase next : list) {
            if (H(next)) {
                z10 = true;
            } else if (G(next)) {
                z11 = true;
            }
        }
        return z10 && !z11;
    }

    private boolean F(@NonNull List<UseCase> list) {
        boolean z10 = false;
        boolean z11 = false;
        for (UseCase next : list) {
            if (H(next)) {
                z11 = true;
            } else if (G(next)) {
                z10 = true;
            }
        }
        return z10 && !z11;
    }

    private boolean G(UseCase useCase) {
        return useCase instanceof ImageCapture;
    }

    private boolean H(UseCase useCase) {
        return useCase instanceof i2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void I(Surface surface, SurfaceTexture surfaceTexture, SurfaceRequest.Result result) {
        surface.release();
        surfaceTexture.release();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void J(SurfaceRequest surfaceRequest) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(surfaceRequest.n().getWidth(), surfaceRequest.n().getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        surfaceRequest.x(surface, androidx.camera.core.impl.utils.executor.a.a(), new d(surface, surfaceTexture));
    }

    private void L() {
        synchronized (this.f4554j) {
            if (this.f4556l != null) {
                this.f4545a.i().m(this.f4556l);
            }
        }
    }

    @VisibleForTesting
    static void O(@NonNull List<CameraEffect> list, @NonNull Collection<UseCase> collection) {
        HashMap hashMap = new HashMap();
        for (CameraEffect next : list) {
            hashMap.put(Integer.valueOf(next.d()), next);
        }
        for (UseCase next2 : collection) {
            if (next2 instanceof i2) {
                i2 i2Var = (i2) next2;
                CameraEffect cameraEffect = (CameraEffect) hashMap.get(1);
                if (cameraEffect == null) {
                    i2Var.b0((f0) null);
                } else {
                    c3 c10 = cameraEffect.c();
                    Objects.requireNonNull(c10);
                    i2Var.b0(new l0(c10, cameraEffect.b()));
                }
            }
        }
    }

    private void P(@NonNull Map<UseCase, Size> map, @NonNull Collection<UseCase> collection) {
        synchronized (this.f4554j) {
            if (this.f4551g != null) {
                Integer d10 = this.f4545a.m().d();
                boolean z10 = true;
                if (d10 == null) {
                    y1.p(f4544n, "The lens facing is null, probably an external.");
                } else if (d10.intValue() != 0) {
                    z10 = false;
                }
                Map<UseCase, Rect> a10 = k.a(this.f4545a.i().h(), z10, this.f4551g.a(), this.f4545a.m().s(this.f4551g.c()), this.f4551g.d(), this.f4551g.b(), map);
                for (UseCase next : collection) {
                    next.L((Rect) r.l(a10.get(next)));
                    next.J(s(this.f4545a.i().h(), map.get(next)));
                }
            }
        }
    }

    private void q() {
        synchronized (this.f4554j) {
            CameraControlInternal i10 = this.f4545a.i();
            this.f4556l = i10.k();
            i10.q();
        }
    }

    @NonNull
    private List<UseCase> r(@NonNull List<UseCase> list, @NonNull List<UseCase> list2) {
        ArrayList arrayList = new ArrayList(list2);
        boolean F = F(list);
        boolean E = E(list);
        UseCase useCase = null;
        UseCase useCase2 = null;
        for (UseCase next : list2) {
            if (H(next)) {
                useCase = next;
            } else if (G(next)) {
                useCase2 = next;
            }
        }
        if (F && useCase == null) {
            arrayList.add(v());
        } else if (!F && useCase != null) {
            arrayList.remove(useCase);
        }
        if (E && useCase2 == null) {
            arrayList.add(u());
        } else if (!E && useCase2 != null) {
            arrayList.remove(useCase2);
        }
        return arrayList;
    }

    @NonNull
    private static Matrix s(@NonNull Rect rect, @NonNull Size size) {
        r.b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, (float) size.getWidth(), (float) size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    private Map<UseCase, Size> t(@NonNull b0 b0Var, @NonNull List<UseCase> list, @NonNull List<UseCase> list2, @NonNull Map<UseCase, b> map) {
        ArrayList arrayList = new ArrayList();
        String b10 = b0Var.b();
        HashMap hashMap = new HashMap();
        for (UseCase next : list2) {
            arrayList.add(androidx.camera.core.impl.a.a(this.f4547c.a(b10, next.i(), next.c()), next.i(), next.c(), next.g().V((Range<Integer>) null)));
            hashMap.put(next, next.c());
        }
        if (!list.isEmpty()) {
            HashMap hashMap2 = new HashMap();
            for (UseCase next2 : list) {
                b bVar = map.get(next2);
                hashMap2.put(next2.t(b0Var, bVar.f4559a, bVar.f4560b), next2);
            }
            Map<o2<?>, Size> c10 = this.f4547c.c(b10, arrayList, new ArrayList(hashMap2.keySet()));
            for (Map.Entry entry : hashMap2.entrySet()) {
                hashMap.put((UseCase) entry.getValue(), c10.get(entry.getKey()));
            }
        }
        return hashMap;
    }

    private ImageCapture u() {
        return new ImageCapture.h().i("ImageCapture-Extra").c();
    }

    private i2 v() {
        i2 u10 = new i2.b().i("Preview-Extra").c();
        u10.c0(new e());
        return u10;
    }

    private void w(@NonNull List<UseCase> list) {
        synchronized (this.f4554j) {
            if (!list.isEmpty()) {
                this.f4545a.l(list);
                for (UseCase next : list) {
                    if (this.f4550f.contains(next)) {
                        next.C(this.f4545a);
                    } else {
                        y1.c(f4544n, "Attempting to detach non-attached UseCase: " + next);
                    }
                }
                this.f4550f.removeAll(list);
            }
        }
    }

    @NonNull
    public static a y(@NonNull LinkedHashSet<CameraInternal> linkedHashSet) {
        return new a(linkedHashSet);
    }

    @NonNull
    public List<UseCase> B() {
        ArrayList arrayList;
        synchronized (this.f4554j) {
            arrayList = new ArrayList(this.f4550f);
        }
        return arrayList;
    }

    public boolean D(@NonNull CameraUseCaseAdapter cameraUseCaseAdapter) {
        return this.f4549e.equals(cameraUseCaseAdapter.z());
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:5|6|7|8|9|10) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x001e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void K(@androidx.annotation.NonNull java.util.Collection<androidx.camera.core.UseCase> r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f4554j
            monitor-enter(r0)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x0028 }
            r1.<init>(r3)     // Catch:{ all -> 0x0028 }
            r2.w(r1)     // Catch:{ all -> 0x0028 }
            boolean r1 = r2.C()     // Catch:{ all -> 0x0028 }
            if (r1 == 0) goto L_0x0026
            java.util.List<androidx.camera.core.UseCase> r1 = r2.f4557m     // Catch:{ all -> 0x0028 }
            r1.removeAll(r3)     // Catch:{ all -> 0x0028 }
            java.util.List r3 = java.util.Collections.emptyList()     // Catch:{ CameraException -> 0x001e }
            r2.n(r3)     // Catch:{ CameraException -> 0x001e }
            goto L_0x0026
        L_0x001e:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0028 }
            java.lang.String r1 = "Failed to add extra fake Preview or ImageCapture use case!"
            r3.<init>(r1)     // Catch:{ all -> 0x0028 }
            throw r3     // Catch:{ all -> 0x0028 }
        L_0x0026:
            monitor-exit(r0)     // Catch:{ all -> 0x0028 }
            return
        L_0x0028:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0028 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.internal.CameraUseCaseAdapter.K(java.util.Collection):void");
    }

    public void M(@Nullable List<CameraEffect> list) {
        synchronized (this.f4554j) {
            this.f4552h = list;
        }
    }

    public void N(@Nullable ViewPort viewPort) {
        synchronized (this.f4554j) {
            this.f4551g = viewPort;
        }
    }

    @NonNull
    public CameraControl b() {
        return this.f4545a.i();
    }

    @NonNull
    public CameraConfig c() {
        CameraConfig cameraConfig;
        synchronized (this.f4554j) {
            cameraConfig = this.f4553i;
        }
        return cameraConfig;
    }

    @NonNull
    public CameraInfo d() {
        return this.f4545a.m();
    }

    public void e(@Nullable CameraConfig cameraConfig) {
        synchronized (this.f4554j) {
            if (cameraConfig == null) {
                cameraConfig = u.a();
            }
            if (!this.f4550f.isEmpty()) {
                if (!this.f4553i.Z().equals(cameraConfig.Z())) {
                    throw new IllegalStateException("Need to unbind all use cases before binding with extension enabled");
                }
            }
            this.f4553i = cameraConfig;
            this.f4545a.e(cameraConfig);
        }
    }

    @NonNull
    public LinkedHashSet<CameraInternal> g() {
        return this.f4546b;
    }

    public void j(boolean z10) {
        this.f4545a.j(z10);
    }

    public void n(@NonNull Collection<UseCase> collection) throws CameraException {
        synchronized (this.f4554j) {
            ArrayList<UseCase> arrayList = new ArrayList<>();
            for (UseCase next : collection) {
                if (this.f4550f.contains(next)) {
                    y1.a(f4544n, "Attempting to attach already attached UseCase");
                } else {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(this.f4550f);
            List<UseCase> emptyList = Collections.emptyList();
            List emptyList2 = Collections.emptyList();
            if (C()) {
                arrayList2.removeAll(this.f4557m);
                arrayList2.addAll(arrayList);
                emptyList = r(arrayList2, new ArrayList(this.f4557m));
                ArrayList arrayList3 = new ArrayList(emptyList);
                arrayList3.removeAll(this.f4557m);
                arrayList.addAll(arrayList3);
                emptyList2 = new ArrayList(this.f4557m);
                emptyList2.removeAll(emptyList);
            }
            Map<UseCase, b> A = A(arrayList, this.f4553i.l(), this.f4548d);
            try {
                ArrayList arrayList4 = new ArrayList(this.f4550f);
                arrayList4.removeAll(emptyList2);
                Map<UseCase, Size> t10 = t(this.f4545a.m(), arrayList, arrayList4, A);
                P(t10, collection);
                O(this.f4552h, collection);
                this.f4557m = emptyList;
                w(emptyList2);
                for (UseCase useCase : arrayList) {
                    b bVar = A.get(useCase);
                    useCase.z(this.f4545a, bVar.f4559a, bVar.f4560b);
                    useCase.N((Size) r.l(t10.get(useCase)));
                }
                this.f4550f.addAll(arrayList);
                if (this.f4555k) {
                    this.f4545a.k(arrayList);
                }
                for (UseCase x10 : arrayList) {
                    x10.x();
                }
            } catch (IllegalArgumentException e10) {
                throw new CameraException(e10.getMessage());
            }
        }
    }

    public boolean o(@NonNull UseCase... useCaseArr) {
        synchronized (this.f4554j) {
            try {
                t(this.f4545a.m(), Arrays.asList(useCaseArr), Collections.emptyList(), A(Arrays.asList(useCaseArr), this.f4553i.l(), this.f4548d));
            } catch (IllegalArgumentException unused) {
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    public void p() {
        synchronized (this.f4554j) {
            if (!this.f4555k) {
                this.f4545a.k(this.f4550f);
                L();
                for (UseCase x10 : this.f4550f) {
                    x10.x();
                }
                this.f4555k = true;
            }
        }
    }

    public void x() {
        synchronized (this.f4554j) {
            if (this.f4555k) {
                this.f4545a.l(new ArrayList(this.f4550f));
                q();
                this.f4555k = false;
            }
        }
    }

    @NonNull
    public a z() {
        return this.f4549e;
    }
}
