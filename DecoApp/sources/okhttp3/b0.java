package okhttp3;

import java.net.URL;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.internal.c;
import okhttp3.internal.http.f;
import okhttp3.u;

public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    final v f93279a;

    /* renamed from: b  reason: collision with root package name */
    final String f93280b;

    /* renamed from: c  reason: collision with root package name */
    final u f93281c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    final c0 f93282d;

    /* renamed from: e  reason: collision with root package name */
    final Map<Class<?>, Object> f93283e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private volatile d f93284f;

    public static class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        v f93285a;

        /* renamed from: b  reason: collision with root package name */
        String f93286b;

        /* renamed from: c  reason: collision with root package name */
        u.a f93287c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        c0 f93288d;

        /* renamed from: e  reason: collision with root package name */
        Map<Class<?>, Object> f93289e;

        public a() {
            this.f93289e = Collections.emptyMap();
            this.f93286b = "GET";
            this.f93287c = new u.a();
        }

        a(b0 b0Var) {
            this.f93289e = Collections.emptyMap();
            this.f93285a = b0Var.f93279a;
            this.f93286b = b0Var.f93280b;
            this.f93288d = b0Var.f93282d;
            this.f93289e = b0Var.f93283e.isEmpty() ? Collections.emptyMap() : new LinkedHashMap<>(b0Var.f93283e);
            this.f93287c = b0Var.f93281c.i();
        }

        public a a(String str, String str2) {
            this.f93287c.b(str, str2);
            return this;
        }

        public b0 b() {
            if (this.f93285a != null) {
                return new b0(this);
            }
            throw new IllegalStateException("url == null");
        }

        public a c(d dVar) {
            String dVar2 = dVar.toString();
            return dVar2.isEmpty() ? n("Cache-Control") : h("Cache-Control", dVar2);
        }

        public a d() {
            return e(c.f93485d);
        }

        public a e(@Nullable c0 c0Var) {
            return j(kl.c.f87122e, c0Var);
        }

        public a f() {
            return j("GET", (c0) null);
        }

        public a g() {
            return j(kl.c.f87119b, (c0) null);
        }

        public a h(String str, String str2) {
            this.f93287c.k(str, str2);
            return this;
        }

        public a i(u uVar) {
            this.f93287c = uVar.i();
            return this;
        }

        public a j(String str, @Nullable c0 c0Var) {
            if (str == null) {
                throw new NullPointerException("method == null");
            } else if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            } else if (c0Var != null && !f.b(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            } else if (c0Var != null || !f.e(str)) {
                this.f93286b = str;
                this.f93288d = c0Var;
                return this;
            } else {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
        }

        public a k(c0 c0Var) {
            return j("PATCH", c0Var);
        }

        public a l(c0 c0Var) {
            return j("POST", c0Var);
        }

        public a m(c0 c0Var) {
            return j("PUT", c0Var);
        }

        public a n(String str) {
            this.f93287c.j(str);
            return this;
        }

        public <T> a o(Class<? super T> cls, @Nullable T t10) {
            if (cls != null) {
                if (t10 == null) {
                    this.f93289e.remove(cls);
                } else {
                    if (this.f93289e.isEmpty()) {
                        this.f93289e = new LinkedHashMap();
                    }
                    this.f93289e.put(cls, cls.cast(t10));
                }
                return this;
            }
            throw new NullPointerException("type == null");
        }

        public a p(@Nullable Object obj) {
            return o(Object.class, obj);
        }

        public a q(String str) {
            StringBuilder sb2;
            int i10;
            if (str != null) {
                if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                    sb2 = new StringBuilder();
                    sb2.append("http:");
                    i10 = 3;
                } else {
                    if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                        sb2 = new StringBuilder();
                        sb2.append("https:");
                        i10 = 4;
                    }
                    return s(v.m(str));
                }
                sb2.append(str.substring(i10));
                str = sb2.toString();
                return s(v.m(str));
            }
            throw new NullPointerException("url == null");
        }

        public a r(URL url) {
            if (url != null) {
                return s(v.m(url.toString()));
            }
            throw new NullPointerException("url == null");
        }

        public a s(v vVar) {
            if (vVar != null) {
                this.f93285a = vVar;
                return this;
            }
            throw new NullPointerException("url == null");
        }
    }

    b0(a aVar) {
        this.f93279a = aVar.f93285a;
        this.f93280b = aVar.f93286b;
        this.f93281c = aVar.f93287c.h();
        this.f93282d = aVar.f93288d;
        this.f93283e = c.w(aVar.f93289e);
    }

    @Nullable
    public c0 a() {
        return this.f93282d;
    }

    public d b() {
        d dVar = this.f93284f;
        if (dVar != null) {
            return dVar;
        }
        d m10 = d.m(this.f93281c);
        this.f93284f = m10;
        return m10;
    }

    @Nullable
    public String c(String str) {
        return this.f93281c.d(str);
    }

    public List<String> d(String str) {
        return this.f93281c.o(str);
    }

    public u e() {
        return this.f93281c;
    }

    public boolean f() {
        return this.f93279a.q();
    }

    public String g() {
        return this.f93280b;
    }

    public a h() {
        return new a(this);
    }

    @Nullable
    public Object i() {
        return j(Object.class);
    }

    @Nullable
    public <T> T j(Class<? extends T> cls) {
        return cls.cast(this.f93283e.get(cls));
    }

    public v k() {
        return this.f93279a;
    }

    public String toString() {
        return "Request{method=" + this.f93280b + ", url=" + this.f93279a + ", tags=" + this.f93283e + '}';
    }
}
