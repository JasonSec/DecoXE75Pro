package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Utf8;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class CodedOutputStream extends t {

    /* renamed from: c  reason: collision with root package name */
    private static final Logger f10445c = Logger.getLogger(CodedOutputStream.class.getName());
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f10446d = y3.S();
    @Deprecated

    /* renamed from: e  reason: collision with root package name */
    public static final int f10447e = 4;

    /* renamed from: f  reason: collision with root package name */
    public static final int f10448f = 4096;

    /* renamed from: a  reason: collision with root package name */
    y f10449a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f10450b;

    public static class OutOfSpaceException extends IOException {
        private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        private static final long serialVersionUID = -6947486886997889499L;

        OutOfSpaceException() {
            super(MESSAGE);
        }

        OutOfSpaceException(String str) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str);
        }

        OutOfSpaceException(String str, Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th2);
        }

        OutOfSpaceException(Throwable th2) {
            super(MESSAGE, th2);
        }
    }

    private static abstract class b extends CodedOutputStream {

        /* renamed from: g  reason: collision with root package name */
        final byte[] f10451g;

        /* renamed from: h  reason: collision with root package name */
        final int f10452h;

        /* renamed from: i  reason: collision with root package name */
        int f10453i;

        /* renamed from: j  reason: collision with root package name */
        int f10454j;

        b(int i10) {
            super();
            if (i10 >= 0) {
                byte[] bArr = new byte[Math.max(i10, 20)];
                this.f10451g = bArr;
                this.f10452h = bArr.length;
                return;
            }
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }

        public final int f1() {
            return this.f10454j;
        }

        /* access modifiers changed from: package-private */
        public final void j2(byte b10) {
            byte[] bArr = this.f10451g;
            int i10 = this.f10453i;
            this.f10453i = i10 + 1;
            bArr[i10] = b10;
            this.f10454j++;
        }

        /* access modifiers changed from: package-private */
        public final void k2(int i10) {
            byte[] bArr = this.f10451g;
            int i11 = this.f10453i;
            int i12 = i11 + 1;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i12 + 1;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i13 + 1;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f10453i = i14 + 1;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
            this.f10454j += 4;
        }

        /* access modifiers changed from: package-private */
        public final void l2(long j10) {
            byte[] bArr = this.f10451g;
            int i10 = this.f10453i;
            int i11 = i10 + 1;
            bArr[i10] = (byte) ((int) (j10 & 255));
            int i12 = i11 + 1;
            bArr[i11] = (byte) ((int) ((j10 >> 8) & 255));
            int i13 = i12 + 1;
            bArr[i12] = (byte) ((int) ((j10 >> 16) & 255));
            int i14 = i13 + 1;
            bArr[i13] = (byte) ((int) (255 & (j10 >> 24)));
            int i15 = i14 + 1;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i15 + 1;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i16 + 1;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f10453i = i17 + 1;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            this.f10454j += 8;
        }

        /* access modifiers changed from: package-private */
        public final void m2(int i10) {
            if (i10 >= 0) {
                o2(i10);
            } else {
                p2((long) i10);
            }
        }

        /* access modifiers changed from: package-private */
        public final void n2(int i10, int i11) {
            o2(WireFormat.c(i10, i11));
        }

        /* access modifiers changed from: package-private */
        public final void o2(int i10) {
            if (CodedOutputStream.f10446d) {
                long j10 = (long) this.f10453i;
                while ((i10 & -128) != 0) {
                    byte[] bArr = this.f10451g;
                    int i11 = this.f10453i;
                    this.f10453i = i11 + 1;
                    y3.d0(bArr, (long) i11, (byte) ((i10 & 127) | 128));
                    i10 >>>= 7;
                }
                byte[] bArr2 = this.f10451g;
                int i12 = this.f10453i;
                this.f10453i = i12 + 1;
                y3.d0(bArr2, (long) i12, (byte) i10);
                this.f10454j += (int) (((long) this.f10453i) - j10);
                return;
            }
            while ((i10 & -128) != 0) {
                byte[] bArr3 = this.f10451g;
                int i13 = this.f10453i;
                this.f10453i = i13 + 1;
                bArr3[i13] = (byte) ((i10 & 127) | 128);
                this.f10454j++;
                i10 >>>= 7;
            }
            byte[] bArr4 = this.f10451g;
            int i14 = this.f10453i;
            this.f10453i = i14 + 1;
            bArr4[i14] = (byte) i10;
            this.f10454j++;
        }

        /* access modifiers changed from: package-private */
        public final void p2(long j10) {
            if (CodedOutputStream.f10446d) {
                long j11 = (long) this.f10453i;
                while ((j10 & -128) != 0) {
                    byte[] bArr = this.f10451g;
                    int i10 = this.f10453i;
                    this.f10453i = i10 + 1;
                    y3.d0(bArr, (long) i10, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f10451g;
                int i11 = this.f10453i;
                this.f10453i = i11 + 1;
                y3.d0(bArr2, (long) i11, (byte) ((int) j10));
                this.f10454j += (int) (((long) this.f10453i) - j11);
                return;
            }
            while ((j10 & -128) != 0) {
                byte[] bArr3 = this.f10451g;
                int i12 = this.f10453i;
                this.f10453i = i12 + 1;
                bArr3[i12] = (byte) ((((int) j10) & 127) | 128);
                this.f10454j++;
                j10 >>>= 7;
            }
            byte[] bArr4 = this.f10451g;
            int i13 = this.f10453i;
            this.f10453i = i13 + 1;
            bArr4[i13] = (byte) ((int) j10);
            this.f10454j++;
        }

        public final int r1() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    private static class c extends CodedOutputStream {

        /* renamed from: g  reason: collision with root package name */
        private final byte[] f10455g;

        /* renamed from: h  reason: collision with root package name */
        private final int f10456h;

        /* renamed from: i  reason: collision with root package name */
        private final int f10457i;

        /* renamed from: j  reason: collision with root package name */
        private int f10458j;

        c(byte[] bArr, int i10, int i11) {
            super();
            if (bArr != null) {
                int i12 = i10 + i11;
                if ((i10 | i11 | (bArr.length - i12)) >= 0) {
                    this.f10455g = bArr;
                    this.f10456h = i10;
                    this.f10458j = i10;
                    this.f10457i = i12;
                    return;
                }
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)}));
            }
            throw new NullPointerException("buffer");
        }

        public final void C1(int i10) throws IOException {
            try {
                byte[] bArr = this.f10455g;
                int i11 = this.f10458j;
                int i12 = i11 + 1;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i12 + 1;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i13 + 1;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f10458j = i14 + 1;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f10458j), Integer.valueOf(this.f10457i), 1}), e10);
            }
        }

        public final void D1(long j10) throws IOException {
            try {
                byte[] bArr = this.f10455g;
                int i10 = this.f10458j;
                int i11 = i10 + 1;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i11 + 1;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i12 + 1;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i13 + 1;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i14 + 1;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i15 + 1;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i16 + 1;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f10458j = i17 + 1;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f10458j), Integer.valueOf(this.f10457i), 1}), e10);
            }
        }

        public final void J1(int i10) throws IOException {
            if (i10 >= 0) {
                h2(i10);
            } else {
                i2((long) i10);
            }
        }

        public final void L1(int i10, y1 y1Var) throws IOException {
            g2(i10, 2);
            N1(y1Var);
        }

        /* access modifiers changed from: package-private */
        public final void M1(int i10, y1 y1Var, w2 w2Var) throws IOException {
            g2(i10, 2);
            h2(((a) y1Var).A0(w2Var));
            w2Var.g(y1Var, this.f10449a);
        }

        public final void N1(y1 y1Var) throws IOException {
            h2(y1Var.o0());
            y1Var.R1(this);
        }

        public final void O(int i10, ByteString byteString) throws IOException {
            g2(i10, 2);
            z1(byteString);
        }

        /* access modifiers changed from: package-private */
        public final void O1(y1 y1Var, w2 w2Var) throws IOException {
            h2(((a) y1Var).A0(w2Var));
            w2Var.g(y1Var, this.f10449a);
        }

        public final void P1(int i10, y1 y1Var) throws IOException {
            g2(1, 3);
            p(2, i10);
            L1(3, y1Var);
            g2(1, 4);
        }

        public final void T(byte b10) throws IOException {
            try {
                byte[] bArr = this.f10455g;
                int i10 = this.f10458j;
                this.f10458j = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f10458j), Integer.valueOf(this.f10457i), 1}), e10);
            }
        }

        public final void T1(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                V(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer duplicate = byteBuffer.duplicate();
            duplicate.clear();
            U(duplicate);
        }

        public final void U(ByteBuffer byteBuffer) throws IOException {
            int remaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f10455g, this.f10458j, remaining);
                this.f10458j += remaining;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f10458j), Integer.valueOf(this.f10457i), Integer.valueOf(remaining)}), e10);
            }
        }

        public final void V(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f10455g, this.f10458j, i11);
                this.f10458j += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f10458j), Integer.valueOf(this.f10457i), Integer.valueOf(i11)}), e10);
            }
        }

        public final void W(ByteBuffer byteBuffer) throws IOException {
            U(byteBuffer);
        }

        public final void X(byte[] bArr, int i10, int i11) throws IOException {
            V(bArr, i10, i11);
        }

        public final void Y1(int i10, ByteString byteString) throws IOException {
            g2(1, 3);
            p(2, i10);
            O(3, byteString);
            g2(1, 4);
        }

        public final void c(int i10, int i11) throws IOException {
            g2(i10, 5);
            C1(i11);
        }

        public void e1() {
        }

        public final void f(int i10, String str) throws IOException {
            g2(i10, 2);
            f2(str);
        }

        public final int f1() {
            return this.f10458j - this.f10456h;
        }

        public final void f2(String str) throws IOException {
            int i10;
            int i11 = this.f10458j;
            try {
                int Z0 = CodedOutputStream.Z0(str.length() * 3);
                int Z02 = CodedOutputStream.Z0(str.length());
                if (Z02 == Z0) {
                    int i12 = i11 + Z02;
                    this.f10458j = i12;
                    i10 = Utf8.i(str, this.f10455g, i12, r1());
                    this.f10458j = i11;
                    h2((i10 - i11) - Z02);
                } else {
                    h2(Utf8.k(str));
                    i10 = Utf8.i(str, this.f10455g, this.f10458j, r1());
                }
                this.f10458j = i10;
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.f10458j = i11;
                g1(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException((Throwable) e11);
            }
        }

        public final void g(int i10, long j10) throws IOException {
            g2(i10, 0);
            i2(j10);
        }

        public final void g2(int i10, int i11) throws IOException {
            h2(WireFormat.c(i10, i11));
        }

        public final void h2(int i10) throws IOException {
            if (!CodedOutputStream.f10446d || e.c() || r1() < 5) {
                while ((i10 & -128) != 0) {
                    byte[] bArr = this.f10455g;
                    int i11 = this.f10458j;
                    this.f10458j = i11 + 1;
                    bArr[i11] = (byte) ((i10 & 127) | 128);
                    i10 >>>= 7;
                }
                try {
                    byte[] bArr2 = this.f10455g;
                    int i12 = this.f10458j;
                    this.f10458j = i12 + 1;
                    bArr2[i12] = (byte) i10;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f10458j), Integer.valueOf(this.f10457i), 1}), e10);
                }
            } else if ((i10 & -128) == 0) {
                byte[] bArr3 = this.f10455g;
                int i13 = this.f10458j;
                this.f10458j = i13 + 1;
                y3.d0(bArr3, (long) i13, (byte) i10);
            } else {
                byte[] bArr4 = this.f10455g;
                int i14 = this.f10458j;
                this.f10458j = i14 + 1;
                y3.d0(bArr4, (long) i14, (byte) (i10 | 128));
                int i15 = i10 >>> 7;
                if ((i15 & -128) == 0) {
                    byte[] bArr5 = this.f10455g;
                    int i16 = this.f10458j;
                    this.f10458j = i16 + 1;
                    y3.d0(bArr5, (long) i16, (byte) i15);
                    return;
                }
                byte[] bArr6 = this.f10455g;
                int i17 = this.f10458j;
                this.f10458j = i17 + 1;
                y3.d0(bArr6, (long) i17, (byte) (i15 | 128));
                int i18 = i15 >>> 7;
                if ((i18 & -128) == 0) {
                    byte[] bArr7 = this.f10455g;
                    int i19 = this.f10458j;
                    this.f10458j = i19 + 1;
                    y3.d0(bArr7, (long) i19, (byte) i18);
                    return;
                }
                byte[] bArr8 = this.f10455g;
                int i20 = this.f10458j;
                this.f10458j = i20 + 1;
                y3.d0(bArr8, (long) i20, (byte) (i18 | 128));
                int i21 = i18 >>> 7;
                if ((i21 & -128) == 0) {
                    byte[] bArr9 = this.f10455g;
                    int i22 = this.f10458j;
                    this.f10458j = i22 + 1;
                    y3.d0(bArr9, (long) i22, (byte) i21);
                    return;
                }
                byte[] bArr10 = this.f10455g;
                int i23 = this.f10458j;
                this.f10458j = i23 + 1;
                y3.d0(bArr10, (long) i23, (byte) (i21 | 128));
                byte[] bArr11 = this.f10455g;
                int i24 = this.f10458j;
                this.f10458j = i24 + 1;
                y3.d0(bArr11, (long) i24, (byte) (i21 >>> 7));
            }
        }

        public final void i(int i10, int i11) throws IOException {
            g2(i10, 0);
            J1(i11);
        }

        public final void i2(long j10) throws IOException {
            if (!CodedOutputStream.f10446d || r1() < 10) {
                while ((j10 & -128) != 0) {
                    byte[] bArr = this.f10455g;
                    int i10 = this.f10458j;
                    this.f10458j = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) & 127) | 128);
                    j10 >>>= 7;
                }
                try {
                    byte[] bArr2 = this.f10455g;
                    int i11 = this.f10458j;
                    this.f10458j = i11 + 1;
                    bArr2[i11] = (byte) ((int) j10);
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.f10458j), Integer.valueOf(this.f10457i), 1}), e10);
                }
            } else {
                while ((j10 & -128) != 0) {
                    byte[] bArr3 = this.f10455g;
                    int i12 = this.f10458j;
                    this.f10458j = i12 + 1;
                    y3.d0(bArr3, (long) i12, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                byte[] bArr4 = this.f10455g;
                int i13 = this.f10458j;
                this.f10458j = i13 + 1;
                y3.d0(bArr4, (long) i13, (byte) ((int) j10));
            }
        }

        public final void p(int i10, int i11) throws IOException {
            g2(i10, 0);
            h2(i11);
        }

        public final int r1() {
            return this.f10457i - this.f10458j;
        }

        public final void t(int i10, long j10) throws IOException {
            g2(i10, 1);
            D1(j10);
        }

        public final void u1(int i10, byte[] bArr) throws IOException {
            v1(i10, bArr, 0, bArr.length);
        }

        public final void v1(int i10, byte[] bArr, int i11, int i12) throws IOException {
            g2(i10, 2);
            x1(bArr, i11, i12);
        }

        public final void x1(byte[] bArr, int i10, int i11) throws IOException {
            h2(i11);
            V(bArr, i10, i11);
        }

        public final void y(int i10, boolean z10) throws IOException {
            g2(i10, 0);
            T(z10 ? (byte) 1 : 0);
        }

        public final void y1(int i10, ByteBuffer byteBuffer) throws IOException {
            g2(i10, 2);
            h2(byteBuffer.capacity());
            T1(byteBuffer);
        }

        public final void z1(ByteString byteString) throws IOException {
            h2(byteString.size());
            byteString.writeTo((t) this);
        }
    }

    private static final class d extends b {

        /* renamed from: k  reason: collision with root package name */
        private final t f10459k;

        d(t tVar, int i10) {
            super(i10);
            if (tVar != null) {
                this.f10459k = tVar;
                return;
            }
            throw new NullPointerException("out");
        }

        private void q2() throws IOException {
            this.f10459k.V(this.f10451g, 0, this.f10453i);
            this.f10453i = 0;
        }

        private void r2(int i10) throws IOException {
            if (this.f10452h - this.f10453i < i10) {
                q2();
            }
        }

        public void C1(int i10) throws IOException {
            r2(4);
            k2(i10);
        }

        public void D1(long j10) throws IOException {
            r2(8);
            l2(j10);
        }

        public void J1(int i10) throws IOException {
            if (i10 >= 0) {
                h2(i10);
            } else {
                i2((long) i10);
            }
        }

        public void L1(int i10, y1 y1Var) throws IOException {
            g2(i10, 2);
            N1(y1Var);
        }

        /* access modifiers changed from: package-private */
        public void M1(int i10, y1 y1Var, w2 w2Var) throws IOException {
            g2(i10, 2);
            O1(y1Var, w2Var);
        }

        public void N1(y1 y1Var) throws IOException {
            h2(y1Var.o0());
            y1Var.R1(this);
        }

        public void O(int i10, ByteString byteString) throws IOException {
            g2(i10, 2);
            z1(byteString);
        }

        /* access modifiers changed from: package-private */
        public void O1(y1 y1Var, w2 w2Var) throws IOException {
            h2(((a) y1Var).A0(w2Var));
            w2Var.g(y1Var, this.f10449a);
        }

        public void P1(int i10, y1 y1Var) throws IOException {
            g2(1, 3);
            p(2, i10);
            L1(3, y1Var);
            g2(1, 4);
        }

        public void T(byte b10) throws IOException {
            if (this.f10453i == this.f10452h) {
                q2();
            }
            j2(b10);
        }

        public void T1(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                V(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer duplicate = byteBuffer.duplicate();
            duplicate.clear();
            U(duplicate);
        }

        public void U(ByteBuffer byteBuffer) throws IOException {
            e1();
            int remaining = byteBuffer.remaining();
            this.f10459k.U(byteBuffer);
            this.f10454j += remaining;
        }

        public void V(byte[] bArr, int i10, int i11) throws IOException {
            e1();
            this.f10459k.V(bArr, i10, i11);
            this.f10454j += i11;
        }

        public void W(ByteBuffer byteBuffer) throws IOException {
            e1();
            int remaining = byteBuffer.remaining();
            this.f10459k.W(byteBuffer);
            this.f10454j += remaining;
        }

        public void X(byte[] bArr, int i10, int i11) throws IOException {
            e1();
            this.f10459k.X(bArr, i10, i11);
            this.f10454j += i11;
        }

        public void Y1(int i10, ByteString byteString) throws IOException {
            g2(1, 3);
            p(2, i10);
            O(3, byteString);
            g2(1, 4);
        }

        public void c(int i10, int i11) throws IOException {
            r2(14);
            n2(i10, 5);
            k2(i11);
        }

        public void e1() throws IOException {
            if (this.f10453i > 0) {
                q2();
            }
        }

        public void f(int i10, String str) throws IOException {
            g2(i10, 2);
            f2(str);
        }

        public void f2(String str) throws IOException {
            int length = str.length() * 3;
            int Z0 = CodedOutputStream.Z0(length);
            int i10 = Z0 + length;
            int i11 = this.f10452h;
            if (i10 > i11) {
                byte[] bArr = new byte[length];
                int i12 = Utf8.i(str, bArr, 0, length);
                h2(i12);
                X(bArr, 0, i12);
                return;
            }
            if (i10 > i11 - this.f10453i) {
                q2();
            }
            int i13 = this.f10453i;
            try {
                int Z02 = CodedOutputStream.Z0(str.length());
                if (Z02 == Z0) {
                    int i14 = i13 + Z02;
                    this.f10453i = i14;
                    int i15 = Utf8.i(str, this.f10451g, i14, this.f10452h - i14);
                    this.f10453i = i13;
                    int i16 = (i15 - i13) - Z02;
                    o2(i16);
                    this.f10453i = i15;
                    this.f10454j += i16;
                    return;
                }
                int k10 = Utf8.k(str);
                o2(k10);
                this.f10453i = Utf8.i(str, this.f10451g, this.f10453i, k10);
                this.f10454j += k10;
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.f10454j -= this.f10453i - i13;
                this.f10453i = i13;
                g1(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException((Throwable) e11);
            }
        }

        public void g(int i10, long j10) throws IOException {
            r2(20);
            n2(i10, 0);
            p2(j10);
        }

        public void g2(int i10, int i11) throws IOException {
            h2(WireFormat.c(i10, i11));
        }

        public void h2(int i10) throws IOException {
            r2(5);
            o2(i10);
        }

        public void i(int i10, int i11) throws IOException {
            r2(20);
            n2(i10, 0);
            m2(i11);
        }

        public void i2(long j10) throws IOException {
            r2(10);
            p2(j10);
        }

        public void p(int i10, int i11) throws IOException {
            r2(20);
            n2(i10, 0);
            o2(i11);
        }

        public void t(int i10, long j10) throws IOException {
            r2(18);
            n2(i10, 1);
            l2(j10);
        }

        public void u1(int i10, byte[] bArr) throws IOException {
            v1(i10, bArr, 0, bArr.length);
        }

        public void v1(int i10, byte[] bArr, int i11, int i12) throws IOException {
            g2(i10, 2);
            x1(bArr, i11, i12);
        }

        public void x1(byte[] bArr, int i10, int i11) throws IOException {
            h2(i11);
            V(bArr, i10, i11);
        }

        public void y(int i10, boolean z10) throws IOException {
            r2(11);
            n2(i10, 0);
            j2(z10 ? (byte) 1 : 0);
        }

        public void y1(int i10, ByteBuffer byteBuffer) throws IOException {
            g2(i10, 2);
            h2(byteBuffer.capacity());
            T1(byteBuffer);
        }

        public void z1(ByteString byteString) throws IOException {
            h2(byteString.size());
            byteString.writeTo((t) this);
        }
    }

    private static final class e extends c {

        /* renamed from: k  reason: collision with root package name */
        private final ByteBuffer f10460k;

        /* renamed from: l  reason: collision with root package name */
        private int f10461l;

        e(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            this.f10460k = byteBuffer;
            this.f10461l = byteBuffer.position();
        }

        public void e1() {
            this.f10460k.position(this.f10461l + f1());
        }
    }

    private static final class f extends b {

        /* renamed from: k  reason: collision with root package name */
        private final OutputStream f10462k;

        f(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream != null) {
                this.f10462k = outputStream;
                return;
            }
            throw new NullPointerException("out");
        }

        private void q2() throws IOException {
            this.f10462k.write(this.f10451g, 0, this.f10453i);
            this.f10453i = 0;
        }

        private void r2(int i10) throws IOException {
            if (this.f10452h - this.f10453i < i10) {
                q2();
            }
        }

        public void C1(int i10) throws IOException {
            r2(4);
            k2(i10);
        }

        public void D1(long j10) throws IOException {
            r2(8);
            l2(j10);
        }

        public void J1(int i10) throws IOException {
            if (i10 >= 0) {
                h2(i10);
            } else {
                i2((long) i10);
            }
        }

        public void L1(int i10, y1 y1Var) throws IOException {
            g2(i10, 2);
            N1(y1Var);
        }

        /* access modifiers changed from: package-private */
        public void M1(int i10, y1 y1Var, w2 w2Var) throws IOException {
            g2(i10, 2);
            O1(y1Var, w2Var);
        }

        public void N1(y1 y1Var) throws IOException {
            h2(y1Var.o0());
            y1Var.R1(this);
        }

        public void O(int i10, ByteString byteString) throws IOException {
            g2(i10, 2);
            z1(byteString);
        }

        /* access modifiers changed from: package-private */
        public void O1(y1 y1Var, w2 w2Var) throws IOException {
            h2(((a) y1Var).A0(w2Var));
            w2Var.g(y1Var, this.f10449a);
        }

        public void P1(int i10, y1 y1Var) throws IOException {
            g2(1, 3);
            p(2, i10);
            L1(3, y1Var);
            g2(1, 4);
        }

        public void T(byte b10) throws IOException {
            if (this.f10453i == this.f10452h) {
                q2();
            }
            j2(b10);
        }

        public void T1(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                V(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer duplicate = byteBuffer.duplicate();
            duplicate.clear();
            U(duplicate);
        }

        public void U(ByteBuffer byteBuffer) throws IOException {
            int remaining = byteBuffer.remaining();
            int i10 = this.f10452h;
            int i11 = this.f10453i;
            if (i10 - i11 >= remaining) {
                byteBuffer.get(this.f10451g, i11, remaining);
                this.f10453i += remaining;
            } else {
                int i12 = i10 - i11;
                byteBuffer.get(this.f10451g, i11, i12);
                remaining -= i12;
                this.f10453i = this.f10452h;
                this.f10454j += i12;
                q2();
                while (true) {
                    int i13 = this.f10452h;
                    if (remaining <= i13) {
                        break;
                    }
                    byteBuffer.get(this.f10451g, 0, i13);
                    this.f10462k.write(this.f10451g, 0, this.f10452h);
                    int i14 = this.f10452h;
                    remaining -= i14;
                    this.f10454j += i14;
                }
                byteBuffer.get(this.f10451g, 0, remaining);
                this.f10453i = remaining;
            }
            this.f10454j += remaining;
        }

        public void V(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f10452h;
            int i13 = this.f10453i;
            if (i12 - i13 >= i11) {
                System.arraycopy(bArr, i10, this.f10451g, i13, i11);
                this.f10453i += i11;
            } else {
                int i14 = i12 - i13;
                System.arraycopy(bArr, i10, this.f10451g, i13, i14);
                int i15 = i10 + i14;
                i11 -= i14;
                this.f10453i = this.f10452h;
                this.f10454j += i14;
                q2();
                if (i11 <= this.f10452h) {
                    System.arraycopy(bArr, i15, this.f10451g, 0, i11);
                    this.f10453i = i11;
                } else {
                    this.f10462k.write(bArr, i15, i11);
                }
            }
            this.f10454j += i11;
        }

        public void W(ByteBuffer byteBuffer) throws IOException {
            U(byteBuffer);
        }

        public void X(byte[] bArr, int i10, int i11) throws IOException {
            V(bArr, i10, i11);
        }

        public void Y1(int i10, ByteString byteString) throws IOException {
            g2(1, 3);
            p(2, i10);
            O(3, byteString);
            g2(1, 4);
        }

        public void c(int i10, int i11) throws IOException {
            r2(14);
            n2(i10, 5);
            k2(i11);
        }

        public void e1() throws IOException {
            if (this.f10453i > 0) {
                q2();
            }
        }

        public void f(int i10, String str) throws IOException {
            g2(i10, 2);
            f2(str);
        }

        public void f2(String str) throws IOException {
            int i10;
            int i11;
            try {
                int length = str.length() * 3;
                int Z0 = CodedOutputStream.Z0(length);
                int i12 = Z0 + length;
                int i13 = this.f10452h;
                if (i12 > i13) {
                    byte[] bArr = new byte[length];
                    int i14 = Utf8.i(str, bArr, 0, length);
                    h2(i14);
                    X(bArr, 0, i14);
                    return;
                }
                if (i12 > i13 - this.f10453i) {
                    q2();
                }
                int Z02 = CodedOutputStream.Z0(str.length());
                i10 = this.f10453i;
                if (Z02 == Z0) {
                    int i15 = i10 + Z02;
                    this.f10453i = i15;
                    int i16 = Utf8.i(str, this.f10451g, i15, this.f10452h - i15);
                    this.f10453i = i10;
                    i11 = (i16 - i10) - Z02;
                    o2(i11);
                    this.f10453i = i16;
                } else {
                    i11 = Utf8.k(str);
                    o2(i11);
                    this.f10453i = Utf8.i(str, this.f10451g, this.f10453i, i11);
                }
                this.f10454j += i11;
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.f10454j -= this.f10453i - i10;
                this.f10453i = i10;
                throw e10;
            } catch (ArrayIndexOutOfBoundsException e11) {
                throw new OutOfSpaceException((Throwable) e11);
            } catch (Utf8.UnpairedSurrogateException e12) {
                g1(str, e12);
            }
        }

        public void g(int i10, long j10) throws IOException {
            r2(20);
            n2(i10, 0);
            p2(j10);
        }

        public void g2(int i10, int i11) throws IOException {
            h2(WireFormat.c(i10, i11));
        }

        public void h2(int i10) throws IOException {
            r2(5);
            o2(i10);
        }

        public void i(int i10, int i11) throws IOException {
            r2(20);
            n2(i10, 0);
            m2(i11);
        }

        public void i2(long j10) throws IOException {
            r2(10);
            p2(j10);
        }

        public void p(int i10, int i11) throws IOException {
            r2(20);
            n2(i10, 0);
            o2(i11);
        }

        public void t(int i10, long j10) throws IOException {
            r2(18);
            n2(i10, 1);
            l2(j10);
        }

        public void u1(int i10, byte[] bArr) throws IOException {
            v1(i10, bArr, 0, bArr.length);
        }

        public void v1(int i10, byte[] bArr, int i11, int i12) throws IOException {
            g2(i10, 2);
            x1(bArr, i11, i12);
        }

        public void x1(byte[] bArr, int i10, int i11) throws IOException {
            h2(i11);
            V(bArr, i10, i11);
        }

        public void y(int i10, boolean z10) throws IOException {
            r2(11);
            n2(i10, 0);
            j2(z10 ? (byte) 1 : 0);
        }

        public void y1(int i10, ByteBuffer byteBuffer) throws IOException {
            g2(i10, 2);
            h2(byteBuffer.capacity());
            T1(byteBuffer);
        }

        public void z1(ByteString byteString) throws IOException {
            h2(byteString.size());
            byteString.writeTo((t) this);
        }
    }

    private static final class g extends CodedOutputStream {

        /* renamed from: g  reason: collision with root package name */
        private final ByteBuffer f10463g;

        /* renamed from: h  reason: collision with root package name */
        private final ByteBuffer f10464h;

        /* renamed from: i  reason: collision with root package name */
        private final int f10465i;

        g(ByteBuffer byteBuffer) {
            super();
            this.f10463g = byteBuffer;
            this.f10464h = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            this.f10465i = byteBuffer.position();
        }

        private void j2(String str) throws IOException {
            try {
                Utf8.j(str, this.f10464h);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException((Throwable) e10);
            }
        }

        public void C1(int i10) throws IOException {
            try {
                this.f10464h.putInt(i10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException((Throwable) e10);
            }
        }

        public void D1(long j10) throws IOException {
            try {
                this.f10464h.putLong(j10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException((Throwable) e10);
            }
        }

        public void J1(int i10) throws IOException {
            if (i10 >= 0) {
                h2(i10);
            } else {
                i2((long) i10);
            }
        }

        public void L1(int i10, y1 y1Var) throws IOException {
            g2(i10, 2);
            N1(y1Var);
        }

        /* access modifiers changed from: package-private */
        public void M1(int i10, y1 y1Var, w2 w2Var) throws IOException {
            g2(i10, 2);
            O1(y1Var, w2Var);
        }

        public void N1(y1 y1Var) throws IOException {
            h2(y1Var.o0());
            y1Var.R1(this);
        }

        public void O(int i10, ByteString byteString) throws IOException {
            g2(i10, 2);
            z1(byteString);
        }

        /* access modifiers changed from: package-private */
        public void O1(y1 y1Var, w2 w2Var) throws IOException {
            h2(((a) y1Var).A0(w2Var));
            w2Var.g(y1Var, this.f10449a);
        }

        public void P1(int i10, y1 y1Var) throws IOException {
            g2(1, 3);
            p(2, i10);
            L1(3, y1Var);
            g2(1, 4);
        }

        public void T(byte b10) throws IOException {
            try {
                this.f10464h.put(b10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException((Throwable) e10);
            }
        }

        public void T1(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                V(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer duplicate = byteBuffer.duplicate();
            duplicate.clear();
            U(duplicate);
        }

        public void U(ByteBuffer byteBuffer) throws IOException {
            try {
                this.f10464h.put(byteBuffer);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException((Throwable) e10);
            }
        }

        public void V(byte[] bArr, int i10, int i11) throws IOException {
            try {
                this.f10464h.put(bArr, i10, i11);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException((Throwable) e10);
            } catch (BufferOverflowException e11) {
                throw new OutOfSpaceException((Throwable) e11);
            }
        }

        public void W(ByteBuffer byteBuffer) throws IOException {
            U(byteBuffer);
        }

        public void X(byte[] bArr, int i10, int i11) throws IOException {
            V(bArr, i10, i11);
        }

        public void Y1(int i10, ByteString byteString) throws IOException {
            g2(1, 3);
            p(2, i10);
            O(3, byteString);
            g2(1, 4);
        }

        public void c(int i10, int i11) throws IOException {
            g2(i10, 5);
            C1(i11);
        }

        public void e1() {
            this.f10463g.position(this.f10464h.position());
        }

        public void f(int i10, String str) throws IOException {
            g2(i10, 2);
            f2(str);
        }

        public int f1() {
            return this.f10464h.position() - this.f10465i;
        }

        public void f2(String str) throws IOException {
            int position = this.f10464h.position();
            try {
                int Z0 = CodedOutputStream.Z0(str.length() * 3);
                int Z02 = CodedOutputStream.Z0(str.length());
                if (Z02 == Z0) {
                    int position2 = this.f10464h.position() + Z02;
                    this.f10464h.position(position2);
                    j2(str);
                    int position3 = this.f10464h.position();
                    this.f10464h.position(position);
                    h2(position3 - position2);
                    this.f10464h.position(position3);
                    return;
                }
                h2(Utf8.k(str));
                j2(str);
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.f10464h.position(position);
                g1(str, e10);
            } catch (IllegalArgumentException e11) {
                throw new OutOfSpaceException((Throwable) e11);
            }
        }

        public void g(int i10, long j10) throws IOException {
            g2(i10, 0);
            i2(j10);
        }

        public void g2(int i10, int i11) throws IOException {
            h2(WireFormat.c(i10, i11));
        }

        public void h2(int i10) throws IOException {
            while ((i10 & -128) != 0) {
                this.f10464h.put((byte) ((i10 & 127) | 128));
                i10 >>>= 7;
            }
            try {
                this.f10464h.put((byte) i10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException((Throwable) e10);
            }
        }

        public void i(int i10, int i11) throws IOException {
            g2(i10, 0);
            J1(i11);
        }

        public void i2(long j10) throws IOException {
            while ((-128 & j10) != 0) {
                this.f10464h.put((byte) ((((int) j10) & 127) | 128));
                j10 >>>= 7;
            }
            try {
                this.f10464h.put((byte) ((int) j10));
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException((Throwable) e10);
            }
        }

        public void p(int i10, int i11) throws IOException {
            g2(i10, 0);
            h2(i11);
        }

        public int r1() {
            return this.f10464h.remaining();
        }

        public void t(int i10, long j10) throws IOException {
            g2(i10, 1);
            D1(j10);
        }

        public void u1(int i10, byte[] bArr) throws IOException {
            v1(i10, bArr, 0, bArr.length);
        }

        public void v1(int i10, byte[] bArr, int i11, int i12) throws IOException {
            g2(i10, 2);
            x1(bArr, i11, i12);
        }

        public void x1(byte[] bArr, int i10, int i11) throws IOException {
            h2(i11);
            V(bArr, i10, i11);
        }

        public void y(int i10, boolean z10) throws IOException {
            g2(i10, 0);
            T(z10 ? (byte) 1 : 0);
        }

        public void y1(int i10, ByteBuffer byteBuffer) throws IOException {
            g2(i10, 2);
            h2(byteBuffer.capacity());
            T1(byteBuffer);
        }

        public void z1(ByteString byteString) throws IOException {
            h2(byteString.size());
            byteString.writeTo((t) this);
        }
    }

    private static final class h extends CodedOutputStream {

        /* renamed from: g  reason: collision with root package name */
        private final ByteBuffer f10466g;

        /* renamed from: h  reason: collision with root package name */
        private final ByteBuffer f10467h;

        /* renamed from: i  reason: collision with root package name */
        private final long f10468i;

        /* renamed from: j  reason: collision with root package name */
        private final long f10469j;

        /* renamed from: k  reason: collision with root package name */
        private final long f10470k;

        /* renamed from: l  reason: collision with root package name */
        private final long f10471l;

        /* renamed from: m  reason: collision with root package name */
        private long f10472m;

        h(ByteBuffer byteBuffer) {
            super();
            this.f10466g = byteBuffer;
            this.f10467h = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long i10 = y3.i(byteBuffer);
            this.f10468i = i10;
            long position = ((long) byteBuffer.position()) + i10;
            this.f10469j = position;
            long limit = i10 + ((long) byteBuffer.limit());
            this.f10470k = limit;
            this.f10471l = limit - 10;
            this.f10472m = position;
        }

        private int j2(long j10) {
            return (int) (j10 - this.f10468i);
        }

        static boolean k2() {
            return y3.T();
        }

        private void l2(long j10) {
            this.f10467h.position(j2(j10));
        }

        public void C1(int i10) throws IOException {
            this.f10467h.putInt(j2(this.f10472m), i10);
            this.f10472m += 4;
        }

        public void D1(long j10) throws IOException {
            this.f10467h.putLong(j2(this.f10472m), j10);
            this.f10472m += 8;
        }

        public void J1(int i10) throws IOException {
            if (i10 >= 0) {
                h2(i10);
            } else {
                i2((long) i10);
            }
        }

        public void L1(int i10, y1 y1Var) throws IOException {
            g2(i10, 2);
            N1(y1Var);
        }

        /* access modifiers changed from: package-private */
        public void M1(int i10, y1 y1Var, w2 w2Var) throws IOException {
            g2(i10, 2);
            O1(y1Var, w2Var);
        }

        public void N1(y1 y1Var) throws IOException {
            h2(y1Var.o0());
            y1Var.R1(this);
        }

        public void O(int i10, ByteString byteString) throws IOException {
            g2(i10, 2);
            z1(byteString);
        }

        /* access modifiers changed from: package-private */
        public void O1(y1 y1Var, w2 w2Var) throws IOException {
            h2(((a) y1Var).A0(w2Var));
            w2Var.g(y1Var, this.f10449a);
        }

        public void P1(int i10, y1 y1Var) throws IOException {
            g2(1, 3);
            p(2, i10);
            L1(3, y1Var);
            g2(1, 4);
        }

        public void T(byte b10) throws IOException {
            long j10 = this.f10472m;
            if (j10 < this.f10470k) {
                this.f10472m = 1 + j10;
                y3.b0(j10, b10);
                return;
            }
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Long.valueOf(this.f10472m), Long.valueOf(this.f10470k), 1}));
        }

        public void T1(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                V(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer duplicate = byteBuffer.duplicate();
            duplicate.clear();
            U(duplicate);
        }

        public void U(ByteBuffer byteBuffer) throws IOException {
            try {
                int remaining = byteBuffer.remaining();
                l2(this.f10472m);
                this.f10467h.put(byteBuffer);
                this.f10472m += (long) remaining;
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException((Throwable) e10);
            }
        }

        public void V(byte[] bArr, int i10, int i11) throws IOException {
            if (bArr != null && i10 >= 0 && i11 >= 0 && bArr.length - i11 >= i10) {
                long j10 = (long) i11;
                long j11 = this.f10472m;
                if (this.f10470k - j10 >= j11) {
                    y3.o(bArr, (long) i10, j11, j10);
                    this.f10472m += j10;
                    return;
                }
            }
            if (bArr == null) {
                throw new NullPointerException("value");
            }
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Long.valueOf(this.f10472m), Long.valueOf(this.f10470k), Integer.valueOf(i11)}));
        }

        public void W(ByteBuffer byteBuffer) throws IOException {
            U(byteBuffer);
        }

        public void X(byte[] bArr, int i10, int i11) throws IOException {
            V(bArr, i10, i11);
        }

        public void Y1(int i10, ByteString byteString) throws IOException {
            g2(1, 3);
            p(2, i10);
            O(3, byteString);
            g2(1, 4);
        }

        public void c(int i10, int i11) throws IOException {
            g2(i10, 5);
            C1(i11);
        }

        public void e1() {
            this.f10466g.position(j2(this.f10472m));
        }

        public void f(int i10, String str) throws IOException {
            g2(i10, 2);
            f2(str);
        }

        public int f1() {
            return (int) (this.f10472m - this.f10469j);
        }

        public void f2(String str) throws IOException {
            long j10 = this.f10472m;
            try {
                int Z0 = CodedOutputStream.Z0(str.length() * 3);
                int Z02 = CodedOutputStream.Z0(str.length());
                if (Z02 == Z0) {
                    int j22 = j2(this.f10472m) + Z02;
                    this.f10467h.position(j22);
                    Utf8.j(str, this.f10467h);
                    int position = this.f10467h.position() - j22;
                    h2(position);
                    this.f10472m += (long) position;
                    return;
                }
                int k10 = Utf8.k(str);
                h2(k10);
                l2(this.f10472m);
                Utf8.j(str, this.f10467h);
                this.f10472m += (long) k10;
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.f10472m = j10;
                l2(j10);
                g1(str, e10);
            } catch (IllegalArgumentException e11) {
                throw new OutOfSpaceException((Throwable) e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new OutOfSpaceException((Throwable) e12);
            }
        }

        public void g(int i10, long j10) throws IOException {
            g2(i10, 0);
            i2(j10);
        }

        public void g2(int i10, int i11) throws IOException {
            h2(WireFormat.c(i10, i11));
        }

        public void h2(int i10) throws IOException {
            long j10;
            if (this.f10472m <= this.f10471l) {
                while (true) {
                    int i11 = i10 & -128;
                    j10 = this.f10472m;
                    if (i11 == 0) {
                        break;
                    }
                    this.f10472m = j10 + 1;
                    y3.b0(j10, (byte) ((i10 & 127) | 128));
                    i10 >>>= 7;
                }
            } else {
                while (true) {
                    j10 = this.f10472m;
                    if (j10 >= this.f10470k) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Long.valueOf(this.f10472m), Long.valueOf(this.f10470k), 1}));
                    } else if ((i10 & -128) == 0) {
                        break;
                    } else {
                        this.f10472m = j10 + 1;
                        y3.b0(j10, (byte) ((i10 & 127) | 128));
                        i10 >>>= 7;
                    }
                }
            }
            this.f10472m = 1 + j10;
            y3.b0(j10, (byte) i10);
        }

        public void i(int i10, int i11) throws IOException {
            g2(i10, 0);
            J1(i11);
        }

        public void i2(long j10) throws IOException {
            if (this.f10472m <= this.f10471l) {
                while ((j10 & -128) != 0) {
                    long j11 = this.f10472m;
                    this.f10472m = j11 + 1;
                    y3.b0(j11, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                long j12 = this.f10472m;
                this.f10472m = 1 + j12;
                y3.b0(j12, (byte) ((int) j10));
                return;
            }
            while (true) {
                long j13 = this.f10472m;
                if (j13 >= this.f10470k) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Long.valueOf(this.f10472m), Long.valueOf(this.f10470k), 1}));
                } else if ((j10 & -128) == 0) {
                    this.f10472m = 1 + j13;
                    y3.b0(j13, (byte) ((int) j10));
                    return;
                } else {
                    this.f10472m = j13 + 1;
                    y3.b0(j13, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
            }
        }

        public void p(int i10, int i11) throws IOException {
            g2(i10, 0);
            h2(i11);
        }

        public int r1() {
            return (int) (this.f10470k - this.f10472m);
        }

        public void t(int i10, long j10) throws IOException {
            g2(i10, 1);
            D1(j10);
        }

        public void u1(int i10, byte[] bArr) throws IOException {
            v1(i10, bArr, 0, bArr.length);
        }

        public void v1(int i10, byte[] bArr, int i11, int i12) throws IOException {
            g2(i10, 2);
            x1(bArr, i11, i12);
        }

        public void x1(byte[] bArr, int i10, int i11) throws IOException {
            h2(i11);
            V(bArr, i10, i11);
        }

        public void y(int i10, boolean z10) throws IOException {
            g2(i10, 0);
            T(z10 ? (byte) 1 : 0);
        }

        public void y1(int i10, ByteBuffer byteBuffer) throws IOException {
            g2(i10, 2);
            h2(byteBuffer.capacity());
            T1(byteBuffer);
        }

        public void z1(ByteString byteString) throws IOException {
            h2(byteString.size());
            byteString.writeTo((t) this);
        }
    }

    private CodedOutputStream() {
    }

    public static int A0(int i10, k1 k1Var) {
        return (X0(1) * 2) + Y0(2, i10) + B0(3, k1Var);
    }

    public static int B0(int i10, k1 k1Var) {
        return X0(i10) + C0(k1Var);
    }

    public static int C0(k1 k1Var) {
        return D0(k1Var.f());
    }

    static int D0(int i10) {
        return Z0(i10) + i10;
    }

    public static int E0(int i10, y1 y1Var) {
        return (X0(1) * 2) + Y0(2, i10) + F0(3, y1Var);
    }

    public static int F0(int i10, y1 y1Var) {
        return X0(i10) + H0(y1Var);
    }

    static int G0(int i10, y1 y1Var, w2 w2Var) {
        return X0(i10) + I0(y1Var, w2Var);
    }

    public static int H0(y1 y1Var) {
        return D0(y1Var.o0());
    }

    static int I0(y1 y1Var, w2 w2Var) {
        return D0(((a) y1Var).A0(w2Var));
    }

    static int J0(int i10) {
        if (i10 > 4096) {
            return 4096;
        }
        return i10;
    }

    public static int K0(int i10, ByteString byteString) {
        return (X0(1) * 2) + Y0(2, i10) + g0(3, byteString);
    }

    @Deprecated
    public static int L0(int i10) {
        return Z0(i10);
    }

    @Deprecated
    public static int M0(long j10) {
        return b1(j10);
    }

    public static int N0(int i10, int i11) {
        return X0(i10) + O0(i11);
    }

    public static int O0(int i10) {
        return 4;
    }

    public static int P0(int i10, long j10) {
        return X0(i10) + Q0(j10);
    }

    public static int Q0(long j10) {
        return 8;
    }

    public static int R0(int i10, int i11) {
        return X0(i10) + S0(i11);
    }

    public static int S0(int i10) {
        return Z0(c1(i10));
    }

    public static int T0(int i10, long j10) {
        return X0(i10) + U0(j10);
    }

    public static int U0(long j10) {
        return b1(d1(j10));
    }

    public static int V0(int i10, String str) {
        return X0(i10) + W0(str);
    }

    public static int W0(String str) {
        int i10;
        try {
            i10 = Utf8.k(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            i10 = str.getBytes(h1.f10605a).length;
        }
        return D0(i10);
    }

    public static int X0(int i10) {
        return Z0(WireFormat.c(i10, 0));
    }

    public static int Y0(int i10, int i11) {
        return X0(i10) + Z0(i11);
    }

    public static int Z0(int i10) {
        if ((i10 & -128) == 0) {
            return 1;
        }
        if ((i10 & -16384) == 0) {
            return 2;
        }
        if ((-2097152 & i10) == 0) {
            return 3;
        }
        return (i10 & -268435456) == 0 ? 4 : 5;
    }

    public static int a0(int i10, boolean z10) {
        return X0(i10) + b0(z10);
    }

    public static int a1(int i10, long j10) {
        return X0(i10) + b1(j10);
    }

    public static int b0(boolean z10) {
        return 1;
    }

    public static int b1(long j10) {
        int i10;
        if ((-128 & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if ((-34359738368L & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if ((-2097152 & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        return (j10 & -16384) != 0 ? i10 + 1 : i10;
    }

    public static int c0(int i10, byte[] bArr) {
        return X0(i10) + d0(bArr);
    }

    public static int c1(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    public static int d0(byte[] bArr) {
        return D0(bArr.length);
    }

    public static long d1(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    public static int e0(int i10, ByteBuffer byteBuffer) {
        return X0(i10) + f0(byteBuffer);
    }

    public static int f0(ByteBuffer byteBuffer) {
        return D0(byteBuffer.capacity());
    }

    public static int g0(int i10, ByteString byteString) {
        return X0(i10) + h0(byteString);
    }

    public static int h0(ByteString byteString) {
        return D0(byteString.size());
    }

    public static int i0(int i10, double d10) {
        return X0(i10) + j0(d10);
    }

    static CodedOutputStream i1(t tVar, int i10) {
        if (i10 >= 0) {
            return new d(tVar, i10);
        }
        throw new IllegalArgumentException("bufferSize must be positive");
    }

    public static int j0(double d10) {
        return 8;
    }

    public static CodedOutputStream j1(OutputStream outputStream) {
        return k1(outputStream, 4096);
    }

    public static int k0(int i10, int i11) {
        return X0(i10) + l0(i11);
    }

    public static CodedOutputStream k1(OutputStream outputStream, int i10) {
        return new f(outputStream, i10);
    }

    public static int l0(int i10) {
        return x0(i10);
    }

    public static CodedOutputStream l1(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new e(byteBuffer);
        }
        if (byteBuffer.isDirect() && !byteBuffer.isReadOnly()) {
            return h.k2() ? q1(byteBuffer) : p1(byteBuffer);
        }
        throw new IllegalArgumentException("ByteBuffer is read-only");
    }

    public static int m0(int i10, int i11) {
        return X0(i10) + n0(i11);
    }

    @Deprecated
    public static CodedOutputStream m1(ByteBuffer byteBuffer, int i10) {
        return l1(byteBuffer);
    }

    public static int n0(int i10) {
        return 4;
    }

    public static CodedOutputStream n1(byte[] bArr) {
        return o1(bArr, 0, bArr.length);
    }

    public static int o0(int i10, long j10) {
        return X0(i10) + p0(j10);
    }

    public static CodedOutputStream o1(byte[] bArr, int i10, int i11) {
        return new c(bArr, i10, i11);
    }

    public static int p0(long j10) {
        return 8;
    }

    static CodedOutputStream p1(ByteBuffer byteBuffer) {
        return new g(byteBuffer);
    }

    public static int q0(int i10, float f10) {
        return X0(i10) + r0(f10);
    }

    static CodedOutputStream q1(ByteBuffer byteBuffer) {
        return new h(byteBuffer);
    }

    public static int r0(float f10) {
        return 4;
    }

    @Deprecated
    public static int s0(int i10, y1 y1Var) {
        return (X0(i10) * 2) + u0(y1Var);
    }

    @Deprecated
    static int t0(int i10, y1 y1Var, w2 w2Var) {
        return (X0(i10) * 2) + v0(y1Var, w2Var);
    }

    @Deprecated
    public static int u0(y1 y1Var) {
        return y1Var.o0();
    }

    @Deprecated
    static int v0(y1 y1Var, w2 w2Var) {
        return ((a) y1Var).A0(w2Var);
    }

    public static int w0(int i10, int i11) {
        return X0(i10) + x0(i11);
    }

    public static int x0(int i10) {
        if (i10 >= 0) {
            return Z0(i10);
        }
        return 10;
    }

    public static int y0(int i10, long j10) {
        return X0(i10) + z0(j10);
    }

    public static int z0(long j10) {
        return b1(j10);
    }

    public final void A1(double d10) throws IOException {
        D1(Double.doubleToRawLongBits(d10));
    }

    public final void B1(int i10) throws IOException {
        J1(i10);
    }

    public abstract void C1(int i10) throws IOException;

    public abstract void D1(long j10) throws IOException;

    public final void E1(float f10) throws IOException {
        C1(Float.floatToRawIntBits(f10));
    }

    public final void F(int i10, float f10) throws IOException {
        c(i10, Float.floatToRawIntBits(f10));
    }

    @Deprecated
    public final void F1(int i10, y1 y1Var) throws IOException {
        g2(i10, 3);
        H1(y1Var);
        g2(i10, 4);
    }

    /* access modifiers changed from: package-private */
    @Deprecated
    public final void G1(int i10, y1 y1Var, w2 w2Var) throws IOException {
        g2(i10, 3);
        I1(y1Var, w2Var);
        g2(i10, 4);
    }

    @Deprecated
    public final void H1(y1 y1Var) throws IOException {
        y1Var.R1(this);
    }

    public final void I(int i10, int i11) throws IOException {
        i(i10, i11);
    }

    /* access modifiers changed from: package-private */
    @Deprecated
    public final void I1(y1 y1Var, w2 w2Var) throws IOException {
        w2Var.g(y1Var, this.f10449a);
    }

    public abstract void J1(int i10) throws IOException;

    public final void K1(long j10) throws IOException {
        i2(j10);
    }

    public final void L(int i10, int i11) throws IOException {
        p(i10, c1(i11));
    }

    public abstract void L1(int i10, y1 y1Var) throws IOException;

    /* access modifiers changed from: package-private */
    public abstract void M1(int i10, y1 y1Var, w2 w2Var) throws IOException;

    public abstract void N1(y1 y1Var) throws IOException;

    public abstract void O(int i10, ByteString byteString) throws IOException;

    /* access modifiers changed from: package-private */
    public abstract void O1(y1 y1Var, w2 w2Var) throws IOException;

    public abstract void P1(int i10, y1 y1Var) throws IOException;

    public final void Q1(byte b10) throws IOException {
        T(b10);
    }

    public final void R1(int i10) throws IOException {
        T((byte) i10);
    }

    public final void S1(ByteString byteString) throws IOException {
        byteString.writeTo((t) this);
    }

    public abstract void T(byte b10) throws IOException;

    public abstract void T1(ByteBuffer byteBuffer) throws IOException;

    public abstract void U(ByteBuffer byteBuffer) throws IOException;

    public final void U1(byte[] bArr) throws IOException {
        V(bArr, 0, bArr.length);
    }

    public abstract void V(byte[] bArr, int i10, int i11) throws IOException;

    public final void V1(byte[] bArr, int i10, int i11) throws IOException {
        V(bArr, i10, i11);
    }

    public abstract void W(ByteBuffer byteBuffer) throws IOException;

    @Deprecated
    public final void W1(int i10) throws IOException {
        C1(i10);
    }

    public abstract void X(byte[] bArr, int i10, int i11) throws IOException;

    @Deprecated
    public final void X1(long j10) throws IOException {
        D1(j10);
    }

    public abstract void Y1(int i10, ByteString byteString) throws IOException;

    public final void Z() {
        if (r1() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    @Deprecated
    public final void Z1(int i10) throws IOException {
        h2(i10);
    }

    @Deprecated
    public final void a2(long j10) throws IOException {
        i2(j10);
    }

    public final void b2(int i10) throws IOException {
        C1(i10);
    }

    public abstract void c(int i10, int i11) throws IOException;

    public final void c2(long j10) throws IOException {
        D1(j10);
    }

    public final void d2(int i10) throws IOException {
        h2(c1(i10));
    }

    public abstract void e1() throws IOException;

    public final void e2(long j10) throws IOException {
        i2(d1(j10));
    }

    public abstract void f(int i10, String str) throws IOException;

    public abstract int f1();

    public abstract void f2(String str) throws IOException;

    public abstract void g(int i10, long j10) throws IOException;

    /* access modifiers changed from: package-private */
    public final void g1(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws IOException {
        f10445c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", unpairedSurrogateException);
        byte[] bytes = str.getBytes(h1.f10605a);
        try {
            h2(bytes.length);
            X(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new OutOfSpaceException((Throwable) e10);
        } catch (OutOfSpaceException e11) {
            throw e11;
        }
    }

    public abstract void g2(int i10, int i11) throws IOException;

    /* access modifiers changed from: package-private */
    public boolean h1() {
        return this.f10450b;
    }

    public abstract void h2(int i10) throws IOException;

    public abstract void i(int i10, int i11) throws IOException;

    public abstract void i2(long j10) throws IOException;

    public final void j(int i10, long j10) throws IOException {
        t(i10, j10);
    }

    public final void n(int i10, long j10) throws IOException {
        g(i10, d1(j10));
    }

    public abstract void p(int i10, int i11) throws IOException;

    public final void q(int i10, double d10) throws IOException {
        t(i10, Double.doubleToRawLongBits(d10));
    }

    public abstract int r1();

    public void s1() {
        this.f10450b = true;
    }

    public abstract void t(int i10, long j10) throws IOException;

    public final void t1(boolean z10) throws IOException {
        T(z10 ? (byte) 1 : 0);
    }

    public abstract void u1(int i10, byte[] bArr) throws IOException;

    public abstract void v1(int i10, byte[] bArr, int i11, int i12) throws IOException;

    public final void w1(byte[] bArr) throws IOException {
        x1(bArr, 0, bArr.length);
    }

    public final void x(int i10, long j10) throws IOException {
        g(i10, j10);
    }

    /* access modifiers changed from: package-private */
    public abstract void x1(byte[] bArr, int i10, int i11) throws IOException;

    public abstract void y(int i10, boolean z10) throws IOException;

    public abstract void y1(int i10, ByteBuffer byteBuffer) throws IOException;

    public final void z(int i10, int i11) throws IOException {
        c(i10, i11);
    }

    public abstract void z1(ByteString byteString) throws IOException;
}
