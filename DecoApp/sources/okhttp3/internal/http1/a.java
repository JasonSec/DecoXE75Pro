package okhttp3.internal.http1;

import android.support.v4.media.session.PlaybackStateCompat;
import com.tplink.tpm5.component.account.cooperation.view.l;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.internal.http.h;
import okhttp3.internal.http.k;
import okhttp3.u;
import okhttp3.v;
import okhttp3.z;
import okio.i;
import okio.o;
import okio.x;
import okio.y;

public final class a implements okhttp3.internal.http.c {

    /* renamed from: h  reason: collision with root package name */
    private static final int f93682h = 0;

    /* renamed from: i  reason: collision with root package name */
    private static final int f93683i = 1;

    /* renamed from: j  reason: collision with root package name */
    private static final int f93684j = 2;

    /* renamed from: k  reason: collision with root package name */
    private static final int f93685k = 3;

    /* renamed from: l  reason: collision with root package name */
    private static final int f93686l = 4;

    /* renamed from: m  reason: collision with root package name */
    private static final int f93687m = 5;

    /* renamed from: n  reason: collision with root package name */
    private static final int f93688n = 6;

    /* renamed from: o  reason: collision with root package name */
    private static final int f93689o = 262144;

    /* renamed from: b  reason: collision with root package name */
    final z f93690b;

    /* renamed from: c  reason: collision with root package name */
    final okhttp3.internal.connection.f f93691c;

    /* renamed from: d  reason: collision with root package name */
    final okio.e f93692d;

    /* renamed from: e  reason: collision with root package name */
    final okio.d f93693e;

    /* renamed from: f  reason: collision with root package name */
    int f93694f = 0;

    /* renamed from: g  reason: collision with root package name */
    private long f93695g = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;

    private abstract class b implements y {

        /* renamed from: a  reason: collision with root package name */
        protected final i f93696a;

        /* renamed from: b  reason: collision with root package name */
        protected boolean f93697b;

        /* renamed from: c  reason: collision with root package name */
        protected long f93698c;

        private b() {
            this.f93696a = new i(a.this.f93692d.timeout());
            this.f93698c = 0;
        }

        public long J3(okio.c cVar, long j10) throws IOException {
            try {
                long J3 = a.this.f93692d.J3(cVar, j10);
                if (J3 > 0) {
                    this.f93698c += J3;
                }
                return J3;
            } catch (IOException e10) {
                a(false, e10);
                throw e10;
            }
        }

        /* access modifiers changed from: protected */
        public final void a(boolean z10, IOException iOException) throws IOException {
            a aVar = a.this;
            int i10 = aVar.f93694f;
            if (i10 != 6) {
                if (i10 == 5) {
                    aVar.g(this.f93696a);
                    a aVar2 = a.this;
                    aVar2.f93694f = 6;
                    okhttp3.internal.connection.f fVar = aVar2.f93691c;
                    if (fVar != null) {
                        fVar.r(!z10, aVar2, this.f93698c, iOException);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("state: " + a.this.f93694f);
            }
        }

        public okio.z timeout() {
            return this.f93696a;
        }
    }

    private final class c implements x {

        /* renamed from: a  reason: collision with root package name */
        private final i f93700a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f93701b;

        c() {
            this.f93700a = new i(a.this.f93693e.timeout());
        }

        public void R0(okio.c cVar, long j10) throws IOException {
            if (this.f93701b) {
                throw new IllegalStateException(l.f58357d);
            } else if (j10 != 0) {
                a.this.f93693e.X2(j10);
                a.this.f93693e.M0("\r\n");
                a.this.f93693e.R0(cVar, j10);
                a.this.f93693e.M0("\r\n");
            }
        }

        public synchronized void close() throws IOException {
            if (!this.f93701b) {
                this.f93701b = true;
                a.this.f93693e.M0("0\r\n\r\n");
                a.this.g(this.f93700a);
                a.this.f93694f = 3;
            }
        }

        public synchronized void flush() throws IOException {
            if (!this.f93701b) {
                a.this.f93693e.flush();
            }
        }

        public okio.z timeout() {
            return this.f93700a;
        }
    }

    private class d extends b {

        /* renamed from: i  reason: collision with root package name */
        private static final long f93703i = -1;

        /* renamed from: e  reason: collision with root package name */
        private final v f93704e;

        /* renamed from: f  reason: collision with root package name */
        private long f93705f = -1;

        /* renamed from: g  reason: collision with root package name */
        private boolean f93706g = true;

        d(v vVar) {
            super();
            this.f93704e = vVar;
        }

        private void c() throws IOException {
            if (this.f93705f != -1) {
                a.this.f93692d.f1();
            }
            try {
                this.f93705f = a.this.f93692d.U3();
                String trim = a.this.f93692d.f1().trim();
                if (this.f93705f < 0 || (!trim.isEmpty() && !trim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f93705f + trim + "\"");
                } else if (this.f93705f == 0) {
                    this.f93706g = false;
                    okhttp3.internal.http.e.k(a.this.f93690b.k(), this.f93704e, a.this.o());
                    a(true, (IOException) null);
                }
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        public long J3(okio.c cVar, long j10) throws IOException {
            if (j10 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j10);
            } else if (this.f93697b) {
                throw new IllegalStateException(l.f58357d);
            } else if (!this.f93706g) {
                return -1;
            } else {
                long j11 = this.f93705f;
                if (j11 == 0 || j11 == -1) {
                    c();
                    if (!this.f93706g) {
                        return -1;
                    }
                }
                long J3 = super.J3(cVar, Math.min(j10, this.f93705f));
                if (J3 != -1) {
                    this.f93705f -= J3;
                    return J3;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
        }

        public void close() throws IOException {
            if (!this.f93697b) {
                if (this.f93706g && !okhttp3.internal.c.q(this, 100, TimeUnit.MILLISECONDS)) {
                    a(false, (IOException) null);
                }
                this.f93697b = true;
            }
        }
    }

    private final class e implements x {

        /* renamed from: a  reason: collision with root package name */
        private final i f93708a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f93709b;

        /* renamed from: c  reason: collision with root package name */
        private long f93710c;

        e(long j10) {
            this.f93708a = new i(a.this.f93693e.timeout());
            this.f93710c = j10;
        }

        public void R0(okio.c cVar, long j10) throws IOException {
            if (!this.f93709b) {
                okhttp3.internal.c.f(cVar.x1(), 0, j10);
                if (j10 <= this.f93710c) {
                    a.this.f93693e.R0(cVar, j10);
                    this.f93710c -= j10;
                    return;
                }
                throw new ProtocolException("expected " + this.f93710c + " bytes but received " + j10);
            }
            throw new IllegalStateException(l.f58357d);
        }

        public void close() throws IOException {
            if (!this.f93709b) {
                this.f93709b = true;
                if (this.f93710c <= 0) {
                    a.this.g(this.f93708a);
                    a.this.f93694f = 3;
                    return;
                }
                throw new ProtocolException("unexpected end of stream");
            }
        }

        public void flush() throws IOException {
            if (!this.f93709b) {
                a.this.f93693e.flush();
            }
        }

        public okio.z timeout() {
            return this.f93708a;
        }
    }

    private class f extends b {

        /* renamed from: e  reason: collision with root package name */
        private long f93712e;

        f(long j10) throws IOException {
            super();
            this.f93712e = j10;
            if (j10 == 0) {
                a(true, (IOException) null);
            }
        }

        public long J3(okio.c cVar, long j10) throws IOException {
            if (j10 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j10);
            } else if (!this.f93697b) {
                long j11 = this.f93712e;
                if (j11 == 0) {
                    return -1;
                }
                long J3 = super.J3(cVar, Math.min(j11, j10));
                if (J3 != -1) {
                    long j12 = this.f93712e - J3;
                    this.f93712e = j12;
                    if (j12 == 0) {
                        a(true, (IOException) null);
                    }
                    return J3;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            } else {
                throw new IllegalStateException(l.f58357d);
            }
        }

        public void close() throws IOException {
            if (!this.f93697b) {
                if (this.f93712e != 0 && !okhttp3.internal.c.q(this, 100, TimeUnit.MILLISECONDS)) {
                    a(false, (IOException) null);
                }
                this.f93697b = true;
            }
        }
    }

    private class g extends b {

        /* renamed from: e  reason: collision with root package name */
        private boolean f93714e;

        g() {
            super();
        }

        public long J3(okio.c cVar, long j10) throws IOException {
            if (j10 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j10);
            } else if (this.f93697b) {
                throw new IllegalStateException(l.f58357d);
            } else if (this.f93714e) {
                return -1;
            } else {
                long J3 = super.J3(cVar, j10);
                if (J3 != -1) {
                    return J3;
                }
                this.f93714e = true;
                a(true, (IOException) null);
                return -1;
            }
        }

        public void close() throws IOException {
            if (!this.f93697b) {
                if (!this.f93714e) {
                    a(false, (IOException) null);
                }
                this.f93697b = true;
            }
        }
    }

    public a(z zVar, okhttp3.internal.connection.f fVar, okio.e eVar, okio.d dVar) {
        this.f93690b = zVar;
        this.f93691c = fVar;
        this.f93692d = eVar;
        this.f93693e = dVar;
    }

    private String n() throws IOException {
        String F0 = this.f93692d.F0(this.f93695g);
        this.f93695g -= (long) F0.length();
        return F0;
    }

    public void a() throws IOException {
        this.f93693e.flush();
    }

    public x b(b0 b0Var, long j10) {
        if (HttpHeaders.Values.CHUNKED.equalsIgnoreCase(b0Var.c("Transfer-Encoding"))) {
            return i();
        }
        if (j10 != -1) {
            return k(j10);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    public void c(b0 b0Var) throws IOException {
        p(b0Var.e(), okhttp3.internal.http.i.a(b0Var, this.f93691c.d().a().b().type()));
    }

    public void cancel() {
        okhttp3.internal.connection.c d10 = this.f93691c.d();
        if (d10 != null) {
            d10.f();
        }
    }

    public e0 d(d0 d0Var) throws IOException {
        okhttp3.internal.connection.f fVar = this.f93691c;
        fVar.f93635f.q(fVar.f93634e);
        String l10 = d0Var.l("Content-Type");
        if (!okhttp3.internal.http.e.c(d0Var)) {
            return new h(l10, 0, o.d(l(0)));
        }
        if (HttpHeaders.Values.CHUNKED.equalsIgnoreCase(d0Var.l("Transfer-Encoding"))) {
            return new h(l10, -1, o.d(j(d0Var.M().k())));
        }
        long b10 = okhttp3.internal.http.e.b(d0Var);
        return b10 != -1 ? new h(l10, b10, o.d(l(b10))) : new h(l10, -1, o.d(m()));
    }

    public d0.a e(boolean z10) throws IOException {
        int i10 = this.f93694f;
        if (i10 == 1 || i10 == 3) {
            try {
                k b10 = k.b(n());
                d0.a j10 = new d0.a().n(b10.f93679a).g(b10.f93680b).k(b10.f93681c).j(o());
                if (z10 && b10.f93680b == 100) {
                    return null;
                }
                if (b10.f93680b == 100) {
                    this.f93694f = 3;
                    return j10;
                }
                this.f93694f = 4;
                return j10;
            } catch (EOFException e10) {
                IOException iOException = new IOException("unexpected end of stream on " + this.f93691c);
                iOException.initCause(e10);
                throw iOException;
            }
        } else {
            throw new IllegalStateException("state: " + this.f93694f);
        }
    }

    public void f() throws IOException {
        this.f93693e.flush();
    }

    /* access modifiers changed from: package-private */
    public void g(i iVar) {
        okio.z l10 = iVar.l();
        iVar.m(okio.z.f94368d);
        l10.a();
        l10.b();
    }

    public boolean h() {
        return this.f93694f == 6;
    }

    public x i() {
        if (this.f93694f == 1) {
            this.f93694f = 2;
            return new c();
        }
        throw new IllegalStateException("state: " + this.f93694f);
    }

    public y j(v vVar) throws IOException {
        if (this.f93694f == 4) {
            this.f93694f = 5;
            return new d(vVar);
        }
        throw new IllegalStateException("state: " + this.f93694f);
    }

    public x k(long j10) {
        if (this.f93694f == 1) {
            this.f93694f = 2;
            return new e(j10);
        }
        throw new IllegalStateException("state: " + this.f93694f);
    }

    public y l(long j10) throws IOException {
        if (this.f93694f == 4) {
            this.f93694f = 5;
            return new f(j10);
        }
        throw new IllegalStateException("state: " + this.f93694f);
    }

    public y m() throws IOException {
        if (this.f93694f == 4) {
            okhttp3.internal.connection.f fVar = this.f93691c;
            if (fVar != null) {
                this.f93694f = 5;
                fVar.j();
                return new g();
            }
            throw new IllegalStateException("streamAllocation == null");
        }
        throw new IllegalStateException("state: " + this.f93694f);
    }

    public u o() throws IOException {
        u.a aVar = new u.a();
        while (true) {
            String n10 = n();
            if (n10.length() == 0) {
                return aVar.h();
            }
            okhttp3.internal.a.f93480a.a(aVar, n10);
        }
    }

    public void p(u uVar, String str) throws IOException {
        if (this.f93694f == 0) {
            this.f93693e.M0(str).M0("\r\n");
            int l10 = uVar.l();
            for (int i10 = 0; i10 < l10; i10++) {
                this.f93693e.M0(uVar.g(i10)).M0(kl.a.f87086c).M0(uVar.n(i10)).M0("\r\n");
            }
            this.f93693e.M0("\r\n");
            this.f93694f = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.f93694f);
    }
}
