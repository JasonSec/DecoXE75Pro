package okio;

import com.tplink.tpm5.component.account.cooperation.view.l;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import kotlin.text.y;
import org.xbill.DNS.TTL;

final class u implements e {

    /* renamed from: a  reason: collision with root package name */
    public final c f94352a = new c();

    /* renamed from: b  reason: collision with root package name */
    public final y f94353b;

    /* renamed from: c  reason: collision with root package name */
    boolean f94354c;

    class a extends InputStream {
        a() {
        }

        public int available() throws IOException {
            u uVar = u.this;
            if (!uVar.f94354c) {
                return (int) Math.min(uVar.f94352a.f94277b, TTL.MAX_VALUE);
            }
            throw new IOException(l.f58357d);
        }

        public void close() throws IOException {
            u.this.close();
        }

        public int read() throws IOException {
            u uVar = u.this;
            if (!uVar.f94354c) {
                c cVar = uVar.f94352a;
                if (cVar.f94277b == 0 && uVar.f94353b.J3(cVar, 8192) == -1) {
                    return -1;
                }
                return u.this.f94352a.readByte() & 255;
            }
            throw new IOException(l.f58357d);
        }

        public int read(byte[] bArr, int i10, int i11) throws IOException {
            if (!u.this.f94354c) {
                b0.b((long) bArr.length, (long) i10, (long) i11);
                u uVar = u.this;
                c cVar = uVar.f94352a;
                if (cVar.f94277b == 0 && uVar.f94353b.J3(cVar, 8192) == -1) {
                    return -1;
                }
                return u.this.f94352a.read(bArr, i10, i11);
            }
            throw new IOException(l.f58357d);
        }

        public String toString() {
            return u.this + ".inputStream()";
        }
    }

    u(y yVar) {
        if (yVar != null) {
            this.f94353b = yVar;
            return;
        }
        throw new NullPointerException("source == null");
    }

    public String B3(long j10, Charset charset) throws IOException {
        J1(j10);
        if (charset != null) {
            return this.f94352a.B3(j10, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long C2() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 1
            r6.J1(r0)
            r0 = 0
            r1 = r0
        L_0x0007:
            int r2 = r1 + 1
            long r3 = (long) r2
            boolean r3 = r6.request(r3)
            if (r3 == 0) goto L_0x0040
            okio.c r3 = r6.f94352a
            long r4 = (long) r1
            byte r3 = r3.x(r4)
            r4 = 48
            if (r3 < r4) goto L_0x001f
            r4 = 57
            if (r3 <= r4) goto L_0x0026
        L_0x001f:
            if (r1 != 0) goto L_0x0028
            r4 = 45
            if (r3 == r4) goto L_0x0026
            goto L_0x0028
        L_0x0026:
            r1 = r2
            goto L_0x0007
        L_0x0028:
            if (r1 == 0) goto L_0x002b
            goto L_0x0040
        L_0x002b:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)
            r2[r0] = r3
            java.lang.String r0 = "Expected leading [0-9] or '-' character but was %#x"
            java.lang.String r0 = java.lang.String.format(r0, r2)
            r1.<init>(r0)
            throw r1
        L_0x0040:
            okio.c r0 = r6.f94352a
            long r0 = r0.C2()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.u.C2():long");
    }

    public String F0(long j10) throws IOException {
        if (j10 >= 0) {
            long j11 = j10 == Long.MAX_VALUE ? Long.MAX_VALUE : j10 + 1;
            long v02 = v0((byte) 10, 0, j11);
            if (v02 != -1) {
                return this.f94352a.U(v02);
            }
            if (j11 < Long.MAX_VALUE && request(j11) && this.f94352a.x(j11 - 1) == 13 && request(1 + j11) && this.f94352a.x(j11) == 10) {
                return this.f94352a.U(j11);
            }
            c cVar = new c();
            c cVar2 = this.f94352a;
            cVar2.l(cVar, 0, Math.min(32, cVar2.x1()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.f94352a.x1(), j10) + " content=" + cVar.a3().hex() + y.F);
        }
        throw new IllegalArgumentException("limit < 0: " + j10);
    }

    public long I1(ByteString byteString, long j10) throws IOException {
        if (!this.f94354c) {
            while (true) {
                long I1 = this.f94352a.I1(byteString, j10);
                if (I1 != -1) {
                    return I1;
                }
                c cVar = this.f94352a;
                long j11 = cVar.f94277b;
                if (this.f94353b.J3(cVar, 8192) == -1) {
                    return -1;
                }
                j10 = Math.max(j10, j11);
            }
        } else {
            throw new IllegalStateException(l.f58357d);
        }
    }

    public void J1(long j10) throws IOException {
        if (!request(j10)) {
            throw new EOFException();
        }
    }

    public long J3(c cVar, long j10) throws IOException {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j10 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        } else if (!this.f94354c) {
            c cVar2 = this.f94352a;
            if (cVar2.f94277b == 0 && this.f94353b.J3(cVar2, 8192) == -1) {
                return -1;
            }
            return this.f94352a.J3(cVar, Math.min(j10, this.f94352a.f94277b));
        } else {
            throw new IllegalStateException(l.f58357d);
        }
    }

    public long K3(x xVar) throws IOException {
        if (xVar != null) {
            long j10 = 0;
            while (this.f94353b.J3(this.f94352a, 8192) != -1) {
                long g10 = this.f94352a.g();
                if (g10 > 0) {
                    j10 += g10;
                    xVar.R0(this.f94352a, g10);
                }
            }
            if (this.f94352a.x1() <= 0) {
                return j10;
            }
            long x12 = j10 + this.f94352a.x1();
            c cVar = this.f94352a;
            xVar.R0(cVar, cVar.x1());
            return x12;
        }
        throw new IllegalArgumentException("sink == null");
    }

    public boolean P0(long j10, ByteString byteString) throws IOException {
        return i1(j10, byteString, 0, byteString.size());
    }

    public long P1(byte b10) throws IOException {
        return v0(b10, 0, Long.MAX_VALUE);
    }

    public String R2(Charset charset) throws IOException {
        if (charset != null) {
            this.f94352a.U0(this.f94353b);
            return this.f94352a.R2(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    public String T1(long j10) throws IOException {
        J1(j10);
        return this.f94352a.T1(j10);
    }

    public long U3() throws IOException {
        J1(1);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!request((long) i11)) {
                break;
            }
            byte x10 = this.f94352a.x((long) i10);
            if ((x10 >= 48 && x10 <= 57) || ((x10 >= 97 && x10 <= 102) || (x10 >= 65 && x10 <= 70))) {
                i10 = i11;
            } else if (i10 == 0) {
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", new Object[]{Byte.valueOf(x10)}));
            }
        }
        return this.f94352a.U3();
    }

    public InputStream V() {
        return new a();
    }

    public int V3(p pVar) throws IOException {
        if (!this.f94354c) {
            do {
                int D0 = this.f94352a.D0(pVar, true);
                if (D0 == -1) {
                    return -1;
                }
                if (D0 != -2) {
                    this.f94352a.skip((long) pVar.f94325a[D0].size());
                    return D0;
                }
            } while (this.f94353b.J3(this.f94352a, 8192) != -1);
            return -1;
        }
        throw new IllegalStateException(l.f58357d);
    }

    public int W2() throws IOException {
        long j10;
        J1(1);
        byte x10 = this.f94352a.x(0);
        if ((x10 & 224) == 192) {
            j10 = 2;
        } else if ((x10 & 240) == 224) {
            j10 = 3;
        } else {
            if ((x10 & 248) == 240) {
                j10 = 4;
            }
            return this.f94352a.W2();
        }
        J1(j10);
        return this.f94352a.W2();
    }

    public long Z(ByteString byteString, long j10) throws IOException {
        if (!this.f94354c) {
            while (true) {
                long Z = this.f94352a.Z(byteString, j10);
                if (Z != -1) {
                    return Z;
                }
                c cVar = this.f94352a;
                long j11 = cVar.f94277b;
                if (this.f94353b.J3(cVar, 8192) == -1) {
                    return -1;
                }
                j10 = Math.max(j10, (j11 - ((long) byteString.size())) + 1);
            }
        } else {
            throw new IllegalStateException(l.f58357d);
        }
    }

    public ByteString a2(long j10) throws IOException {
        J1(j10);
        return this.f94352a.a2(j10);
    }

    public ByteString a3() throws IOException {
        this.f94352a.U0(this.f94353b);
        return this.f94352a.a3();
    }

    public c buffer() {
        return this.f94352a;
    }

    public void close() throws IOException {
        if (!this.f94354c) {
            this.f94354c = true;
            this.f94353b.close();
            this.f94352a.a();
        }
    }

    public c f() {
        return this.f94352a;
    }

    public String f1() throws IOException {
        return F0(Long.MAX_VALUE);
    }

    public boolean i1(long j10, ByteString byteString, int i10, int i11) throws IOException {
        if (this.f94354c) {
            throw new IllegalStateException(l.f58357d);
        } else if (j10 < 0 || i10 < 0 || i11 < 0 || byteString.size() - i10 < i11) {
            return false;
        } else {
            for (int i12 = 0; i12 < i11; i12++) {
                long j11 = ((long) i12) + j10;
                if (!request(1 + j11) || this.f94352a.x(j11) != byteString.getByte(i10 + i12)) {
                    return false;
                }
            }
            return true;
        }
    }

    public boolean isOpen() {
        return !this.f94354c;
    }

    public byte[] m1(long j10) throws IOException {
        J1(j10);
        return this.f94352a.m1(j10);
    }

    public long o0(ByteString byteString) throws IOException {
        return Z(byteString, 0);
    }

    public short o1() throws IOException {
        J1(2);
        return this.f94352a.o1();
    }

    public byte[] p2() throws IOException {
        this.f94352a.U0(this.f94353b);
        return this.f94352a.p2();
    }

    public e peek() {
        return o.d(new q(this));
    }

    public int read(ByteBuffer byteBuffer) throws IOException {
        c cVar = this.f94352a;
        if (cVar.f94277b == 0 && this.f94353b.J3(cVar, 8192) == -1) {
            return -1;
        }
        return this.f94352a.read(byteBuffer);
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        long j10 = (long) i11;
        b0.b((long) bArr.length, (long) i10, j10);
        c cVar = this.f94352a;
        if (cVar.f94277b == 0 && this.f94353b.J3(cVar, 8192) == -1) {
            return -1;
        }
        return this.f94352a.read(bArr, i10, (int) Math.min(j10, this.f94352a.f94277b));
    }

    public byte readByte() throws IOException {
        J1(1);
        return this.f94352a.readByte();
    }

    public void readFully(byte[] bArr) throws IOException {
        try {
            J1((long) bArr.length);
            this.f94352a.readFully(bArr);
        } catch (EOFException e10) {
            int i10 = 0;
            while (true) {
                c cVar = this.f94352a;
                long j10 = cVar.f94277b;
                if (j10 > 0) {
                    int read = cVar.read(bArr, i10, (int) j10);
                    if (read != -1) {
                        i10 += read;
                    } else {
                        throw new AssertionError();
                    }
                } else {
                    throw e10;
                }
            }
        }
    }

    public int readInt() throws IOException {
        J1(4);
        return this.f94352a.readInt();
    }

    public long readLong() throws IOException {
        J1(8);
        return this.f94352a.readLong();
    }

    public short readShort() throws IOException {
        J1(2);
        return this.f94352a.readShort();
    }

    public boolean request(long j10) throws IOException {
        c cVar;
        if (j10 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        } else if (!this.f94354c) {
            do {
                cVar = this.f94352a;
                if (cVar.f94277b >= j10) {
                    return true;
                }
            } while (this.f94353b.J3(cVar, 8192) != -1);
            return false;
        } else {
            throw new IllegalStateException(l.f58357d);
        }
    }

    public int s3() throws IOException {
        J1(4);
        return this.f94352a.s3();
    }

    public void skip(long j10) throws IOException {
        if (!this.f94354c) {
            while (j10 > 0) {
                c cVar = this.f94352a;
                if (cVar.f94277b == 0 && this.f94353b.J3(cVar, 8192) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j10, this.f94352a.x1());
                this.f94352a.skip(min);
                j10 -= min;
            }
            return;
        }
        throw new IllegalStateException(l.f58357d);
    }

    public long t0(byte b10, long j10) throws IOException {
        return v0(b10, j10, Long.MAX_VALUE);
    }

    public long t1() throws IOException {
        J1(8);
        return this.f94352a.t1();
    }

    public z timeout() {
        return this.f94353b.timeout();
    }

    public String toString() {
        return "buffer(" + this.f94353b + ")";
    }

    public void u0(c cVar, long j10) throws IOException {
        try {
            J1(j10);
            this.f94352a.u0(cVar, j10);
        } catch (EOFException e10) {
            cVar.U0(this.f94352a);
            throw e10;
        }
    }

    public long v0(byte b10, long j10, long j11) throws IOException {
        if (this.f94354c) {
            throw new IllegalStateException(l.f58357d);
        } else if (j10 < 0 || j11 < j10) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", new Object[]{Long.valueOf(j10), Long.valueOf(j11)}));
        } else {
            while (j10 < j11) {
                long v02 = this.f94352a.v0(b10, j10, j11);
                if (v02 == -1) {
                    c cVar = this.f94352a;
                    long j12 = cVar.f94277b;
                    if (j12 >= j11 || this.f94353b.J3(cVar, 8192) == -1) {
                        break;
                    }
                    j10 = Math.max(j10, j12);
                } else {
                    return v02;
                }
            }
            return -1;
        }
    }

    public boolean v2() throws IOException {
        if (!this.f94354c) {
            return this.f94352a.v2() && this.f94353b.J3(this.f94352a, 8192) == -1;
        }
        throw new IllegalStateException(l.f58357d);
    }

    public long w0(ByteString byteString) throws IOException {
        return I1(byteString, 0);
    }

    public String x3() throws IOException {
        this.f94352a.U0(this.f94353b);
        return this.f94352a.x3();
    }

    @Nullable
    public String y0() throws IOException {
        long P1 = P1((byte) 10);
        if (P1 != -1) {
            return this.f94352a.U(P1);
        }
        long j10 = this.f94352a.f94277b;
        if (j10 != 0) {
            return T1(j10);
        }
        return null;
    }
}
