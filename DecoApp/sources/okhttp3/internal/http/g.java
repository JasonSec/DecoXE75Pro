package okhttp3.internal.http;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.internal.connection.c;
import okhttp3.internal.connection.f;
import okhttp3.j;
import okhttp3.r;
import okhttp3.w;

public final class g implements w.a {

    /* renamed from: a  reason: collision with root package name */
    private final List<w> f93655a;

    /* renamed from: b  reason: collision with root package name */
    private final f f93656b;

    /* renamed from: c  reason: collision with root package name */
    private final c f93657c;

    /* renamed from: d  reason: collision with root package name */
    private final c f93658d;

    /* renamed from: e  reason: collision with root package name */
    private final int f93659e;

    /* renamed from: f  reason: collision with root package name */
    private final b0 f93660f;

    /* renamed from: g  reason: collision with root package name */
    private final e f93661g;

    /* renamed from: h  reason: collision with root package name */
    private final r f93662h;

    /* renamed from: i  reason: collision with root package name */
    private final int f93663i;

    /* renamed from: j  reason: collision with root package name */
    private final int f93664j;

    /* renamed from: k  reason: collision with root package name */
    private final int f93665k;

    /* renamed from: l  reason: collision with root package name */
    private int f93666l;

    public g(List<w> list, f fVar, c cVar, c cVar2, int i10, b0 b0Var, e eVar, r rVar, int i11, int i12, int i13) {
        this.f93655a = list;
        this.f93658d = cVar2;
        this.f93656b = fVar;
        this.f93657c = cVar;
        this.f93659e = i10;
        this.f93660f = b0Var;
        this.f93661g = eVar;
        this.f93662h = rVar;
        this.f93663i = i11;
        this.f93664j = i12;
        this.f93665k = i13;
    }

    public int a() {
        return this.f93664j;
    }

    public w.a b(int i10, TimeUnit timeUnit) {
        return new g(this.f93655a, this.f93656b, this.f93657c, this.f93658d, this.f93659e, this.f93660f, this.f93661g, this.f93662h, okhttp3.internal.c.e(RtspHeaders.Values.TIMEOUT, (long) i10, timeUnit), this.f93664j, this.f93665k);
    }

    public d0 c(b0 b0Var) throws IOException {
        return j(b0Var, this.f93656b, this.f93657c, this.f93658d);
    }

    public e call() {
        return this.f93661g;
    }

    public j connection() {
        return this.f93658d;
    }

    public w.a d(int i10, TimeUnit timeUnit) {
        return new g(this.f93655a, this.f93656b, this.f93657c, this.f93658d, this.f93659e, this.f93660f, this.f93661g, this.f93662h, this.f93663i, this.f93664j, okhttp3.internal.c.e(RtspHeaders.Values.TIMEOUT, (long) i10, timeUnit));
    }

    public int e() {
        return this.f93665k;
    }

    public w.a f(int i10, TimeUnit timeUnit) {
        return new g(this.f93655a, this.f93656b, this.f93657c, this.f93658d, this.f93659e, this.f93660f, this.f93661g, this.f93662h, this.f93663i, okhttp3.internal.c.e(RtspHeaders.Values.TIMEOUT, (long) i10, timeUnit), this.f93665k);
    }

    public int g() {
        return this.f93663i;
    }

    public r h() {
        return this.f93662h;
    }

    public c i() {
        return this.f93657c;
    }

    public d0 j(b0 b0Var, f fVar, c cVar, c cVar2) throws IOException {
        if (this.f93659e < this.f93655a.size()) {
            this.f93666l++;
            if (this.f93657c != null && !this.f93658d.t(b0Var.k())) {
                throw new IllegalStateException("network interceptor " + this.f93655a.get(this.f93659e - 1) + " must retain the same host and port");
            } else if (this.f93657c == null || this.f93666l <= 1) {
                g gVar = new g(this.f93655a, fVar, cVar, cVar2, this.f93659e + 1, b0Var, this.f93661g, this.f93662h, this.f93663i, this.f93664j, this.f93665k);
                w wVar = this.f93655a.get(this.f93659e);
                d0 intercept = wVar.intercept(gVar);
                if (cVar != null && this.f93659e + 1 < this.f93655a.size() && gVar.f93666l != 1) {
                    throw new IllegalStateException("network interceptor " + wVar + " must call proceed() exactly once");
                } else if (intercept == null) {
                    throw new NullPointerException("interceptor " + wVar + " returned null");
                } else if (intercept.a() != null) {
                    return intercept;
                } else {
                    throw new IllegalStateException("interceptor " + wVar + " returned a response with no body");
                }
            } else {
                throw new IllegalStateException("network interceptor " + this.f93655a.get(this.f93659e - 1) + " must call proceed() exactly once");
            }
        } else {
            throw new AssertionError();
        }
    }

    public f k() {
        return this.f93656b;
    }

    public b0 m() {
        return this.f93660f;
    }
}
