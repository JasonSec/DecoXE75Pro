package okio;

import com.tplink.tpm5.component.account.cooperation.view.l;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

final class t implements d {

    /* renamed from: a  reason: collision with root package name */
    public final c f94348a = new c();

    /* renamed from: b  reason: collision with root package name */
    public final x f94349b;

    /* renamed from: c  reason: collision with root package name */
    boolean f94350c;

    class a extends OutputStream {
        a() {
        }

        public void close() throws IOException {
            t.this.close();
        }

        public void flush() throws IOException {
            t tVar = t.this;
            if (!tVar.f94350c) {
                tVar.flush();
            }
        }

        public String toString() {
            return t.this + ".outputStream()";
        }

        public void write(int i10) throws IOException {
            t tVar = t.this;
            if (!tVar.f94350c) {
                tVar.f94348a.writeByte((byte) i10);
                t.this.z0();
                return;
            }
            throw new IOException(l.f58357d);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            t tVar = t.this;
            if (!tVar.f94350c) {
                tVar.f94348a.write(bArr, i10, i11);
                t.this.z0();
                return;
            }
            throw new IOException(l.f58357d);
        }
    }

    t(x xVar) {
        if (xVar != null) {
            this.f94349b = xVar;
            return;
        }
        throw new NullPointerException("sink == null");
    }

    public d D3(ByteString byteString) throws IOException {
        if (!this.f94350c) {
            this.f94348a.D3(byteString);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d G1(String str, int i10, int i11, Charset charset) throws IOException {
        if (!this.f94350c) {
            this.f94348a.G1(str, i10, i11, charset);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d H2(int i10) throws IOException {
        if (!this.f94350c) {
            this.f94348a.H2(i10);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d K1(long j10) throws IOException {
        if (!this.f94350c) {
            this.f94348a.K1(j10);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d M0(String str) throws IOException {
        if (!this.f94350c) {
            this.f94348a.M0(str);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public void R0(c cVar, long j10) throws IOException {
        if (!this.f94350c) {
            this.f94348a.R0(cVar, j10);
            z0();
            return;
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d T0(String str, int i10, int i11) throws IOException {
        if (!this.f94350c) {
            this.f94348a.T0(str, i10, i11);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public long U0(y yVar) throws IOException {
        if (yVar != null) {
            long j10 = 0;
            while (true) {
                long J3 = yVar.J3(this.f94348a, 8192);
                if (J3 == -1) {
                    return j10;
                }
                j10 += J3;
                z0();
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    public d X2(long j10) throws IOException {
        if (!this.f94350c) {
            this.f94348a.X2(j10);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d b3(String str, Charset charset) throws IOException {
        if (!this.f94350c) {
            this.f94348a.b3(str, charset);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public c buffer() {
        return this.f94348a;
    }

    public d c0() throws IOException {
        if (!this.f94350c) {
            long x12 = this.f94348a.x1();
            if (x12 > 0) {
                this.f94349b.R0(this.f94348a, x12);
            }
            return this;
        }
        throw new IllegalStateException(l.f58357d);
    }

    public void close() throws IOException {
        if (!this.f94350c) {
            try {
                c cVar = this.f94348a;
                long j10 = cVar.f94277b;
                if (j10 > 0) {
                    this.f94349b.R0(cVar, j10);
                }
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f94349b.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                }
            }
            this.f94350c = true;
            if (th != null) {
                b0.f(th);
            }
        }
    }

    public d f0(int i10) throws IOException {
        if (!this.f94350c) {
            this.f94348a.f0(i10);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public void flush() throws IOException {
        if (!this.f94350c) {
            c cVar = this.f94348a;
            long j10 = cVar.f94277b;
            if (j10 > 0) {
                this.f94349b.R0(cVar, j10);
            }
            this.f94349b.flush();
            return;
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d h0(long j10) throws IOException {
        if (!this.f94350c) {
            this.f94348a.h0(j10);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d h3(y yVar, long j10) throws IOException {
        while (j10 > 0) {
            long J3 = yVar.J3(this.f94348a, j10);
            if (J3 != -1) {
                j10 -= J3;
                z0();
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    public boolean isOpen() {
        return !this.f94350c;
    }

    public OutputStream outputStream() {
        return new a();
    }

    public d r2(int i10) throws IOException {
        if (!this.f94350c) {
            this.f94348a.r2(i10);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public z timeout() {
        return this.f94349b.timeout();
    }

    public String toString() {
        return "buffer(" + this.f94349b + ")";
    }

    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!this.f94350c) {
            int write = this.f94348a.write(byteBuffer);
            z0();
            return write;
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d write(byte[] bArr) throws IOException {
        if (!this.f94350c) {
            this.f94348a.write(bArr);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d write(byte[] bArr, int i10, int i11) throws IOException {
        if (!this.f94350c) {
            this.f94348a.write(bArr, i10, i11);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d writeByte(int i10) throws IOException {
        if (!this.f94350c) {
            this.f94348a.writeByte(i10);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d writeInt(int i10) throws IOException {
        if (!this.f94350c) {
            this.f94348a.writeInt(i10);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d writeLong(long j10) throws IOException {
        if (!this.f94350c) {
            this.f94348a.writeLong(j10);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d writeShort(int i10) throws IOException {
        if (!this.f94350c) {
            this.f94348a.writeShort(i10);
            return z0();
        }
        throw new IllegalStateException(l.f58357d);
    }

    public d z0() throws IOException {
        if (!this.f94350c) {
            long g10 = this.f94348a.g();
            if (g10 > 0) {
                this.f94349b.R0(this.f94348a, g10);
            }
            return this;
        }
        throw new IllegalStateException(l.f58357d);
    }
}
