package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.u;
import okio.c;
import okio.e;

public final class d0 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    final b0 f93363a;

    /* renamed from: b  reason: collision with root package name */
    final Protocol f93364b;

    /* renamed from: c  reason: collision with root package name */
    final int f93365c;

    /* renamed from: d  reason: collision with root package name */
    final String f93366d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    final t f93367e;

    /* renamed from: f  reason: collision with root package name */
    final u f93368f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    final e0 f93369g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    final d0 f93370h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    final d0 f93371i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    final d0 f93372j;

    /* renamed from: k  reason: collision with root package name */
    final long f93373k;

    /* renamed from: l  reason: collision with root package name */
    final long f93374l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private volatile d f93375m;

    public static class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        b0 f93376a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        Protocol f93377b;

        /* renamed from: c  reason: collision with root package name */
        int f93378c;

        /* renamed from: d  reason: collision with root package name */
        String f93379d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        t f93380e;

        /* renamed from: f  reason: collision with root package name */
        u.a f93381f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        e0 f93382g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        d0 f93383h;
        @Nullable

        /* renamed from: i  reason: collision with root package name */
        d0 f93384i;
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        d0 f93385j;

        /* renamed from: k  reason: collision with root package name */
        long f93386k;

        /* renamed from: l  reason: collision with root package name */
        long f93387l;

        public a() {
            this.f93378c = -1;
            this.f93381f = new u.a();
        }

        a(d0 d0Var) {
            this.f93378c = -1;
            this.f93376a = d0Var.f93363a;
            this.f93377b = d0Var.f93364b;
            this.f93378c = d0Var.f93365c;
            this.f93379d = d0Var.f93366d;
            this.f93380e = d0Var.f93367e;
            this.f93381f = d0Var.f93368f.i();
            this.f93382g = d0Var.f93369g;
            this.f93383h = d0Var.f93370h;
            this.f93384i = d0Var.f93371i;
            this.f93385j = d0Var.f93372j;
            this.f93386k = d0Var.f93373k;
            this.f93387l = d0Var.f93374l;
        }

        private void e(d0 d0Var) {
            if (d0Var.f93369g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        private void f(String str, d0 d0Var) {
            if (d0Var.f93369g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            } else if (d0Var.f93370h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            } else if (d0Var.f93371i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            } else if (d0Var.f93372j != null) {
                throw new IllegalArgumentException(str + ".priorResponse != null");
            }
        }

        public a a(String str, String str2) {
            this.f93381f.b(str, str2);
            return this;
        }

        public a b(@Nullable e0 e0Var) {
            this.f93382g = e0Var;
            return this;
        }

        public d0 c() {
            if (this.f93376a == null) {
                throw new IllegalStateException("request == null");
            } else if (this.f93377b == null) {
                throw new IllegalStateException("protocol == null");
            } else if (this.f93378c < 0) {
                throw new IllegalStateException("code < 0: " + this.f93378c);
            } else if (this.f93379d != null) {
                return new d0(this);
            } else {
                throw new IllegalStateException("message == null");
            }
        }

        public a d(@Nullable d0 d0Var) {
            if (d0Var != null) {
                f("cacheResponse", d0Var);
            }
            this.f93384i = d0Var;
            return this;
        }

        public a g(int i10) {
            this.f93378c = i10;
            return this;
        }

        public a h(@Nullable t tVar) {
            this.f93380e = tVar;
            return this;
        }

        public a i(String str, String str2) {
            this.f93381f.k(str, str2);
            return this;
        }

        public a j(u uVar) {
            this.f93381f = uVar.i();
            return this;
        }

        public a k(String str) {
            this.f93379d = str;
            return this;
        }

        public a l(@Nullable d0 d0Var) {
            if (d0Var != null) {
                f("networkResponse", d0Var);
            }
            this.f93383h = d0Var;
            return this;
        }

        public a m(@Nullable d0 d0Var) {
            if (d0Var != null) {
                e(d0Var);
            }
            this.f93385j = d0Var;
            return this;
        }

        public a n(Protocol protocol) {
            this.f93377b = protocol;
            return this;
        }

        public a o(long j10) {
            this.f93387l = j10;
            return this;
        }

        public a p(String str) {
            this.f93381f.j(str);
            return this;
        }

        public a q(b0 b0Var) {
            this.f93376a = b0Var;
            return this;
        }

        public a r(long j10) {
            this.f93386k = j10;
            return this;
        }
    }

    d0(a aVar) {
        this.f93363a = aVar.f93376a;
        this.f93364b = aVar.f93377b;
        this.f93365c = aVar.f93378c;
        this.f93366d = aVar.f93379d;
        this.f93367e = aVar.f93380e;
        this.f93368f = aVar.f93381f.h();
        this.f93369g = aVar.f93382g;
        this.f93370h = aVar.f93383h;
        this.f93371i = aVar.f93384i;
        this.f93372j = aVar.f93385j;
        this.f93373k = aVar.f93386k;
        this.f93374l = aVar.f93387l;
    }

    @Nullable
    public d0 A() {
        return this.f93370h;
    }

    public a B() {
        return new a(this);
    }

    public e0 C(long j10) throws IOException {
        e x10 = this.f93369g.x();
        x10.request(j10);
        c e10 = x10.buffer().clone();
        if (e10.x1() > j10) {
            c cVar = new c();
            cVar.R0(e10, j10);
            e10.a();
            e10 = cVar;
        }
        return e0.l(this.f93369g.j(), e10.x1(), e10);
    }

    @Nullable
    public d0 D() {
        return this.f93372j;
    }

    public Protocol F() {
        return this.f93364b;
    }

    public long I() {
        return this.f93374l;
    }

    public b0 M() {
        return this.f93363a;
    }

    public long N() {
        return this.f93373k;
    }

    @Nullable
    public e0 a() {
        return this.f93369g;
    }

    public d c() {
        d dVar = this.f93375m;
        if (dVar != null) {
            return dVar;
        }
        d m10 = d.m(this.f93368f);
        this.f93375m = m10;
        return m10;
    }

    public void close() {
        e0 e0Var = this.f93369g;
        if (e0Var != null) {
            e0Var.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    @Nullable
    public d0 e() {
        return this.f93371i;
    }

    public List<h> g() {
        String str;
        int i10 = this.f93365c;
        if (i10 == 401) {
            str = "WWW-Authenticate";
        } else if (i10 != 407) {
            return Collections.emptyList();
        } else {
            str = "Proxy-Authenticate";
        }
        return okhttp3.internal.http.e.g(r(), str);
    }

    public int h() {
        return this.f93365c;
    }

    @Nullable
    public t j() {
        return this.f93367e;
    }

    @Nullable
    public String l(String str) {
        return m(str, (String) null);
    }

    @Nullable
    public String m(String str, @Nullable String str2) {
        String d10 = this.f93368f.d(str);
        return d10 != null ? d10 : str2;
    }

    public List<String> q(String str) {
        return this.f93368f.o(str);
    }

    public u r() {
        return this.f93368f;
    }

    public String toString() {
        return "Response{protocol=" + this.f93364b + ", code=" + this.f93365c + ", message=" + this.f93366d + ", url=" + this.f93363a.k() + '}';
    }

    public boolean x() {
        int i10 = this.f93365c;
        if (i10 == 307 || i10 == 308) {
            return true;
        }
        switch (i10) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    public boolean y() {
        int i10 = this.f93365c;
        return i10 >= 200 && i10 < 300;
    }

    public String z() {
        return this.f93366d;
    }
}
