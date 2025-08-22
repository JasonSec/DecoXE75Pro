package androidx.camera.core.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.j0;
import androidx.camera.core.y1;
import com.google.auto.value.AutoValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@RequiresApi(21)
public final class SessionConfig {

    /* renamed from: a  reason: collision with root package name */
    private final List<e> f4158a;

    /* renamed from: b  reason: collision with root package name */
    private final List<CameraDevice.StateCallback> f4159b;

    /* renamed from: c  reason: collision with root package name */
    private final List<CameraCaptureSession.StateCallback> f4160c;

    /* renamed from: d  reason: collision with root package name */
    private final List<o> f4161d;

    /* renamed from: e  reason: collision with root package name */
    private final List<c> f4162e;

    /* renamed from: f  reason: collision with root package name */
    private final j0 f4163f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private InputConfiguration f4164g;

    public enum SessionError {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    static class a {

        /* renamed from: a  reason: collision with root package name */
        final Set<e> f4165a = new LinkedHashSet();

        /* renamed from: b  reason: collision with root package name */
        final j0.a f4166b = new j0.a();

        /* renamed from: c  reason: collision with root package name */
        final List<CameraDevice.StateCallback> f4167c = new ArrayList();

        /* renamed from: d  reason: collision with root package name */
        final List<CameraCaptureSession.StateCallback> f4168d = new ArrayList();

        /* renamed from: e  reason: collision with root package name */
        final List<c> f4169e = new ArrayList();

        /* renamed from: f  reason: collision with root package name */
        final List<o> f4170f = new ArrayList();
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        InputConfiguration f4171g;

        a() {
        }
    }

    public static class b extends a {
        @NonNull
        public static b q(@NonNull o2<?> o2Var) {
            d d02 = o2Var.d0((d) null);
            if (d02 != null) {
                b bVar = new b();
                d02.a(o2Var, bVar);
                return bVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + o2Var.w(o2Var.toString()));
        }

        @NonNull
        public b a(@NonNull Collection<o> collection) {
            for (o next : collection) {
                this.f4166b.c(next);
                if (!this.f4170f.contains(next)) {
                    this.f4170f.add(next);
                }
            }
            return this;
        }

        @NonNull
        public b b(@NonNull Collection<CameraDevice.StateCallback> collection) {
            for (CameraDevice.StateCallback f10 : collection) {
                f(f10);
            }
            return this;
        }

        @NonNull
        public b c(@NonNull Collection<o> collection) {
            this.f4166b.a(collection);
            return this;
        }

        @NonNull
        public b d(@NonNull List<CameraCaptureSession.StateCallback> list) {
            for (CameraCaptureSession.StateCallback l10 : list) {
                l(l10);
            }
            return this;
        }

        @NonNull
        public b e(@NonNull o oVar) {
            this.f4166b.c(oVar);
            if (!this.f4170f.contains(oVar)) {
                this.f4170f.add(oVar);
            }
            return this;
        }

        @NonNull
        public b f(@NonNull CameraDevice.StateCallback stateCallback) {
            if (this.f4167c.contains(stateCallback)) {
                return this;
            }
            this.f4167c.add(stateCallback);
            return this;
        }

        @NonNull
        public b g(@NonNull c cVar) {
            this.f4169e.add(cVar);
            return this;
        }

        @NonNull
        public b h(@NonNull Config config) {
            this.f4166b.e(config);
            return this;
        }

        @NonNull
        public b i(@NonNull DeferrableSurface deferrableSurface) {
            this.f4165a.add(e.a(deferrableSurface).a());
            return this;
        }

        @NonNull
        public b j(@NonNull e eVar) {
            this.f4165a.add(eVar);
            this.f4166b.f(eVar.d());
            for (DeferrableSurface f10 : eVar.c()) {
                this.f4166b.f(f10);
            }
            return this;
        }

        @NonNull
        public b k(@NonNull o oVar) {
            this.f4166b.c(oVar);
            return this;
        }

        @NonNull
        public b l(@NonNull CameraCaptureSession.StateCallback stateCallback) {
            if (this.f4168d.contains(stateCallback)) {
                return this;
            }
            this.f4168d.add(stateCallback);
            return this;
        }

        @NonNull
        public b m(@NonNull DeferrableSurface deferrableSurface) {
            this.f4165a.add(e.a(deferrableSurface).a());
            this.f4166b.f(deferrableSurface);
            return this;
        }

        @NonNull
        public b n(@NonNull String str, @NonNull Object obj) {
            this.f4166b.g(str, obj);
            return this;
        }

        @NonNull
        public SessionConfig o() {
            return new SessionConfig(new ArrayList(this.f4165a), this.f4167c, this.f4168d, this.f4170f, this.f4169e, this.f4166b.h(), this.f4171g);
        }

        @NonNull
        public b p() {
            this.f4165a.clear();
            this.f4166b.i();
            return this;
        }

        @NonNull
        public List<o> r() {
            return Collections.unmodifiableList(this.f4170f);
        }

        public boolean s(@NonNull o oVar) {
            return this.f4166b.q(oVar) || this.f4170f.remove(oVar);
        }

        @NonNull
        public b t(@NonNull DeferrableSurface deferrableSurface) {
            e eVar;
            Iterator<e> it2 = this.f4165a.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    eVar = null;
                    break;
                }
                eVar = it2.next();
                if (eVar.d().equals(deferrableSurface)) {
                    break;
                }
            }
            if (eVar != null) {
                this.f4165a.remove(eVar);
            }
            this.f4166b.r(deferrableSurface);
            return this;
        }

        @NonNull
        public b u(@NonNull Config config) {
            this.f4166b.t(config);
            return this;
        }

        @NonNull
        public b v(@Nullable InputConfiguration inputConfiguration) {
            this.f4171g = inputConfiguration;
            return this;
        }

        @NonNull
        public b w(int i10) {
            this.f4166b.u(i10);
            return this;
        }
    }

    public interface c {
        void a(@NonNull SessionConfig sessionConfig, @NonNull SessionError sessionError);
    }

    public interface d {
        void a(@NonNull o2<?> o2Var, @NonNull b bVar);
    }

    @AutoValue
    public static abstract class e {

        /* renamed from: a  reason: collision with root package name */
        public static final int f4172a = -1;

        @AutoValue.Builder
        public static abstract class a {
            @NonNull
            public abstract e a();

            @NonNull
            public abstract a b(@Nullable String str);

            @NonNull
            public abstract a c(@NonNull List<DeferrableSurface> list);

            @NonNull
            public abstract a d(@NonNull DeferrableSurface deferrableSurface);

            @NonNull
            public abstract a e(int i10);
        }

        @NonNull
        public static a a(@NonNull DeferrableSurface deferrableSurface) {
            return new i.b().d(deferrableSurface).c(Collections.emptyList()).b((String) null).e(-1);
        }

        @Nullable
        public abstract String b();

        @NonNull
        public abstract List<DeferrableSurface> c();

        @NonNull
        public abstract DeferrableSurface d();

        public abstract int e();
    }

    public static final class f extends a {

        /* renamed from: k  reason: collision with root package name */
        private static final List<Integer> f4173k = Arrays.asList(new Integer[]{1, 5, 3});

        /* renamed from: l  reason: collision with root package name */
        private static final String f4174l = "ValidatingBuilder";

        /* renamed from: h  reason: collision with root package name */
        private final androidx.camera.core.internal.compat.workaround.c f4175h = new androidx.camera.core.internal.compat.workaround.c();

        /* renamed from: i  reason: collision with root package name */
        private boolean f4176i = true;

        /* renamed from: j  reason: collision with root package name */
        private boolean f4177j = false;

        private List<DeferrableSurface> e() {
            ArrayList arrayList = new ArrayList();
            for (e next : this.f4165a) {
                arrayList.add(next.d());
                for (DeferrableSurface add : next.c()) {
                    arrayList.add(add);
                }
            }
            return arrayList;
        }

        private int g(int i10, int i11) {
            List<Integer> list = f4173k;
            return list.indexOf(Integer.valueOf(i10)) >= list.indexOf(Integer.valueOf(i11)) ? i10 : i11;
        }

        public void a(@NonNull SessionConfig sessionConfig) {
            j0 h10 = sessionConfig.h();
            if (h10.g() != -1) {
                this.f4177j = true;
                this.f4166b.u(g(h10.g(), this.f4166b.o()));
            }
            this.f4166b.b(sessionConfig.h().f());
            this.f4167c.addAll(sessionConfig.b());
            this.f4168d.addAll(sessionConfig.i());
            this.f4166b.a(sessionConfig.g());
            this.f4170f.addAll(sessionConfig.j());
            this.f4169e.addAll(sessionConfig.c());
            if (sessionConfig.e() != null) {
                this.f4171g = sessionConfig.e();
            }
            this.f4165a.addAll(sessionConfig.f());
            this.f4166b.m().addAll(h10.e());
            if (!e().containsAll(this.f4166b.m())) {
                y1.a(f4174l, "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.f4176i = false;
            }
            this.f4166b.e(h10.d());
        }

        public <T> void b(@NonNull Config.a<T> aVar, @NonNull T t10) {
            this.f4166b.d(aVar, t10);
        }

        @NonNull
        public SessionConfig c() {
            if (this.f4176i) {
                ArrayList arrayList = new ArrayList(this.f4165a);
                this.f4175h.d(arrayList);
                return new SessionConfig(arrayList, this.f4167c, this.f4168d, this.f4170f, this.f4169e, this.f4166b.h(), this.f4171g);
            }
            throw new IllegalArgumentException("Unsupported session configuration combination");
        }

        public void d() {
            this.f4165a.clear();
            this.f4166b.i();
        }

        public boolean f() {
            return this.f4177j && this.f4176i;
        }
    }

    SessionConfig(List<e> list, List<CameraDevice.StateCallback> list2, List<CameraCaptureSession.StateCallback> list3, List<o> list4, List<c> list5, j0 j0Var, @Nullable InputConfiguration inputConfiguration) {
        this.f4158a = list;
        this.f4159b = Collections.unmodifiableList(list2);
        this.f4160c = Collections.unmodifiableList(list3);
        this.f4161d = Collections.unmodifiableList(list4);
        this.f4162e = Collections.unmodifiableList(list5);
        this.f4163f = j0Var;
        this.f4164g = inputConfiguration;
    }

    @NonNull
    public static SessionConfig a() {
        return new SessionConfig(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new ArrayList(0), new j0.a().h(), (InputConfiguration) null);
    }

    @NonNull
    public List<CameraDevice.StateCallback> b() {
        return this.f4159b;
    }

    @NonNull
    public List<c> c() {
        return this.f4162e;
    }

    @NonNull
    public Config d() {
        return this.f4163f.d();
    }

    @Nullable
    public InputConfiguration e() {
        return this.f4164g;
    }

    @NonNull
    public List<e> f() {
        return this.f4158a;
    }

    @NonNull
    public List<o> g() {
        return this.f4163f.b();
    }

    @NonNull
    public j0 h() {
        return this.f4163f;
    }

    @NonNull
    public List<CameraCaptureSession.StateCallback> i() {
        return this.f4160c;
    }

    @NonNull
    public List<o> j() {
        return this.f4161d;
    }

    @NonNull
    public List<DeferrableSurface> k() {
        ArrayList arrayList = new ArrayList();
        for (e next : this.f4158a) {
            arrayList.add(next.d());
            for (DeferrableSurface add : next.c()) {
                arrayList.add(add);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int l() {
        return this.f4163f.g();
    }
}
