package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

public final class j implements x {

    /* renamed from: a  reason: collision with root package name */
    private final d f94293a;

    /* renamed from: b  reason: collision with root package name */
    private final Deflater f94294b;

    /* renamed from: c  reason: collision with root package name */
    private final f f94295c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f94296d;

    /* renamed from: e  reason: collision with root package name */
    private final CRC32 f94297e = new CRC32();

    public j(x xVar) {
        if (xVar != null) {
            Deflater deflater = new Deflater(-1, true);
            this.f94294b = deflater;
            d c10 = o.c(xVar);
            this.f94293a = c10;
            this.f94295c = new f(c10, deflater);
            g();
            return;
        }
        throw new IllegalArgumentException("sink == null");
    }

    private void c(c cVar, long j10) {
        v vVar = cVar.f94276a;
        while (j10 > 0) {
            int min = (int) Math.min(j10, (long) (vVar.f94360c - vVar.f94359b));
            this.f94297e.update(vVar.f94358a, vVar.f94359b, min);
            j10 -= (long) min;
            vVar = vVar.f94363f;
        }
    }

    private void e() throws IOException {
        this.f94293a.r2((int) this.f94297e.getValue());
        this.f94293a.r2((int) this.f94294b.getBytesRead());
    }

    private void g() {
        c buffer = this.f94293a.buffer();
        buffer.writeShort(8075);
        buffer.writeByte(8);
        buffer.writeByte(0);
        buffer.writeInt(0);
        buffer.writeByte(0);
        buffer.writeByte(0);
    }

    public void R0(c cVar, long j10) throws IOException {
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        } else if (i10 != 0) {
            c(cVar, j10);
            this.f94295c.R0(cVar, j10);
        }
    }

    public final Deflater a() {
        return this.f94294b;
    }

    public void close() throws IOException {
        if (!this.f94296d) {
            try {
                this.f94295c.c();
                e();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f94294b.end();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                }
            }
            try {
                this.f94293a.close();
            } catch (Throwable th4) {
                if (th == null) {
                    th = th4;
                }
            }
            this.f94296d = true;
            if (th != null) {
                b0.f(th);
            }
        }
    }

    public void flush() throws IOException {
        this.f94295c.flush();
    }

    public z timeout() {
        return this.f94293a.timeout();
    }
}
