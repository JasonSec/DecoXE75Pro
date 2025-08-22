package okhttp3.internal.http2;

import com.tplink.tpm5.component.account.cooperation.view.l;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.http2.b;
import okio.c;
import okio.d;
import org.xbill.DNS.TTL;

final class h implements Closeable {

    /* renamed from: g  reason: collision with root package name */
    private static final Logger f93905g = Logger.getLogger(c.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final d f93906a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f93907b;

    /* renamed from: c  reason: collision with root package name */
    private final c f93908c;

    /* renamed from: d  reason: collision with root package name */
    private int f93909d = 16384;

    /* renamed from: e  reason: collision with root package name */
    private boolean f93910e;

    /* renamed from: f  reason: collision with root package name */
    final b.C0595b f93911f;

    h(d dVar, boolean z10) {
        this.f93906a = dVar;
        this.f93907b = z10;
        c cVar = new c();
        this.f93908c = cVar;
        this.f93911f = new b.C0595b(cVar);
    }

    private void D(int i10, long j10) throws IOException {
        while (j10 > 0) {
            int min = (int) Math.min((long) this.f93909d, j10);
            long j11 = (long) min;
            j10 -= j11;
            h(i10, min, (byte) 9, j10 == 0 ? (byte) 4 : 0);
            this.f93906a.R0(this.f93908c, j11);
        }
    }

    private static void F(d dVar, int i10) throws IOException {
        dVar.writeByte((i10 >>> 16) & 255);
        dVar.writeByte((i10 >>> 8) & 255);
        dVar.writeByte(i10 & 255);
    }

    public synchronized void A(boolean z10, int i10, List<a> list) throws IOException {
        if (!this.f93910e) {
            m(z10, i10, list);
        } else {
            throw new IOException(l.f58357d);
        }
    }

    public synchronized void B(boolean z10, int i10, int i11, List<a> list) throws IOException {
        if (!this.f93910e) {
            m(z10, i10, list);
        } else {
            throw new IOException(l.f58357d);
        }
    }

    public synchronized void C(int i10, long j10) throws IOException {
        if (this.f93910e) {
            throw new IOException(l.f58357d);
        } else if (j10 == 0 || j10 > TTL.MAX_VALUE) {
            throw c.c("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j10));
        } else {
            h(i10, 4, (byte) 8, (byte) 0);
            this.f93906a.writeInt((int) j10);
            this.f93906a.flush();
        }
    }

    public synchronized void a(k kVar) throws IOException {
        if (!this.f93910e) {
            this.f93909d = kVar.g(this.f93909d);
            if (kVar.d() != -1) {
                this.f93911f.e(kVar.d());
            }
            h(0, 0, (byte) 4, (byte) 1);
            this.f93906a.flush();
        } else {
            throw new IOException(l.f58357d);
        }
    }

    public synchronized void c() throws IOException {
        if (this.f93910e) {
            throw new IOException(l.f58357d);
        } else if (this.f93907b) {
            Logger logger = f93905g;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(okhttp3.internal.c.s(">> CONNECTION %s", c.f93756a.hex()));
            }
            this.f93906a.write(c.f93756a.toByteArray());
            this.f93906a.flush();
        }
    }

    public synchronized void close() throws IOException {
        this.f93910e = true;
        this.f93906a.close();
    }

    public synchronized void e(boolean z10, int i10, c cVar, int i11) throws IOException {
        if (!this.f93910e) {
            g(i10, z10 ? (byte) 1 : 0, cVar, i11);
        } else {
            throw new IOException(l.f58357d);
        }
    }

    public synchronized void flush() throws IOException {
        if (!this.f93910e) {
            this.f93906a.flush();
        } else {
            throw new IOException(l.f58357d);
        }
    }

    /* access modifiers changed from: package-private */
    public void g(int i10, byte b10, c cVar, int i11) throws IOException {
        h(i10, i11, (byte) 0, b10);
        if (i11 > 0) {
            this.f93906a.R0(cVar, (long) i11);
        }
    }

    public void h(int i10, int i11, byte b10, byte b11) throws IOException {
        Logger logger = f93905g;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(c.b(false, i10, i11, b10, b11));
        }
        int i12 = this.f93909d;
        if (i11 > i12) {
            throw c.c("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i12), Integer.valueOf(i11));
        } else if ((Integer.MIN_VALUE & i10) == 0) {
            F(this.f93906a, i11);
            this.f93906a.writeByte(b10 & 255);
            this.f93906a.writeByte(b11 & 255);
            this.f93906a.writeInt(i10 & Integer.MAX_VALUE);
        } else {
            throw c.c("reserved bit set: %s", Integer.valueOf(i10));
        }
    }

    public synchronized void j(int i10, ErrorCode errorCode, byte[] bArr) throws IOException {
        if (this.f93910e) {
            throw new IOException(l.f58357d);
        } else if (errorCode.httpCode != -1) {
            h(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.f93906a.writeInt(i10);
            this.f93906a.writeInt(errorCode.httpCode);
            if (bArr.length > 0) {
                this.f93906a.write(bArr);
            }
            this.f93906a.flush();
        } else {
            throw c.c("errorCode.httpCode == -1", new Object[0]);
        }
    }

    public synchronized void l(int i10, List<a> list) throws IOException {
        if (!this.f93910e) {
            m(false, i10, list);
        } else {
            throw new IOException(l.f58357d);
        }
    }

    /* access modifiers changed from: package-private */
    public void m(boolean z10, int i10, List<a> list) throws IOException {
        if (!this.f93910e) {
            this.f93911f.g(list);
            long x12 = this.f93908c.x1();
            int min = (int) Math.min((long) this.f93909d, x12);
            long j10 = (long) min;
            int i11 = (x12 > j10 ? 1 : (x12 == j10 ? 0 : -1));
            byte b10 = i11 == 0 ? (byte) 4 : 0;
            if (z10) {
                b10 = (byte) (b10 | 1);
            }
            h(i10, min, (byte) 1, b10);
            this.f93906a.R0(this.f93908c, j10);
            if (i11 > 0) {
                D(i10, x12 - j10);
                return;
            }
            return;
        }
        throw new IOException(l.f58357d);
    }

    public int q() {
        return this.f93909d;
    }

    public synchronized void r(boolean z10, int i10, int i11) throws IOException {
        if (!this.f93910e) {
            h(0, 8, (byte) 6, z10 ? (byte) 1 : 0);
            this.f93906a.writeInt(i10);
            this.f93906a.writeInt(i11);
            this.f93906a.flush();
        } else {
            throw new IOException(l.f58357d);
        }
    }

    public synchronized void x(int i10, int i11, List<a> list) throws IOException {
        if (!this.f93910e) {
            this.f93911f.g(list);
            long x12 = this.f93908c.x1();
            int min = (int) Math.min((long) (this.f93909d - 4), x12);
            long j10 = (long) min;
            int i12 = (x12 > j10 ? 1 : (x12 == j10 ? 0 : -1));
            h(i10, min + 4, (byte) 5, i12 == 0 ? (byte) 4 : 0);
            this.f93906a.writeInt(i11 & Integer.MAX_VALUE);
            this.f93906a.R0(this.f93908c, j10);
            if (i12 > 0) {
                D(i10, x12 - j10);
            }
        } else {
            throw new IOException(l.f58357d);
        }
    }

    public synchronized void y(int i10, ErrorCode errorCode) throws IOException {
        if (this.f93910e) {
            throw new IOException(l.f58357d);
        } else if (errorCode.httpCode != -1) {
            h(i10, 4, (byte) 3, (byte) 0);
            this.f93906a.writeInt(errorCode.httpCode);
            this.f93906a.flush();
        } else {
            throw new IllegalArgumentException();
        }
    }

    public synchronized void z(k kVar) throws IOException {
        if (!this.f93910e) {
            int i10 = 0;
            h(0, kVar.l() * 6, (byte) 4, (byte) 0);
            while (i10 < 10) {
                if (kVar.i(i10)) {
                    this.f93906a.writeShort(i10 == 4 ? 3 : i10 == 7 ? 4 : i10);
                    this.f93906a.writeInt(kVar.b(i10));
                }
                i10++;
            }
            this.f93906a.flush();
        } else {
            throw new IOException(l.f58357d);
        }
    }
}
