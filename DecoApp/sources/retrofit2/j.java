package retrofit2;

import java.io.IOException;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.e0;
import okhttp3.f;
import okhttp3.x;
import okio.h;
import okio.o;
import okio.y;

final class j<T> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final r f103742a;

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f103743b;

    /* renamed from: c  reason: collision with root package name */
    private final e.a f103744c;

    /* renamed from: d  reason: collision with root package name */
    private final f<e0, T> f103745d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f103746e;
    @GuardedBy("this")
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private e f103747f;
    @GuardedBy("this")
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Throwable f103748g;
    @GuardedBy("this")

    /* renamed from: h  reason: collision with root package name */
    private boolean f103749h;

    class a implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f103750a;

        a(d dVar) {
            this.f103750a = dVar;
        }

        private void a(Throwable th2) {
            try {
                this.f103750a.a(j.this, th2);
            } catch (Throwable th3) {
                v.t(th3);
                th3.printStackTrace();
            }
        }

        public void c(e eVar, IOException iOException) {
            a(iOException);
        }

        public void d(e eVar, d0 d0Var) {
            try {
                try {
                    this.f103750a.b(j.this, j.this.d(d0Var));
                } catch (Throwable th2) {
                    v.t(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                v.t(th3);
                a(th3);
            }
        }
    }

    static final class b extends e0 {

        /* renamed from: b  reason: collision with root package name */
        private final e0 f103752b;

        /* renamed from: c  reason: collision with root package name */
        private final okio.e f103753c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        IOException f103754d;

        class a extends h {
            a(y yVar) {
                super(yVar);
            }

            public long J3(okio.c cVar, long j10) throws IOException {
                try {
                    return super.J3(cVar, j10);
                } catch (IOException e10) {
                    b.this.f103754d = e10;
                    throw e10;
                }
            }
        }

        b(e0 e0Var) {
            this.f103752b = e0Var;
            this.f103753c = o.d(new a(e0Var.x()));
        }

        public void close() {
            this.f103752b.close();
        }

        public long h() {
            return this.f103752b.h();
        }

        public x j() {
            return this.f103752b.j();
        }

        public okio.e x() {
            return this.f103753c;
        }

        /* access modifiers changed from: package-private */
        public void z() throws IOException {
            IOException iOException = this.f103754d;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    static final class c extends e0 {
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final x f103756b;

        /* renamed from: c  reason: collision with root package name */
        private final long f103757c;

        c(@Nullable x xVar, long j10) {
            this.f103756b = xVar;
            this.f103757c = j10;
        }

        public long h() {
            return this.f103757c;
        }

        public x j() {
            return this.f103756b;
        }

        public okio.e x() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    j(r rVar, Object[] objArr, e.a aVar, f<e0, T> fVar) {
        this.f103742a = rVar;
        this.f103743b = objArr;
        this.f103744c = aVar;
        this.f103745d = fVar;
    }

    private e b() throws IOException {
        e a10 = this.f103744c.a(this.f103742a.a(this.f103743b));
        if (a10 != null) {
            return a10;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    /* renamed from: a */
    public j<T> clone() {
        return new j<>(this.f103742a, this.f103743b, this.f103744c, this.f103745d);
    }

    public synchronized boolean b0() {
        return this.f103749h;
    }

    public void cancel() {
        e eVar;
        this.f103746e = true;
        synchronized (this) {
            eVar = this.f103747f;
        }
        if (eVar != null) {
            eVar.cancel();
        }
    }

    /* access modifiers changed from: package-private */
    public s<T> d(d0 d0Var) throws IOException {
        e0 a10 = d0Var.a();
        d0 c10 = d0Var.B().b(new c(a10.j(), a10.h())).c();
        int h10 = c10.h();
        if (h10 < 200 || h10 >= 300) {
            try {
                return s.d(v.a(a10), c10);
            } finally {
                a10.close();
            }
        } else if (h10 == 204 || h10 == 205) {
            a10.close();
            return s.m(null, c10);
        } else {
            b bVar = new b(a10);
            try {
                return s.m(this.f103745d.convert(bVar), c10);
            } catch (RuntimeException e10) {
                bVar.z();
                throw e10;
            }
        }
    }

    public s<T> execute() throws IOException {
        e eVar;
        synchronized (this) {
            if (!this.f103749h) {
                this.f103749h = true;
                Throwable th2 = this.f103748g;
                if (th2 == null) {
                    eVar = this.f103747f;
                    if (eVar == null) {
                        try {
                            eVar = b();
                            this.f103747f = eVar;
                        } catch (IOException | Error | RuntimeException e10) {
                            v.t(e10);
                            this.f103748g = e10;
                            throw e10;
                        }
                    }
                } else if (th2 instanceof IOException) {
                    throw ((IOException) th2);
                } else if (th2 instanceof RuntimeException) {
                    throw ((RuntimeException) th2);
                } else {
                    throw ((Error) th2);
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.f103746e) {
            eVar.cancel();
        }
        return d(eVar.execute());
    }

    public synchronized b0 m() {
        e eVar = this.f103747f;
        if (eVar != null) {
            return eVar.m();
        }
        Throwable th2 = this.f103748g;
        if (th2 == null) {
            try {
                e b10 = b();
                this.f103747f = b10;
                return b10.m();
            } catch (RuntimeException e10) {
                e = e10;
                v.t(e);
                this.f103748g = e;
                throw e;
            } catch (Error e11) {
                e = e11;
                v.t(e);
                this.f103748g = e;
                throw e;
            } catch (IOException e12) {
                this.f103748g = e12;
                throw new RuntimeException("Unable to create request.", e12);
            }
        } else if (th2 instanceof IOException) {
            throw new RuntimeException("Unable to create request.", this.f103748g);
        } else if (th2 instanceof RuntimeException) {
            throw ((RuntimeException) th2);
        } else {
            throw ((Error) th2);
        }
    }

    public void p3(d<T> dVar) {
        e eVar;
        Throwable th2;
        v.b(dVar, "callback == null");
        synchronized (this) {
            if (!this.f103749h) {
                this.f103749h = true;
                eVar = this.f103747f;
                th2 = this.f103748g;
                if (eVar == null && th2 == null) {
                    try {
                        e b10 = b();
                        this.f103747f = b10;
                        eVar = b10;
                    } catch (Throwable th3) {
                        th2 = th3;
                        v.t(th2);
                        this.f103748g = th2;
                    }
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (th2 != null) {
            dVar.a(this, th2);
            return;
        }
        if (this.f103746e) {
            eVar.cancel();
        }
        eVar.Q5(new a(dVar));
    }

    public boolean v1() {
        boolean z10 = true;
        if (this.f103746e) {
            return true;
        }
        synchronized (this) {
            e eVar = this.f103747f;
            if (eVar == null || !eVar.v1()) {
                z10 = false;
            }
        }
        return z10;
    }
}
