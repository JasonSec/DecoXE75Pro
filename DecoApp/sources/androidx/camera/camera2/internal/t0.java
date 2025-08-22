package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.p0;
import androidx.camera.camera2.internal.compat.quirk.g;
import androidx.camera.camera2.internal.compat.workaround.f;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.camera2.interop.j;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraState;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.impl.Timebase;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.m;
import androidx.camera.core.impl.o;
import androidx.camera.core.x3;
import androidx.camera.core.y1;
import androidx.core.util.r;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

@RequiresApi(21)
@OptIn(markerClass = {ExperimentalCamera2Interop.class})
public final class t0 implements b0 {

    /* renamed from: q  reason: collision with root package name */
    private static final String f3386q = "Camera2CameraInfo";

    /* renamed from: e  reason: collision with root package name */
    private final String f3387e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.b0 f3388f;

    /* renamed from: g  reason: collision with root package name */
    private final j f3389g;

    /* renamed from: h  reason: collision with root package name */
    private final Object f3390h = new Object();
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private x f3391i;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private a<Integer> f3392j = null;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private a<x3> f3393k = null;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    private final a<CameraState> f3394l;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private List<Pair<o, Executor>> f3395m = null;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    private final a2 f3396n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    private final m f3397o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    private final p0 f3398p;

    static class a<T> extends d0<T> {

        /* renamed from: n  reason: collision with root package name */
        private LiveData<T> f3399n;

        /* renamed from: o  reason: collision with root package name */
        private final T f3400o;

        a(T t10) {
            this.f3400o = t10;
        }

        public T f() {
            LiveData<T> liveData = this.f3399n;
            return liveData == null ? this.f3400o : liveData.f();
        }

        public <S> void r(@NonNull LiveData<S> liveData, @NonNull g0<? super S> g0Var) {
            throw new UnsupportedOperationException();
        }

        /* access modifiers changed from: package-private */
        public void t(@NonNull LiveData<T> liveData) {
            LiveData<T> liveData2 = this.f3399n;
            if (liveData2 != null) {
                super.s(liveData2);
            }
            this.f3399n = liveData;
            super.r(liveData, new s0(this));
        }
    }

    t0(@NonNull String str, @NonNull p0 p0Var) throws CameraAccessExceptionCompat {
        String str2 = (String) r.l(str);
        this.f3387e = str2;
        this.f3398p = p0Var;
        androidx.camera.camera2.internal.compat.b0 d10 = p0Var.d(str2);
        this.f3388f = d10;
        this.f3389g = new j(this);
        this.f3396n = g.a(str, d10);
        this.f3397o = new g(str, d10);
        this.f3394l = new a<>(CameraState.a(CameraState.Type.CLOSED));
    }

    private void B() {
        C();
    }

    private void C() {
        String str;
        int z10 = z();
        if (z10 == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (z10 == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (z10 == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (z10 == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else if (z10 != 4) {
            str = "Unknown value: " + z10;
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        }
        y1.f(f3386q, "Device Level: " + str);
    }

    /* access modifiers changed from: package-private */
    public void A(@NonNull x xVar) {
        synchronized (this.f3390h) {
            this.f3391i = xVar;
            a<x3> aVar = this.f3393k;
            if (aVar != null) {
                aVar.t(xVar.T().j());
            }
            a<Integer> aVar2 = this.f3392j;
            if (aVar2 != null) {
                aVar2.t(this.f3391i.R().f());
            }
            List<Pair<o, Executor>> list = this.f3395m;
            if (list != null) {
                for (Pair next : list) {
                    this.f3391i.C((Executor) next.second, (o) next.first);
                }
                this.f3395m = null;
            }
        }
        B();
    }

    /* access modifiers changed from: package-private */
    public void D(@NonNull LiveData<CameraState> liveData) {
        this.f3394l.t(liveData);
    }

    @NonNull
    public String b() {
        return this.f3387e;
    }

    public void c(@NonNull Executor executor, @NonNull o oVar) {
        synchronized (this.f3390h) {
            x xVar = this.f3391i;
            if (xVar == null) {
                if (this.f3395m == null) {
                    this.f3395m = new ArrayList();
                }
                this.f3395m.add(new Pair(oVar, executor));
                return;
            }
            xVar.C(executor, oVar);
        }
    }

    @Nullable
    public Integer d() {
        Integer num = (Integer) this.f3388f.a(CameraCharacteristics.LENS_FACING);
        r.l(num);
        int intValue = num.intValue();
        if (intValue != 0) {
            return intValue != 1 ? null : 1;
        }
        return 0;
    }

    @NonNull
    public LiveData<CameraState> f() {
        return this.f3394l;
    }

    public int g() {
        return s(0);
    }

    public boolean h(@NonNull FocusMeteringAction focusMeteringAction) {
        synchronized (this.f3390h) {
            x xVar = this.f3391i;
            if (xVar == null) {
                return false;
            }
            boolean C = xVar.J().C(focusMeteringAction);
            return C;
        }
    }

    public boolean i() {
        return f.c(this.f3388f);
    }

    @NonNull
    public m j() {
        return this.f3397o;
    }

    @NonNull
    public a2 k() {
        return this.f3396n;
    }

    public void l(@NonNull o oVar) {
        synchronized (this.f3390h) {
            x xVar = this.f3391i;
            if (xVar == null) {
                List<Pair<o, Executor>> list = this.f3395m;
                if (list != null) {
                    Iterator<Pair<o, Executor>> it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (it2.next().first == oVar) {
                            it2.remove();
                        }
                    }
                    return;
                }
                return;
            }
            xVar.l0(oVar);
        }
    }

    @NonNull
    public LiveData<Integer> m() {
        synchronized (this.f3390h) {
            x xVar = this.f3391i;
            if (xVar == null) {
                if (this.f3392j == null) {
                    this.f3392j = new a<>(0);
                }
                a<Integer> aVar = this.f3392j;
                return aVar;
            }
            a<Integer> aVar2 = this.f3392j;
            if (aVar2 != null) {
                return aVar2;
            }
            LiveData<Integer> f10 = xVar.R().f();
            return f10;
        }
    }

    public boolean n() {
        return o4.a(this.f3388f, 4);
    }

    @NonNull
    public androidx.camera.core.g0 o() {
        synchronized (this.f3390h) {
            x xVar = this.f3391i;
            if (xVar == null) {
                androidx.camera.core.g0 e10 = l2.e(this.f3388f);
                return e10;
            }
            androidx.camera.core.g0 f10 = xVar.I().f();
            return f10;
        }
    }

    @NonNull
    public Timebase p() {
        Integer num = (Integer) this.f3388f.a(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE);
        r.l(num);
        return num.intValue() != 1 ? Timebase.UPTIME : Timebase.REALTIME;
    }

    @NonNull
    public String r() {
        return z() == 2 ? CameraInfo.f3603c : CameraInfo.f3602b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0013, code lost:
        if (1 == r1.intValue()) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int s(int r4) {
        /*
            r3 = this;
            int r0 = r3.y()
            int r4 = androidx.camera.core.impl.utils.d.c(r4)
            java.lang.Integer r1 = r3.d()
            if (r1 == 0) goto L_0x0016
            int r1 = r1.intValue()
            r2 = 1
            if (r2 != r1) goto L_0x0016
            goto L_0x0017
        L_0x0016:
            r2 = 0
        L_0x0017:
            int r4 = androidx.camera.core.impl.utils.d.b(r4, r0, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.t0.s(int):int");
    }

    public boolean t() {
        return n();
    }

    @NonNull
    public LiveData<x3> u() {
        synchronized (this.f3390h) {
            x xVar = this.f3391i;
            if (xVar == null) {
                if (this.f3393k == null) {
                    this.f3393k = new a<>(g4.h(this.f3388f));
                }
                a<x3> aVar = this.f3393k;
                return aVar;
            }
            a<x3> aVar2 = this.f3393k;
            if (aVar2 != null) {
                return aVar2;
            }
            LiveData<x3> j10 = xVar.T().j();
            return j10;
        }
    }

    @NonNull
    public j v() {
        return this.f3389g;
    }

    @NonNull
    public androidx.camera.camera2.internal.compat.b0 w() {
        return this.f3388f;
    }

    @NonNull
    public Map<String, CameraCharacteristics> x() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(this.f3387e, this.f3388f.d());
        for (String next : this.f3388f.b()) {
            if (!Objects.equals(next, this.f3387e)) {
                try {
                    linkedHashMap.put(next, this.f3398p.d(next).d());
                } catch (CameraAccessExceptionCompat e10) {
                    y1.d(f3386q, "Failed to get CameraCharacteristics for cameraId " + next, e10);
                }
            }
        }
        return linkedHashMap;
    }

    /* access modifiers changed from: package-private */
    public int y() {
        Integer num = (Integer) this.f3388f.a(CameraCharacteristics.SENSOR_ORIENTATION);
        r.l(num);
        return num.intValue();
    }

    /* access modifiers changed from: package-private */
    public int z() {
        Integer num = (Integer) this.f3388f.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        r.l(num);
        return num.intValue();
    }
}
