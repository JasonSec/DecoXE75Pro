package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okhttp3.internal.c;
import okio.ByteString;
import okio.e;
import org.xbill.DNS.TTL;

public abstract class e0 implements Closeable {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Reader f93388a;

    class a extends e0 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ x f93389b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ long f93390c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ e f93391d;

        a(x xVar, long j10, e eVar) {
            this.f93389b = xVar;
            this.f93390c = j10;
            this.f93391d = eVar;
        }

        public long h() {
            return this.f93390c;
        }

        @Nullable
        public x j() {
            return this.f93389b;
        }

        public e x() {
            return this.f93391d;
        }
    }

    static final class b extends Reader {

        /* renamed from: a  reason: collision with root package name */
        private final e f93392a;

        /* renamed from: b  reason: collision with root package name */
        private final Charset f93393b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f93394c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private Reader f93395d;

        b(e eVar, Charset charset) {
            this.f93392a = eVar;
            this.f93393b = charset;
        }

        public void close() throws IOException {
            this.f93394c = true;
            Reader reader = this.f93395d;
            if (reader != null) {
                reader.close();
            } else {
                this.f93392a.close();
            }
        }

        public int read(char[] cArr, int i10, int i11) throws IOException {
            if (!this.f93394c) {
                Reader reader = this.f93395d;
                if (reader == null) {
                    InputStreamReader inputStreamReader = new InputStreamReader(this.f93392a.V(), c.c(this.f93392a, this.f93393b));
                    this.f93395d = inputStreamReader;
                    reader = inputStreamReader;
                }
                return reader.read(cArr, i10, i11);
            }
            throw new IOException("Stream closed");
        }
    }

    private Charset g() {
        x j10 = j();
        return j10 != null ? j10.b(c.f93491j) : c.f93491j;
    }

    public static e0 l(@Nullable x xVar, long j10, e eVar) {
        if (eVar != null) {
            return new a(xVar, j10, eVar);
        }
        throw new NullPointerException("source == null");
    }

    public static e0 m(@Nullable x xVar, String str) {
        Charset charset = c.f93491j;
        if (xVar != null) {
            Charset a10 = xVar.a();
            if (a10 == null) {
                xVar = x.d(xVar + "; charset=utf-8");
            } else {
                charset = a10;
            }
        }
        okio.c N3 = new okio.c().b3(str, charset);
        return l(xVar, N3.x1(), N3);
    }

    public static e0 q(@Nullable x xVar, ByteString byteString) {
        return l(xVar, (long) byteString.size(), new okio.c().D3(byteString));
    }

    public static e0 r(@Nullable x xVar, byte[] bArr) {
        return l(xVar, (long) bArr.length, new okio.c().write(bArr));
    }

    public final InputStream a() {
        return x().V();
    }

    /* JADX INFO: finally extract failed */
    public final byte[] c() throws IOException {
        long h10 = h();
        if (h10 <= TTL.MAX_VALUE) {
            e x10 = x();
            try {
                byte[] p22 = x10.p2();
                c.g(x10);
                if (h10 == -1 || h10 == ((long) p22.length)) {
                    return p22;
                }
                throw new IOException("Content-Length (" + h10 + ") and stream length (" + p22.length + ") disagree");
            } catch (Throwable th2) {
                c.g(x10);
                throw th2;
            }
        } else {
            throw new IOException("Cannot buffer entire body for content length: " + h10);
        }
    }

    public void close() {
        c.g(x());
    }

    public final Reader e() {
        Reader reader = this.f93388a;
        if (reader != null) {
            return reader;
        }
        b bVar = new b(x(), g());
        this.f93388a = bVar;
        return bVar;
    }

    public abstract long h();

    @Nullable
    public abstract x j();

    public abstract e x();

    public final String y() throws IOException {
        e x10 = x();
        try {
            return x10.R2(c.c(x10, g()));
        } finally {
            c.g(x10);
        }
    }
}
