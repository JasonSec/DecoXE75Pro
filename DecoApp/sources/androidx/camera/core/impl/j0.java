package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.Config;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RequiresApi(21)
public final class j0 {

    /* renamed from: h  reason: collision with root package name */
    public static final int f4263h = -1;

    /* renamed from: i  reason: collision with root package name */
    public static final Config.a<Integer> f4264i = Config.a.a("camerax.core.captureConfig.rotation", Integer.TYPE);

    /* renamed from: j  reason: collision with root package name */
    public static final Config.a<Integer> f4265j = Config.a.a("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* renamed from: a  reason: collision with root package name */
    final List<DeferrableSurface> f4266a;

    /* renamed from: b  reason: collision with root package name */
    final Config f4267b;

    /* renamed from: c  reason: collision with root package name */
    final int f4268c;

    /* renamed from: d  reason: collision with root package name */
    final List<o> f4269d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f4270e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final j2 f4271f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final q f4272g;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Set<DeferrableSurface> f4273a;

        /* renamed from: b  reason: collision with root package name */
        private q1 f4274b;

        /* renamed from: c  reason: collision with root package name */
        private int f4275c;

        /* renamed from: d  reason: collision with root package name */
        private List<o> f4276d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f4277e;

        /* renamed from: f  reason: collision with root package name */
        private t1 f4278f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private q f4279g;

        public a() {
            this.f4273a = new HashSet();
            this.f4274b = r1.k0();
            this.f4275c = -1;
            this.f4276d = new ArrayList();
            this.f4277e = false;
            this.f4278f = t1.g();
        }

        private a(j0 j0Var) {
            HashSet hashSet = new HashSet();
            this.f4273a = hashSet;
            this.f4274b = r1.k0();
            this.f4275c = -1;
            this.f4276d = new ArrayList();
            this.f4277e = false;
            this.f4278f = t1.g();
            hashSet.addAll(j0Var.f4266a);
            this.f4274b = r1.l0(j0Var.f4267b);
            this.f4275c = j0Var.f4268c;
            this.f4276d.addAll(j0Var.b());
            this.f4277e = j0Var.h();
            this.f4278f = t1.h(j0Var.f());
        }

        @NonNull
        public static a j(@NonNull o2<?> o2Var) {
            b r10 = o2Var.r((b) null);
            if (r10 != null) {
                a aVar = new a();
                r10.a(o2Var, aVar);
                return aVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + o2Var.w(o2Var.toString()));
        }

        @NonNull
        public static a k(@NonNull j0 j0Var) {
            return new a(j0Var);
        }

        public void a(@NonNull Collection<o> collection) {
            for (o c10 : collection) {
                c(c10);
            }
        }

        public void b(@NonNull j2 j2Var) {
            this.f4278f.f(j2Var);
        }

        public void c(@NonNull o oVar) {
            if (!this.f4276d.contains(oVar)) {
                this.f4276d.add(oVar);
            }
        }

        public <T> void d(@NonNull Config.a<T> aVar, @NonNull T t10) {
            this.f4274b.t(aVar, t10);
        }

        public void e(@NonNull Config config) {
            for (Config.a next : config.g()) {
                Object i10 = this.f4274b.i(next, null);
                Object c10 = config.c(next);
                if (i10 instanceof p1) {
                    ((p1) i10).a(((p1) c10).c());
                } else {
                    if (c10 instanceof p1) {
                        c10 = ((p1) c10).clone();
                    }
                    this.f4274b.q(next, config.j(next), c10);
                }
            }
        }

        public void f(@NonNull DeferrableSurface deferrableSurface) {
            this.f4273a.add(deferrableSurface);
        }

        public void g(@NonNull String str, @NonNull Object obj) {
            this.f4278f.i(str, obj);
        }

        @NonNull
        public j0 h() {
            return new j0(new ArrayList(this.f4273a), w1.i0(this.f4274b), this.f4275c, this.f4276d, this.f4277e, j2.c(this.f4278f), this.f4279g);
        }

        public void i() {
            this.f4273a.clear();
        }

        @NonNull
        public Config l() {
            return this.f4274b;
        }

        @NonNull
        public Set<DeferrableSurface> m() {
            return this.f4273a;
        }

        @Nullable
        public Object n(@NonNull String str) {
            return this.f4278f.d(str);
        }

        public int o() {
            return this.f4275c;
        }

        public boolean p() {
            return this.f4277e;
        }

        public boolean q(@NonNull o oVar) {
            return this.f4276d.remove(oVar);
        }

        public void r(@NonNull DeferrableSurface deferrableSurface) {
            this.f4273a.remove(deferrableSurface);
        }

        public void s(@NonNull q qVar) {
            this.f4279g = qVar;
        }

        public void t(@NonNull Config config) {
            this.f4274b = r1.l0(config);
        }

        public void u(int i10) {
            this.f4275c = i10;
        }

        public void v(boolean z10) {
            this.f4277e = z10;
        }
    }

    public interface b {
        void a(@NonNull o2<?> o2Var, @NonNull a aVar);
    }

    j0(List<DeferrableSurface> list, Config config, int i10, List<o> list2, boolean z10, @NonNull j2 j2Var, @Nullable q qVar) {
        this.f4266a = list;
        this.f4267b = config;
        this.f4268c = i10;
        this.f4269d = Collections.unmodifiableList(list2);
        this.f4270e = z10;
        this.f4271f = j2Var;
        this.f4272g = qVar;
    }

    @NonNull
    public static j0 a() {
        return new a().h();
    }

    @NonNull
    public List<o> b() {
        return this.f4269d;
    }

    @Nullable
    public q c() {
        return this.f4272g;
    }

    @NonNull
    public Config d() {
        return this.f4267b;
    }

    @NonNull
    public List<DeferrableSurface> e() {
        return Collections.unmodifiableList(this.f4266a);
    }

    @NonNull
    public j2 f() {
        return this.f4271f;
    }

    public int g() {
        return this.f4268c;
    }

    public boolean h() {
        return this.f4270e;
    }
}
