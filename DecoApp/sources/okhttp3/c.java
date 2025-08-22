package okhttp3;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.annotation.Nullable;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.internal.cache.d;
import okhttp3.internal.cache.f;
import okhttp3.internal.platform.k;
import okhttp3.u;
import okio.ByteString;
import okio.g;
import okio.h;
import okio.o;
import okio.x;
import okio.y;
import org.xbill.DNS.TTL;

public final class c implements Closeable, Flushable {

    /* renamed from: h  reason: collision with root package name */
    private static final int f93290h = 201105;

    /* renamed from: i  reason: collision with root package name */
    private static final int f93291i = 0;

    /* renamed from: j  reason: collision with root package name */
    private static final int f93292j = 1;

    /* renamed from: k  reason: collision with root package name */
    private static final int f93293k = 2;

    /* renamed from: a  reason: collision with root package name */
    final f f93294a;

    /* renamed from: b  reason: collision with root package name */
    final okhttp3.internal.cache.d f93295b;

    /* renamed from: c  reason: collision with root package name */
    int f93296c;

    /* renamed from: d  reason: collision with root package name */
    int f93297d;

    /* renamed from: e  reason: collision with root package name */
    private int f93298e;

    /* renamed from: f  reason: collision with root package name */
    private int f93299f;

    /* renamed from: g  reason: collision with root package name */
    private int f93300g;

    class a implements f {
        a() {
        }

        public void a(okhttp3.internal.cache.c cVar) {
            c.this.C(cVar);
        }

        public void b(b0 b0Var) throws IOException {
            c.this.y(b0Var);
        }

        public okhttp3.internal.cache.b c(d0 d0Var) throws IOException {
            return c.this.r(d0Var);
        }

        public void d() {
            c.this.B();
        }

        public d0 e(b0 b0Var) throws IOException {
            return c.this.g(b0Var);
        }

        public void f(d0 d0Var, d0 d0Var2) {
            c.this.D(d0Var, d0Var2);
        }
    }

    class b implements Iterator<String> {

        /* renamed from: a  reason: collision with root package name */
        final Iterator<d.f> f93302a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        String f93303b;

        /* renamed from: c  reason: collision with root package name */
        boolean f93304c;

        b() throws IOException {
            this.f93302a = c.this.f93295b.N();
        }

        /* renamed from: a */
        public String next() {
            if (hasNext()) {
                String str = this.f93303b;
                this.f93303b = null;
                this.f93304c = true;
                return str;
            }
            throw new NoSuchElementException();
        }

        public boolean hasNext() {
            if (this.f93303b != null) {
                return true;
            }
            this.f93304c = false;
            while (this.f93302a.hasNext()) {
                d.f next = this.f93302a.next();
                try {
                    this.f93303b = o.d(next.g(0)).f1();
                    return true;
                } catch (IOException unused) {
                } finally {
                    next.close();
                }
            }
            return false;
        }

        public void remove() {
            if (this.f93304c) {
                this.f93302a.remove();
                return;
            }
            throw new IllegalStateException("remove() before next()");
        }
    }

    /* renamed from: okhttp3.c$c  reason: collision with other inner class name */
    private final class C0590c implements okhttp3.internal.cache.b {

        /* renamed from: a  reason: collision with root package name */
        private final d.C0592d f93306a;

        /* renamed from: b  reason: collision with root package name */
        private x f93307b;

        /* renamed from: c  reason: collision with root package name */
        private x f93308c;

        /* renamed from: d  reason: collision with root package name */
        boolean f93309d;

        /* renamed from: okhttp3.c$c$a */
        class a extends g {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ c f93311b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ d.C0592d f93312c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(x xVar, c cVar, d.C0592d dVar) {
                super(xVar);
                this.f93311b = cVar;
                this.f93312c = dVar;
            }

            public void close() throws IOException {
                synchronized (c.this) {
                    C0590c cVar = C0590c.this;
                    if (!cVar.f93309d) {
                        cVar.f93309d = true;
                        c.this.f93296c++;
                        super.close();
                        this.f93312c.c();
                    }
                }
            }
        }

        C0590c(d.C0592d dVar) {
            this.f93306a = dVar;
            x e10 = dVar.e(1);
            this.f93307b = e10;
            this.f93308c = new a(e10, c.this, dVar);
        }

        public x m() {
            return this.f93308c;
        }

        public void n() {
            synchronized (c.this) {
                if (!this.f93309d) {
                    this.f93309d = true;
                    c.this.f93297d++;
                    okhttp3.internal.c.g(this.f93307b);
                    try {
                        this.f93306a.a();
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }

    private static class d extends e0 {

        /* renamed from: b  reason: collision with root package name */
        final d.f f93314b;

        /* renamed from: c  reason: collision with root package name */
        private final okio.e f93315c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final String f93316d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private final String f93317e;

        class a extends h {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ d.f f93318b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(y yVar, d.f fVar) {
                super(yVar);
                this.f93318b = fVar;
            }

            public void close() throws IOException {
                this.f93318b.close();
                super.close();
            }
        }

        d(d.f fVar, String str, String str2) {
            this.f93314b = fVar;
            this.f93316d = str;
            this.f93317e = str2;
            this.f93315c = o.d(new a(fVar.g(1), fVar));
        }

        public long h() {
            try {
                String str = this.f93317e;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1;
            } catch (NumberFormatException unused) {
                return -1;
            }
        }

        public x j() {
            String str = this.f93316d;
            if (str != null) {
                return x.d(str);
            }
            return null;
        }

        public okio.e x() {
            return this.f93315c;
        }
    }

    private static final class e {

        /* renamed from: k  reason: collision with root package name */
        private static final String f93320k = (k.m().n() + "-Sent-Millis");

        /* renamed from: l  reason: collision with root package name */
        private static final String f93321l = (k.m().n() + "-Received-Millis");

        /* renamed from: a  reason: collision with root package name */
        private final String f93322a;

        /* renamed from: b  reason: collision with root package name */
        private final u f93323b;

        /* renamed from: c  reason: collision with root package name */
        private final String f93324c;

        /* renamed from: d  reason: collision with root package name */
        private final Protocol f93325d;

        /* renamed from: e  reason: collision with root package name */
        private final int f93326e;

        /* renamed from: f  reason: collision with root package name */
        private final String f93327f;

        /* renamed from: g  reason: collision with root package name */
        private final u f93328g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        private final t f93329h;

        /* renamed from: i  reason: collision with root package name */
        private final long f93330i;

        /* renamed from: j  reason: collision with root package name */
        private final long f93331j;

        e(d0 d0Var) {
            this.f93322a = d0Var.M().k().toString();
            this.f93323b = okhttp3.internal.http.e.u(d0Var);
            this.f93324c = d0Var.M().g();
            this.f93325d = d0Var.F();
            this.f93326e = d0Var.h();
            this.f93327f = d0Var.z();
            this.f93328g = d0Var.r();
            this.f93329h = d0Var.j();
            this.f93330i = d0Var.N();
            this.f93331j = d0Var.I();
        }

        e(y yVar) throws IOException {
            try {
                okio.e d10 = o.d(yVar);
                this.f93322a = d10.f1();
                this.f93324c = d10.f1();
                u.a aVar = new u.a();
                int x10 = c.x(d10);
                for (int i10 = 0; i10 < x10; i10++) {
                    aVar.e(d10.f1());
                }
                this.f93323b = aVar.h();
                okhttp3.internal.http.k b10 = okhttp3.internal.http.k.b(d10.f1());
                this.f93325d = b10.f93679a;
                this.f93326e = b10.f93680b;
                this.f93327f = b10.f93681c;
                u.a aVar2 = new u.a();
                int x11 = c.x(d10);
                for (int i11 = 0; i11 < x11; i11++) {
                    aVar2.e(d10.f1());
                }
                String str = f93320k;
                String i12 = aVar2.i(str);
                String str2 = f93321l;
                String i13 = aVar2.i(str2);
                aVar2.j(str);
                aVar2.j(str2);
                long j10 = 0;
                this.f93330i = i12 != null ? Long.parseLong(i12) : 0;
                this.f93331j = i13 != null ? Long.parseLong(i13) : j10;
                this.f93328g = aVar2.h();
                if (a()) {
                    String f12 = d10.f1();
                    if (f12.length() <= 0) {
                        this.f93329h = t.c(!d10.v2() ? TlsVersion.forJavaName(d10.f1()) : TlsVersion.SSL_3_0, i.a(d10.f1()), c(d10), c(d10));
                    } else {
                        throw new IOException("expected \"\" but was \"" + f12 + "\"");
                    }
                } else {
                    this.f93329h = null;
                }
            } finally {
                yVar.close();
            }
        }

        private boolean a() {
            return this.f93322a.startsWith("https://");
        }

        private List<Certificate> c(okio.e eVar) throws IOException {
            int x10 = c.x(eVar);
            if (x10 == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory instance = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(x10);
                for (int i10 = 0; i10 < x10; i10++) {
                    String f12 = eVar.f1();
                    okio.c cVar = new okio.c();
                    cVar.D3(ByteString.decodeBase64(f12));
                    arrayList.add(instance.generateCertificate(cVar.V()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        private void e(okio.d dVar, List<Certificate> list) throws IOException {
            try {
                dVar.K1((long) list.size()).writeByte(10);
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    dVar.M0(ByteString.of(list.get(i10).getEncoded()).base64()).writeByte(10);
                }
            } catch (CertificateEncodingException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public boolean b(b0 b0Var, d0 d0Var) {
            return this.f93322a.equals(b0Var.k().toString()) && this.f93324c.equals(b0Var.g()) && okhttp3.internal.http.e.v(d0Var, this.f93323b, b0Var);
        }

        public d0 d(d.f fVar) {
            String d10 = this.f93328g.d("Content-Type");
            String d11 = this.f93328g.d("Content-Length");
            return new d0.a().q(new b0.a().q(this.f93322a).j(this.f93324c, (c0) null).i(this.f93323b).b()).n(this.f93325d).g(this.f93326e).k(this.f93327f).j(this.f93328g).b(new d(fVar, d10, d11)).h(this.f93329h).r(this.f93330i).o(this.f93331j).c();
        }

        public void f(d.C0592d dVar) throws IOException {
            okio.d c10 = o.c(dVar.e(0));
            c10.M0(this.f93322a).writeByte(10);
            c10.M0(this.f93324c).writeByte(10);
            c10.K1((long) this.f93323b.l()).writeByte(10);
            int l10 = this.f93323b.l();
            for (int i10 = 0; i10 < l10; i10++) {
                c10.M0(this.f93323b.g(i10)).M0(kl.a.f87086c).M0(this.f93323b.n(i10)).writeByte(10);
            }
            c10.M0(new okhttp3.internal.http.k(this.f93325d, this.f93326e, this.f93327f).toString()).writeByte(10);
            c10.K1((long) (this.f93328g.l() + 2)).writeByte(10);
            int l11 = this.f93328g.l();
            for (int i11 = 0; i11 < l11; i11++) {
                c10.M0(this.f93328g.g(i11)).M0(kl.a.f87086c).M0(this.f93328g.n(i11)).writeByte(10);
            }
            c10.M0(f93320k).M0(kl.a.f87086c).K1(this.f93330i).writeByte(10);
            c10.M0(f93321l).M0(kl.a.f87086c).K1(this.f93331j).writeByte(10);
            if (a()) {
                c10.writeByte(10);
                c10.M0(this.f93329h.a().d()).writeByte(10);
                e(c10, this.f93329h.f());
                e(c10, this.f93329h.d());
                c10.M0(this.f93329h.h().javaName()).writeByte(10);
            }
            c10.close();
        }
    }

    public c(File file, long j10) {
        this(file, j10, okhttp3.internal.io.a.f93930a);
    }

    c(File file, long j10, okhttp3.internal.io.a aVar) {
        this.f93294a = new a();
        this.f93295b = okhttp3.internal.cache.d.e(aVar, file, f93290h, 2, j10);
    }

    private void a(@Nullable d.C0592d dVar) {
        if (dVar != null) {
            try {
                dVar.a();
            } catch (IOException unused) {
            }
        }
    }

    public static String l(v vVar) {
        return ByteString.encodeUtf8(vVar.toString()).md5().hex();
    }

    static int x(okio.e eVar) throws IOException {
        try {
            long C2 = eVar.C2();
            String f12 = eVar.f1();
            if (C2 >= 0 && C2 <= TTL.MAX_VALUE && f12.isEmpty()) {
                return (int) C2;
            }
            throw new IOException("expected an int but was \"" + C2 + f12 + "\"");
        } catch (NumberFormatException e10) {
            throw new IOException(e10.getMessage());
        }
    }

    public long A() throws IOException {
        return this.f93295b.M();
    }

    /* access modifiers changed from: package-private */
    public synchronized void B() {
        this.f93299f++;
    }

    /* access modifiers changed from: package-private */
    public synchronized void C(okhttp3.internal.cache.c cVar) {
        this.f93300g++;
        if (cVar.f93509a != null) {
            this.f93298e++;
        } else if (cVar.f93510b != null) {
            this.f93299f++;
        }
    }

    /* access modifiers changed from: package-private */
    public void D(d0 d0Var, d0 d0Var2) {
        d.C0592d dVar;
        e eVar = new e(d0Var2);
        try {
            dVar = ((d) d0Var.a()).f93314b.c();
            if (dVar != null) {
                try {
                    eVar.f(dVar);
                    dVar.c();
                } catch (IOException unused) {
                }
            }
        } catch (IOException unused2) {
            dVar = null;
            a(dVar);
        }
    }

    public Iterator<String> F() throws IOException {
        return new b();
    }

    public synchronized int I() {
        return this.f93297d;
    }

    public synchronized int M() {
        return this.f93296c;
    }

    public File c() {
        return this.f93295b.m();
    }

    public void close() throws IOException {
        this.f93295b.close();
    }

    public void delete() throws IOException {
        this.f93295b.delete();
    }

    public void e() throws IOException {
        this.f93295b.j();
    }

    public void flush() throws IOException {
        this.f93295b.flush();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public d0 g(b0 b0Var) {
        try {
            d.f l10 = this.f93295b.l(l(b0Var.k()));
            if (l10 == null) {
                return null;
            }
            try {
                e eVar = new e(l10.g(0));
                d0 d10 = eVar.d(l10);
                if (eVar.b(b0Var, d10)) {
                    return d10;
                }
                okhttp3.internal.c.g(d10.a());
                return null;
            } catch (IOException unused) {
                okhttp3.internal.c.g(l10);
                return null;
            }
        } catch (IOException unused2) {
            return null;
        }
    }

    public synchronized int h() {
        return this.f93299f;
    }

    public boolean isClosed() {
        return this.f93295b.isClosed();
    }

    public void j() throws IOException {
        this.f93295b.r();
    }

    public long m() {
        return this.f93295b.q();
    }

    public synchronized int q() {
        return this.f93298e;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public okhttp3.internal.cache.b r(d0 d0Var) {
        d.C0592d dVar;
        String g10 = d0Var.M().g();
        if (okhttp3.internal.http.f.a(d0Var.M().g())) {
            try {
                y(d0Var.M());
            } catch (IOException unused) {
            }
            return null;
        } else if (!g10.equals("GET") || okhttp3.internal.http.e.e(d0Var)) {
            return null;
        } else {
            e eVar = new e(d0Var);
            try {
                dVar = this.f93295b.g(l(d0Var.M().k()));
                if (dVar == null) {
                    return null;
                }
                try {
                    eVar.f(dVar);
                    return new C0590c(dVar);
                } catch (IOException unused2) {
                    a(dVar);
                    return null;
                }
            } catch (IOException unused3) {
                dVar = null;
                a(dVar);
                return null;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void y(b0 b0Var) throws IOException {
        this.f93295b.D(l(b0Var.k()));
    }

    public synchronized int z() {
        return this.f93300g;
    }
}
