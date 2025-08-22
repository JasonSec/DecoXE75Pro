package okio;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.p;
import kotlin.text.y;
import org.bouncycastle.asn1.p1;
import org.xbill.DNS.TTL;

public final class c implements e, d, Cloneable, ByteChannel {

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f94274c = {48, 49, jcifs.internal.smb1.c.f91090i1, 51, jcifs.internal.smb1.c.f91091j1, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: d  reason: collision with root package name */
    static final int f94275d = 65533;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    v f94276a;

    /* renamed from: b  reason: collision with root package name */
    long f94277b;

    class a extends OutputStream {
        a() {
        }

        public void close() {
        }

        public void flush() {
        }

        public String toString() {
            return c.this + ".outputStream()";
        }

        public void write(int i10) {
            c.this.writeByte((byte) i10);
        }

        public void write(byte[] bArr, int i10, int i11) {
            c.this.write(bArr, i10, i11);
        }
    }

    class b extends InputStream {
        b() {
        }

        public int available() {
            return (int) Math.min(c.this.f94277b, TTL.MAX_VALUE);
        }

        public void close() {
        }

        public int read() {
            c cVar = c.this;
            if (cVar.f94277b > 0) {
                return cVar.readByte() & 255;
            }
            return -1;
        }

        public int read(byte[] bArr, int i10, int i11) {
            return c.this.read(bArr, i10, i11);
        }

        public String toString() {
            return c.this + ".inputStream()";
        }
    }

    /* renamed from: okio.c$c  reason: collision with other inner class name */
    public static final class C0602c implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        public c f94280a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f94281b;

        /* renamed from: c  reason: collision with root package name */
        private v f94282c;

        /* renamed from: d  reason: collision with root package name */
        public long f94283d = -1;

        /* renamed from: e  reason: collision with root package name */
        public byte[] f94284e;

        /* renamed from: f  reason: collision with root package name */
        public int f94285f = -1;

        /* renamed from: g  reason: collision with root package name */
        public int f94286g = -1;

        public final long a(int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException("minByteCount <= 0: " + i10);
            } else if (i10 <= 8192) {
                c cVar = this.f94280a;
                if (cVar == null) {
                    throw new IllegalStateException("not attached to a buffer");
                } else if (this.f94281b) {
                    long j10 = cVar.f94277b;
                    v o22 = cVar.o2(i10);
                    int i11 = 8192 - o22.f94360c;
                    o22.f94360c = 8192;
                    long j11 = (long) i11;
                    this.f94280a.f94277b = j10 + j11;
                    this.f94282c = o22;
                    this.f94283d = j10;
                    this.f94284e = o22.f94358a;
                    this.f94285f = 8192 - i11;
                    this.f94286g = 8192;
                    return j11;
                } else {
                    throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
                }
            } else {
                throw new IllegalArgumentException("minByteCount > Segment.SIZE: " + i10);
            }
        }

        public final int c() {
            long j10 = this.f94283d;
            if (j10 != this.f94280a.f94277b) {
                return g(j10 == -1 ? 0 : j10 + ((long) (this.f94286g - this.f94285f)));
            }
            throw new IllegalStateException();
        }

        public void close() {
            if (this.f94280a != null) {
                this.f94280a = null;
                this.f94282c = null;
                this.f94283d = -1;
                this.f94284e = null;
                this.f94285f = -1;
                this.f94286g = -1;
                return;
            }
            throw new IllegalStateException("not attached to a buffer");
        }

        public final long e(long j10) {
            c cVar = this.f94280a;
            if (cVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            } else if (this.f94281b) {
                long j11 = cVar.f94277b;
                int i10 = (j10 > j11 ? 1 : (j10 == j11 ? 0 : -1));
                if (i10 <= 0) {
                    if (j10 >= 0) {
                        long j12 = j11 - j10;
                        while (true) {
                            if (j12 <= 0) {
                                break;
                            }
                            c cVar2 = this.f94280a;
                            v vVar = cVar2.f94276a.f94364g;
                            int i11 = vVar.f94360c;
                            long j13 = (long) (i11 - vVar.f94359b);
                            if (j13 > j12) {
                                vVar.f94360c = (int) (((long) i11) - j12);
                                break;
                            }
                            cVar2.f94276a = vVar.b();
                            w.a(vVar);
                            j12 -= j13;
                        }
                        this.f94282c = null;
                        this.f94283d = j10;
                        this.f94284e = null;
                        this.f94285f = -1;
                        this.f94286g = -1;
                    } else {
                        throw new IllegalArgumentException("newSize < 0: " + j10);
                    }
                } else if (i10 > 0) {
                    long j14 = j10 - j11;
                    boolean z10 = true;
                    while (j14 > 0) {
                        v o22 = this.f94280a.o2(1);
                        int min = (int) Math.min(j14, (long) (8192 - o22.f94360c));
                        int i12 = o22.f94360c + min;
                        o22.f94360c = i12;
                        j14 -= (long) min;
                        if (z10) {
                            this.f94282c = o22;
                            this.f94283d = j11;
                            this.f94284e = o22.f94358a;
                            this.f94285f = i12 - min;
                            this.f94286g = i12;
                            z10 = false;
                        }
                    }
                }
                this.f94280a.f94277b = j10;
                return j11;
            } else {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
        }

        public final int g(long j10) {
            int i10 = (j10 > -1 ? 1 : (j10 == -1 ? 0 : -1));
            if (i10 >= 0) {
                c cVar = this.f94280a;
                long j11 = cVar.f94277b;
                if (j10 <= j11) {
                    if (i10 == 0 || j10 == j11) {
                        this.f94282c = null;
                        this.f94283d = j10;
                        this.f94284e = null;
                        this.f94285f = -1;
                        this.f94286g = -1;
                        return -1;
                    }
                    v vVar = cVar.f94276a;
                    v vVar2 = this.f94282c;
                    long j12 = 0;
                    if (vVar2 != null) {
                        long j13 = this.f94283d - ((long) (this.f94285f - vVar2.f94359b));
                        if (j13 > j10) {
                            j11 = j13;
                            v vVar3 = vVar2;
                            vVar2 = vVar;
                            vVar = vVar3;
                        } else {
                            j12 = j13;
                        }
                    } else {
                        vVar2 = vVar;
                    }
                    if (j11 - j10 > j10 - j12) {
                        while (true) {
                            int i11 = vVar2.f94360c;
                            int i12 = vVar2.f94359b;
                            if (j10 < ((long) (i11 - i12)) + j12) {
                                break;
                            }
                            j12 += (long) (i11 - i12);
                            vVar2 = vVar2.f94363f;
                        }
                    } else {
                        while (j11 > j10) {
                            vVar = vVar.f94364g;
                            j11 -= (long) (vVar.f94360c - vVar.f94359b);
                        }
                        vVar2 = vVar;
                        j12 = j11;
                    }
                    if (this.f94281b && vVar2.f94361d) {
                        v f10 = vVar2.f();
                        c cVar2 = this.f94280a;
                        if (cVar2.f94276a == vVar2) {
                            cVar2.f94276a = f10;
                        }
                        vVar2 = vVar2.c(f10);
                        vVar2.f94364g.b();
                    }
                    this.f94282c = vVar2;
                    this.f94283d = j10;
                    this.f94284e = vVar2.f94358a;
                    int i13 = vVar2.f94359b + ((int) (j10 - j12));
                    this.f94285f = i13;
                    int i14 = vVar2.f94360c;
                    this.f94286g = i14;
                    return i14 - i13;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", new Object[]{Long.valueOf(j10), Long.valueOf(this.f94280a.f94277b)}));
        }
    }

    private boolean D(v vVar, int i10, ByteString byteString, int i11, int i12) {
        int i13 = vVar.f94360c;
        byte[] bArr = vVar.f94358a;
        while (i11 < i12) {
            if (i10 == i13) {
                vVar = vVar.f94363f;
                byte[] bArr2 = vVar.f94358a;
                int i14 = vVar.f94359b;
                bArr = bArr2;
                i10 = i14;
                i13 = vVar.f94360c;
            }
            if (bArr[i10] != byteString.getByte(i11)) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    private void O(InputStream inputStream, long j10, boolean z10) throws IOException {
        if (inputStream != null) {
            while (true) {
                if (j10 > 0 || z10) {
                    v o22 = o2(1);
                    int read = inputStream.read(o22.f94358a, o22.f94360c, (int) Math.min(j10, (long) (8192 - o22.f94360c)));
                    if (read != -1) {
                        o22.f94360c += read;
                        long j11 = (long) read;
                        this.f94277b += j11;
                        j10 -= j11;
                    } else if (!z10) {
                        throw new EOFException();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("in == null");
        }
    }

    private ByteString q(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            v vVar = this.f94276a;
            if (vVar != null) {
                byte[] bArr = vVar.f94358a;
                int i10 = vVar.f94359b;
                instance.update(bArr, i10, vVar.f94360c - i10);
                v vVar2 = this.f94276a;
                while (true) {
                    vVar2 = vVar2.f94363f;
                    if (vVar2 == this.f94276a) {
                        break;
                    }
                    byte[] bArr2 = vVar2.f94358a;
                    int i11 = vVar2.f94359b;
                    instance.update(bArr2, i11, vVar2.f94360c - i11);
                }
            }
            return ByteString.of(instance.digest());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    private ByteString y(String str, ByteString byteString) {
        try {
            Mac instance = Mac.getInstance(str);
            instance.init(new SecretKeySpec(byteString.toByteArray(), str));
            v vVar = this.f94276a;
            if (vVar != null) {
                byte[] bArr = vVar.f94358a;
                int i10 = vVar.f94359b;
                instance.update(bArr, i10, vVar.f94360c - i10);
                v vVar2 = this.f94276a;
                while (true) {
                    vVar2 = vVar2.f94363f;
                    if (vVar2 == this.f94276a) {
                        break;
                    }
                    byte[] bArr2 = vVar2.f94358a;
                    int i11 = vVar2.f94359b;
                    instance.update(bArr2, i11, vVar2.f94360c - i11);
                }
            }
            return ByteString.of(instance.doFinal());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final ByteString A(ByteString byteString) {
        return y("HmacSHA256", byteString);
    }

    public final ByteString B(ByteString byteString) {
        return y("HmacSHA512", byteString);
    }

    public String B3(long j10, Charset charset) throws EOFException {
        b0.b(this.f94277b, 0, j10);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (j10 > TTL.MAX_VALUE) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j10);
        } else if (j10 == 0) {
            return "";
        } else {
            v vVar = this.f94276a;
            int i10 = vVar.f94359b;
            if (((long) i10) + j10 > ((long) vVar.f94360c)) {
                return new String(m1(j10), charset);
            }
            String str = new String(vVar.f94358a, i10, (int) j10, charset);
            int i11 = (int) (((long) vVar.f94359b) + j10);
            vVar.f94359b = i11;
            this.f94277b -= j10;
            if (i11 == vVar.f94360c) {
                this.f94276a = vVar.b();
                w.a(vVar);
            }
            return str;
        }
    }

    public final ByteString C() {
        return q("MD5");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0049, code lost:
        if (r1 != false) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004b, code lost:
        r0.readByte();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0068, code lost:
        throw new java.lang.NumberFormatException("Number too large: " + r0.x3());
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0098 A[EDGE_INSN: B:47:0x0098->B:29:0x0098 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:5:0x0019  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long C2() {
        /*
            r15 = this;
            long r0 = r15.f94277b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x00b7
            r0 = 0
            r4 = -7
            r1 = r0
            r5 = r4
            r3 = r2
            r2 = r1
        L_0x000f:
            okio.v r7 = r15.f94276a
            byte[] r8 = r7.f94358a
            int r9 = r7.f94359b
            int r10 = r7.f94360c
        L_0x0017:
            if (r9 >= r10) goto L_0x0098
            byte r11 = r8[r9]
            r12 = 48
            if (r11 < r12) goto L_0x0069
            r12 = 57
            if (r11 > r12) goto L_0x0069
            int r12 = 48 - r11
            r13 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r13 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r13 < 0) goto L_0x003c
            if (r13 != 0) goto L_0x0036
            long r13 = (long) r12
            int r13 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r13 >= 0) goto L_0x0036
            goto L_0x003c
        L_0x0036:
            r13 = 10
            long r3 = r3 * r13
            long r11 = (long) r12
            long r3 = r3 + r11
            goto L_0x0074
        L_0x003c:
            okio.c r0 = new okio.c
            r0.<init>()
            okio.c r0 = r0.K1(r3)
            okio.c r0 = r0.writeByte(r11)
            if (r1 != 0) goto L_0x004e
            r0.readByte()
        L_0x004e:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.x3()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0069:
            r12 = 45
            r13 = 1
            if (r11 != r12) goto L_0x0079
            if (r0 != 0) goto L_0x0079
            r11 = 1
            long r5 = r5 - r11
            r1 = r13
        L_0x0074:
            int r9 = r9 + 1
            int r0 = r0 + 1
            goto L_0x0017
        L_0x0079:
            if (r0 == 0) goto L_0x007d
            r2 = r13
            goto L_0x0098
        L_0x007d:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9] or '-' character but was 0x"
            r1.append(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r11)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0098:
            if (r9 != r10) goto L_0x00a4
            okio.v r8 = r7.b()
            r15.f94276a = r8
            okio.w.a(r7)
            goto L_0x00a6
        L_0x00a4:
            r7.f94359b = r9
        L_0x00a6:
            if (r2 != 0) goto L_0x00ac
            okio.v r7 = r15.f94276a
            if (r7 != 0) goto L_0x000f
        L_0x00ac:
            long r5 = r15.f94277b
            long r7 = (long) r0
            long r5 = r5 - r7
            r15.f94277b = r5
            if (r1 == 0) goto L_0x00b5
            goto L_0x00b6
        L_0x00b5:
            long r3 = -r3
        L_0x00b6:
            return r3
        L_0x00b7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.c.C2():long");
    }

    /* renamed from: C3 */
    public c writeShort(int i10) {
        v o22 = o2(2);
        byte[] bArr = o22.f94358a;
        int i11 = o22.f94360c;
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i12] = (byte) (i10 & 255);
        o22.f94360c = i12 + 1;
        this.f94277b += 2;
        return this;
    }

    /* access modifiers changed from: package-private */
    public int D0(p pVar, boolean z10) {
        int i10;
        int i11;
        int i12;
        v vVar;
        int i13;
        p pVar2 = pVar;
        v vVar2 = this.f94276a;
        int i14 = -2;
        if (vVar2 != null) {
            byte[] bArr = vVar2.f94358a;
            int i15 = vVar2.f94359b;
            int i16 = vVar2.f94360c;
            int[] iArr = pVar2.f94326b;
            v vVar3 = vVar2;
            int i17 = 0;
            int i18 = -1;
            loop0:
            while (true) {
                int i19 = i17 + 1;
                int i20 = iArr[i17];
                int i21 = i19 + 1;
                int i22 = iArr[i19];
                if (i22 != -1) {
                    i18 = i22;
                }
                if (vVar3 == null) {
                    break;
                }
                if (i20 < 0) {
                    int i23 = i21 + (i20 * -1);
                    while (true) {
                        int i24 = i15 + 1;
                        int i25 = i21 + 1;
                        if ((bArr[i15] & 255) != iArr[i21]) {
                            return i18;
                        }
                        boolean z11 = i25 == i23;
                        if (i24 == i16) {
                            v vVar4 = vVar3.f94363f;
                            i13 = vVar4.f94359b;
                            byte[] bArr2 = vVar4.f94358a;
                            i12 = vVar4.f94360c;
                            if (vVar4 != vVar2) {
                                byte[] bArr3 = bArr2;
                                vVar = vVar4;
                                bArr = bArr3;
                            } else if (!z11) {
                                break loop0;
                            } else {
                                bArr = bArr2;
                                vVar = null;
                            }
                        } else {
                            v vVar5 = vVar3;
                            i12 = i16;
                            i13 = i24;
                            vVar = vVar5;
                        }
                        if (z11) {
                            i10 = iArr[i25];
                            i11 = i13;
                            i16 = i12;
                            vVar3 = vVar;
                            break;
                        }
                        i15 = i13;
                        i16 = i12;
                        i21 = i25;
                        vVar3 = vVar;
                    }
                } else {
                    int i26 = i15 + 1;
                    byte b10 = bArr[i15] & 255;
                    int i27 = i21 + i20;
                    while (i21 != i27) {
                        if (b10 == iArr[i21]) {
                            i10 = iArr[i21 + i20];
                            if (i26 == i16) {
                                vVar3 = vVar3.f94363f;
                                i11 = vVar3.f94359b;
                                bArr = vVar3.f94358a;
                                i16 = vVar3.f94360c;
                                if (vVar3 == vVar2) {
                                    vVar3 = null;
                                }
                            } else {
                                i11 = i26;
                            }
                        } else {
                            i21++;
                        }
                    }
                    return i18;
                }
                if (i10 >= 0) {
                    return i10;
                }
                i17 = -i10;
                i15 = i11;
                i14 = -2;
            }
            return z10 ? i14 : i18;
        } else if (z10) {
            return -2;
        } else {
            return pVar2.indexOf(ByteString.EMPTY);
        }
    }

    public final ByteString E0() {
        return q("SHA-1");
    }

    public final C0602c F() {
        return I(new C0602c());
    }

    public String F0(long j10) throws EOFException {
        if (j10 >= 0) {
            long j11 = Long.MAX_VALUE;
            if (j10 != Long.MAX_VALUE) {
                j11 = j10 + 1;
            }
            long v02 = v0((byte) 10, 0, j11);
            if (v02 != -1) {
                return U(v02);
            }
            if (j11 < x1() && x(j11 - 1) == 13 && x(j11) == 10) {
                return U(j11);
            }
            c cVar = new c();
            l(cVar, 0, Math.min(32, x1()));
            throw new EOFException("\\n not found: limit=" + Math.min(x1(), j10) + " content=" + cVar.a3().hex() + y.F);
        }
        throw new IllegalArgumentException("limit < 0: " + j10);
    }

    /* renamed from: F2 */
    public c write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    /* renamed from: F3 */
    public c H2(int i10) {
        return writeShort(b0.e((short) i10));
    }

    /* renamed from: G3 */
    public c G1(String str, int i10, int i11, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i10 < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i10);
        } else if (i11 < i10) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i11 + " < " + i10);
        } else if (i11 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i11 + " > " + str.length());
        } else if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (charset.equals(b0.f94273a)) {
            return T0(str, i10, i11);
        } else {
            byte[] bytes = str.substring(i10, i11).getBytes(charset);
            return write(bytes, 0, bytes.length);
        }
    }

    public final ByteString H1() {
        long j10 = this.f94277b;
        if (j10 <= TTL.MAX_VALUE) {
            return W1((int) j10);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f94277b);
    }

    public final C0602c I(C0602c cVar) {
        if (cVar.f94280a == null) {
            cVar.f94280a = this;
            cVar.f94281b = true;
            return cVar;
        }
        throw new IllegalStateException("already attached to a buffer");
    }

    public long I1(ByteString byteString, long j10) {
        int i10;
        long j11 = 0;
        if (j10 >= 0) {
            v vVar = this.f94276a;
            if (vVar == null) {
                return -1;
            }
            long j12 = this.f94277b;
            if (j12 - j10 < j10) {
                while (j12 > j10) {
                    vVar = vVar.f94364g;
                    j12 -= (long) (vVar.f94360c - vVar.f94359b);
                }
            } else {
                while (true) {
                    long j13 = ((long) (vVar.f94360c - vVar.f94359b)) + j11;
                    if (j13 >= j10) {
                        break;
                    }
                    vVar = vVar.f94363f;
                    j11 = j13;
                }
                j12 = j11;
            }
            if (byteString.size() == 2) {
                byte b10 = byteString.getByte(0);
                byte b11 = byteString.getByte(1);
                while (j12 < this.f94277b) {
                    byte[] bArr = vVar.f94358a;
                    i10 = (int) ((((long) vVar.f94359b) + j10) - j12);
                    int i11 = vVar.f94360c;
                    while (i10 < i11) {
                        byte b12 = bArr[i10];
                        if (!(b12 == b10 || b12 == b11)) {
                            i10++;
                        }
                    }
                    j12 += (long) (vVar.f94360c - vVar.f94359b);
                    vVar = vVar.f94363f;
                    j10 = j12;
                }
                return -1;
            }
            byte[] internalArray = byteString.internalArray();
            while (j12 < this.f94277b) {
                byte[] bArr2 = vVar.f94358a;
                int i12 = (int) ((((long) vVar.f94359b) + j10) - j12);
                int i13 = vVar.f94360c;
                while (i10 < i13) {
                    byte b13 = bArr2[i10];
                    int length = internalArray.length;
                    int i14 = 0;
                    while (i14 < length) {
                        if (b13 != internalArray[i14]) {
                            i14++;
                        }
                    }
                    i12 = i10 + 1;
                }
                j12 += (long) (vVar.f94360c - vVar.f94359b);
                vVar = vVar.f94363f;
                j10 = j12;
            }
            return -1;
            return ((long) (i10 - vVar.f94359b)) + j12;
        }
        throw new IllegalArgumentException("fromIndex < 0");
    }

    public void J1(long j10) throws EOFException {
        if (this.f94277b < j10) {
            throw new EOFException();
        }
    }

    /* renamed from: J2 */
    public c write(byte[] bArr, int i10, int i11) {
        if (bArr != null) {
            long j10 = (long) i11;
            b0.b((long) bArr.length, (long) i10, j10);
            int i12 = i11 + i10;
            while (i10 < i12) {
                v o22 = o2(1);
                int min = Math.min(i12 - i10, 8192 - o22.f94360c);
                System.arraycopy(bArr, i10, o22.f94358a, o22.f94360c, min);
                i10 += min;
                o22.f94360c += min;
            }
            this.f94277b += j10;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public long J3(c cVar, long j10) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j10 >= 0) {
            long j11 = this.f94277b;
            if (j11 == 0) {
                return -1;
            }
            if (j10 > j11) {
                j10 = j11;
            }
            cVar.R0(this, j10);
            return j10;
        } else {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        }
    }

    /* renamed from: K2 */
    public c writeByte(int i10) {
        v o22 = o2(1);
        byte[] bArr = o22.f94358a;
        int i11 = o22.f94360c;
        o22.f94360c = i11 + 1;
        bArr[i11] = (byte) i10;
        this.f94277b++;
        return this;
    }

    public long K3(x xVar) throws IOException {
        long j10 = this.f94277b;
        if (j10 > 0) {
            xVar.R0(this, j10);
        }
        return j10;
    }

    public final ByteString L0() {
        return q("SHA-256");
    }

    public final c M(InputStream inputStream) throws IOException {
        O(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    public final c N(InputStream inputStream, long j10) throws IOException {
        if (j10 >= 0) {
            O(inputStream, j10, false);
            return this;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j10);
    }

    /* renamed from: N2 */
    public c K1(long j10) {
        boolean z10;
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 == 0) {
            return writeByte(48);
        }
        int i11 = 1;
        if (i10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                return M0("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (j10 >= 100000000) {
            i11 = j10 < 1000000000000L ? j10 < 10000000000L ? j10 < 1000000000 ? 9 : 10 : j10 < 100000000000L ? 11 : 12 : j10 < 1000000000000000L ? j10 < 10000000000000L ? 13 : j10 < 100000000000000L ? 14 : 15 : j10 < 100000000000000000L ? j10 < 10000000000000000L ? 16 : 17 : j10 < 1000000000000000000L ? 18 : 19;
        } else if (j10 >= 10000) {
            i11 = j10 < 1000000 ? j10 < 100000 ? 5 : 6 : j10 < 10000000 ? 7 : 8;
        } else if (j10 >= 100) {
            i11 = j10 < 1000 ? 3 : 4;
        } else if (j10 >= 10) {
            i11 = 2;
        }
        if (z10) {
            i11++;
        }
        v o22 = o2(i11);
        byte[] bArr = o22.f94358a;
        int i12 = o22.f94360c + i11;
        while (j10 != 0) {
            i12--;
            bArr[i12] = f94274c[(int) (j10 % 10)];
            j10 /= 10;
        }
        if (z10) {
            bArr[i12 - 1] = jcifs.internal.smb1.c.f91087f1;
        }
        o22.f94360c += i11;
        this.f94277b += (long) i11;
        return this;
    }

    /* renamed from: N3 */
    public c b3(String str, Charset charset) {
        return G1(str, 0, str.length(), charset);
    }

    public final C0602c P() {
        return R(new C0602c());
    }

    public boolean P0(long j10, ByteString byteString) {
        return i1(j10, byteString, 0, byteString.size());
    }

    public long P1(byte b10) {
        return v0(b10, 0, Long.MAX_VALUE);
    }

    public final C0602c R(C0602c cVar) {
        if (cVar.f94280a == null) {
            cVar.f94280a = this;
            cVar.f94281b = false;
            return cVar;
        }
        throw new IllegalStateException("already attached to a buffer");
    }

    public void R0(c cVar, long j10) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (cVar != this) {
            b0.b(cVar.f94277b, 0, j10);
            while (j10 > 0) {
                v vVar = cVar.f94276a;
                if (j10 < ((long) (vVar.f94360c - vVar.f94359b))) {
                    v vVar2 = this.f94276a;
                    v vVar3 = vVar2 != null ? vVar2.f94364g : null;
                    if (vVar3 != null && vVar3.f94362e) {
                        if ((((long) vVar3.f94360c) + j10) - ((long) (vVar3.f94361d ? 0 : vVar3.f94359b)) <= 8192) {
                            vVar.g(vVar3, (int) j10);
                            cVar.f94277b -= j10;
                            this.f94277b += j10;
                            return;
                        }
                    }
                    cVar.f94276a = vVar.e((int) j10);
                }
                v vVar4 = cVar.f94276a;
                long j11 = (long) (vVar4.f94360c - vVar4.f94359b);
                cVar.f94276a = vVar4.b();
                v vVar5 = this.f94276a;
                if (vVar5 == null) {
                    this.f94276a = vVar4;
                    vVar4.f94364g = vVar4;
                    vVar4.f94363f = vVar4;
                } else {
                    vVar5.f94364g.c(vVar4).a();
                }
                cVar.f94277b -= j11;
                this.f94277b += j11;
                j10 -= j11;
            }
        } else {
            throw new IllegalArgumentException("source == this");
        }
    }

    public String R2(Charset charset) {
        try {
            return B3(this.f94277b, charset);
        } catch (EOFException e10) {
            throw new AssertionError(e10);
        }
    }

    public final c R3(OutputStream outputStream) throws IOException {
        return T3(outputStream, this.f94277b);
    }

    public String T1(long j10) throws EOFException {
        return B3(j10, b0.f94273a);
    }

    public final c T3(OutputStream outputStream, long j10) throws IOException {
        if (outputStream != null) {
            b0.b(this.f94277b, 0, j10);
            v vVar = this.f94276a;
            while (j10 > 0) {
                int min = (int) Math.min(j10, (long) (vVar.f94360c - vVar.f94359b));
                outputStream.write(vVar.f94358a, vVar.f94359b, min);
                int i10 = vVar.f94359b + min;
                vVar.f94359b = i10;
                long j11 = (long) min;
                this.f94277b -= j11;
                j10 -= j11;
                if (i10 == vVar.f94360c) {
                    v b10 = vVar.b();
                    this.f94276a = b10;
                    w.a(vVar);
                    vVar = b10;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* access modifiers changed from: package-private */
    public String U(long j10) throws EOFException {
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (x(j11) == 13) {
                String T1 = T1(j11);
                skip(2);
                return T1;
            }
        }
        String T12 = T1(j10);
        skip(1);
        return T12;
    }

    public long U0(y yVar) throws IOException {
        if (yVar != null) {
            long j10 = 0;
            while (true) {
                long J3 = yVar.J3(this, 8192);
                if (J3 == -1) {
                    return j10;
                }
                j10 += J3;
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0091, code lost:
        if (r8 != r9) goto L_0x009d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0093, code lost:
        r14.f94276a = r6.b();
        okio.w.a(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009d, code lost:
        r6.f94359b = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x009f, code lost:
        if (r1 != false) goto L_0x00a5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0076 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long U3() {
        /*
            r14 = this;
            long r0 = r14.f94277b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x00ac
            r0 = 0
            r1 = r0
            r4 = r2
        L_0x000b:
            okio.v r6 = r14.f94276a
            byte[] r7 = r6.f94358a
            int r8 = r6.f94359b
            int r9 = r6.f94360c
        L_0x0013:
            if (r8 >= r9) goto L_0x0091
            byte r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L_0x0022
            r11 = 57
            if (r10 > r11) goto L_0x0022
            int r11 = r10 + -48
            goto L_0x003a
        L_0x0022:
            r11 = 97
            if (r10 < r11) goto L_0x002f
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L_0x002f
            int r11 = r10 + -97
        L_0x002c:
            int r11 = r11 + 10
            goto L_0x003a
        L_0x002f:
            r11 = 65
            if (r10 < r11) goto L_0x0072
            r11 = 70
            if (r10 > r11) goto L_0x0072
            int r11 = r10 + -65
            goto L_0x002c
        L_0x003a:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L_0x004a
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L_0x0013
        L_0x004a:
            okio.c r0 = new okio.c
            r0.<init>()
            okio.c r0 = r0.X2(r4)
            okio.c r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.x3()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0072:
            if (r0 == 0) goto L_0x0076
            r1 = 1
            goto L_0x0091
        L_0x0076:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0091:
            if (r8 != r9) goto L_0x009d
            okio.v r7 = r6.b()
            r14.f94276a = r7
            okio.w.a(r6)
            goto L_0x009f
        L_0x009d:
            r6.f94359b = r8
        L_0x009f:
            if (r1 != 0) goto L_0x00a5
            okio.v r6 = r14.f94276a
            if (r6 != 0) goto L_0x000b
        L_0x00a5:
            long r1 = r14.f94277b
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.f94277b = r1
            return r4
        L_0x00ac:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.c.U3():long");
    }

    public InputStream V() {
        return new b();
    }

    public int V3(p pVar) {
        int D0 = D0(pVar, false);
        if (D0 == -1) {
            return -1;
        }
        try {
            skip((long) pVar.f94325a[D0].size());
            return D0;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public final ByteString W1(int i10) {
        return i10 == 0 ? ByteString.EMPTY : new SegmentedByteString(this, i10);
    }

    public int W2() throws EOFException {
        byte b10;
        int i10;
        byte b11;
        if (this.f94277b != 0) {
            byte x10 = x(0);
            int i11 = 1;
            if ((x10 & 128) == 0) {
                b11 = x10 & n.f92537c;
                b10 = 0;
                i10 = 1;
            } else if ((x10 & 224) == 192) {
                b11 = x10 & 31;
                i10 = 2;
                b10 = 128;
            } else if ((x10 & 240) == 224) {
                b11 = x10 & BinaryMemcacheOpcodes.PREPEND;
                i10 = 3;
                b10 = 2048;
            } else if ((x10 & 248) == 240) {
                b11 = x10 & 7;
                i10 = 4;
                b10 = 65536;
            } else {
                skip(1);
                return f94275d;
            }
            long j10 = (long) i10;
            if (this.f94277b >= j10) {
                while (i11 < i10) {
                    long j11 = (long) i11;
                    byte x11 = x(j11);
                    if ((x11 & 192) == 128) {
                        b11 = (b11 << 6) | (x11 & 63);
                        i11++;
                    } else {
                        skip(j11);
                        return f94275d;
                    }
                }
                skip(j10);
                return b11 > 1114111 ? f94275d : ((b11 < 55296 || b11 > 57343) && b11 >= b10) ? b11 : f94275d;
            }
            throw new EOFException("size < " + i10 + kl.a.f87086c + this.f94277b + " (to read code point prefixed 0x" + Integer.toHexString(x10) + ")");
        }
        throw new EOFException();
    }

    /* renamed from: W3 */
    public c M0(String str) {
        return T0(str, 0, str.length());
    }

    /* renamed from: X3 */
    public c T0(String str, int i10, int i11) {
        int i12;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i10 < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i10);
        } else if (i11 < i10) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i11 + " < " + i10);
        } else if (i11 <= str.length()) {
            while (i10 < i11) {
                char charAt = str.charAt(i10);
                if (charAt < 128) {
                    v o22 = o2(1);
                    byte[] bArr = o22.f94358a;
                    int i13 = o22.f94360c - i10;
                    int min = Math.min(i11, 8192 - i13);
                    int i14 = i10 + 1;
                    bArr[i10 + i13] = (byte) charAt;
                    while (i14 < min) {
                        char charAt2 = str.charAt(i14);
                        if (charAt2 >= 128) {
                            break;
                        }
                        bArr[i14 + i13] = (byte) charAt2;
                        i14++;
                    }
                    int i15 = o22.f94360c;
                    int i16 = (i13 + i14) - i15;
                    o22.f94360c = i15 + i16;
                    this.f94277b += (long) i16;
                    i10 = i14;
                } else {
                    if (charAt < 2048) {
                        i12 = (charAt >> 6) | 192;
                    } else if (charAt < 55296 || charAt > 57343) {
                        writeByte((charAt >> 12) | p1.f96724s4);
                        i12 = ((charAt >> 6) & 63) | 128;
                    } else {
                        int i17 = i10 + 1;
                        char charAt3 = i17 < i11 ? str.charAt(i17) : 0;
                        if (charAt > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                            writeByte(63);
                            i10 = i17;
                        } else {
                            int i18 = (((charAt & 10239) << 10) | (9215 & charAt3)) + p.f92546b;
                            writeByte((i18 >> 18) | 240);
                            writeByte(((i18 >> 12) & 63) | 128);
                            writeByte(((i18 >> 6) & 63) | 128);
                            writeByte((i18 & 63) | 128);
                            i10 += 2;
                        }
                    }
                    writeByte(i12);
                    writeByte((charAt & '?') | 128);
                    i10++;
                }
            }
            return this;
        } else {
            throw new IllegalArgumentException("endIndex > string.length: " + i11 + " > " + str.length());
        }
    }

    /* renamed from: Y3 */
    public c f0(int i10) {
        int i11;
        int i12;
        if (i10 >= 128) {
            if (i10 < 2048) {
                i12 = (i10 >> 6) | 192;
            } else {
                if (i10 < 65536) {
                    if (i10 < 55296 || i10 > 57343) {
                        i11 = (i10 >> 12) | p1.f96724s4;
                    } else {
                        writeByte(63);
                        return this;
                    }
                } else if (i10 <= 1114111) {
                    writeByte((i10 >> 18) | 240);
                    i11 = ((i10 >> 12) & 63) | 128;
                } else {
                    throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i10));
                }
                writeByte(i11);
                i12 = ((i10 >> 6) & 63) | 128;
            }
            writeByte(i12);
            i10 = (i10 & 63) | 128;
        }
        writeByte(i10);
        return this;
    }

    public long Z(ByteString byteString, long j10) throws IOException {
        byte[] bArr;
        if (byteString.size() != 0) {
            long j11 = 0;
            if (j10 >= 0) {
                v vVar = this.f94276a;
                long j12 = -1;
                if (vVar == null) {
                    return -1;
                }
                long j13 = this.f94277b;
                if (j13 - j10 < j10) {
                    while (j13 > j10) {
                        vVar = vVar.f94364g;
                        j13 -= (long) (vVar.f94360c - vVar.f94359b);
                    }
                } else {
                    while (true) {
                        long j14 = ((long) (vVar.f94360c - vVar.f94359b)) + j11;
                        if (j14 >= j10) {
                            break;
                        }
                        vVar = vVar.f94363f;
                        j11 = j14;
                    }
                    j13 = j11;
                }
                byte b10 = byteString.getByte(0);
                int size = byteString.size();
                long j15 = 1 + (this.f94277b - ((long) size));
                long j16 = j10;
                v vVar2 = vVar;
                long j17 = j13;
                while (j17 < j15) {
                    byte[] bArr2 = vVar2.f94358a;
                    int min = (int) Math.min((long) vVar2.f94360c, (((long) vVar2.f94359b) + j15) - j17);
                    int i10 = (int) ((((long) vVar2.f94359b) + j16) - j17);
                    while (i10 < min) {
                        if (bArr2[i10] == b10) {
                            bArr = bArr2;
                            if (D(vVar2, i10 + 1, byteString, 1, size)) {
                                return ((long) (i10 - vVar2.f94359b)) + j17;
                            }
                        } else {
                            bArr = bArr2;
                        }
                        i10++;
                        bArr2 = bArr;
                    }
                    j17 += (long) (vVar2.f94360c - vVar2.f94359b);
                    vVar2 = vVar2.f94363f;
                    j16 = j17;
                    j12 = -1;
                }
                return j12;
            }
            throw new IllegalArgumentException("fromIndex < 0");
        }
        throw new IllegalArgumentException("bytes is empty");
    }

    public final void a() {
        try {
            skip(this.f94277b);
        } catch (EOFException e10) {
            throw new AssertionError(e10);
        }
    }

    public final ByteString a1() {
        return q("SHA-512");
    }

    public ByteString a2(long j10) throws EOFException {
        return new ByteString(m1(j10));
    }

    public ByteString a3() {
        return new ByteString(p2());
    }

    public c buffer() {
        return this;
    }

    public d c0() {
        return this;
    }

    public void close() {
    }

    /* renamed from: d3 */
    public c X2(long j10) {
        if (j10 == 0) {
            return writeByte(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j10)) / 4) + 1;
        v o22 = o2(numberOfTrailingZeros);
        byte[] bArr = o22.f94358a;
        int i10 = o22.f94360c;
        for (int i11 = (i10 + numberOfTrailingZeros) - 1; i11 >= i10; i11--) {
            bArr[i11] = f94274c[(int) (15 & j10)];
            j10 >>>= 4;
        }
        o22.f94360c += numberOfTrailingZeros;
        this.f94277b += (long) numberOfTrailingZeros;
        return this;
    }

    /* renamed from: e */
    public c clone() {
        c cVar = new c();
        if (this.f94277b == 0) {
            return cVar;
        }
        v d10 = this.f94276a.d();
        cVar.f94276a = d10;
        d10.f94364g = d10;
        d10.f94363f = d10;
        v vVar = this.f94276a;
        while (true) {
            vVar = vVar.f94363f;
            if (vVar != this.f94276a) {
                cVar.f94276a.f94364g.c(vVar.d());
            } else {
                cVar.f94277b = this.f94277b;
                return cVar;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j10 = this.f94277b;
        if (j10 != cVar.f94277b) {
            return false;
        }
        long j11 = 0;
        if (j10 == 0) {
            return true;
        }
        v vVar = this.f94276a;
        v vVar2 = cVar.f94276a;
        int i10 = vVar.f94359b;
        int i11 = vVar2.f94359b;
        while (j11 < this.f94277b) {
            long min = (long) Math.min(vVar.f94360c - i10, vVar2.f94360c - i11);
            int i12 = 0;
            while (((long) i12) < min) {
                int i13 = i10 + 1;
                int i14 = i11 + 1;
                if (vVar.f94358a[i10] != vVar2.f94358a[i11]) {
                    return false;
                }
                i12++;
                i10 = i13;
                i11 = i14;
            }
            if (i10 == vVar.f94360c) {
                vVar = vVar.f94363f;
                i10 = vVar.f94359b;
            }
            if (i11 == vVar2.f94360c) {
                vVar2 = vVar2.f94363f;
                i11 = vVar2.f94359b;
            }
            j11 += min;
        }
        return true;
    }

    public c f() {
        return this;
    }

    public String f1() throws EOFException {
        return F0(Long.MAX_VALUE);
    }

    /* renamed from: f3 */
    public c writeInt(int i10) {
        v o22 = o2(4);
        byte[] bArr = o22.f94358a;
        int i11 = o22.f94360c;
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((i10 >>> 16) & 255);
        int i14 = i13 + 1;
        bArr[i13] = (byte) ((i10 >>> 8) & 255);
        bArr[i14] = (byte) (i10 & 255);
        o22.f94360c = i14 + 1;
        this.f94277b += 4;
        return this;
    }

    public void flush() {
    }

    public final long g() {
        long j10 = this.f94277b;
        if (j10 == 0) {
            return 0;
        }
        v vVar = this.f94276a.f94364g;
        int i10 = vVar.f94360c;
        return (i10 >= 8192 || !vVar.f94362e) ? j10 : j10 - ((long) (i10 - vVar.f94359b));
    }

    public final c h(OutputStream outputStream) throws IOException {
        return j(outputStream, 0, this.f94277b);
    }

    public d h3(y yVar, long j10) throws IOException {
        while (j10 > 0) {
            long J3 = yVar.J3(this, j10);
            if (J3 != -1) {
                j10 -= J3;
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    public int hashCode() {
        v vVar = this.f94276a;
        if (vVar == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = vVar.f94360c;
            for (int i12 = vVar.f94359b; i12 < i11; i12++) {
                i10 = (i10 * 31) + vVar.f94358a[i12];
            }
            vVar = vVar.f94363f;
        } while (vVar != this.f94276a);
        return i10;
    }

    public boolean i1(long j10, ByteString byteString, int i10, int i11) {
        if (j10 < 0 || i10 < 0 || i11 < 0 || this.f94277b - j10 < ((long) i11) || byteString.size() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (x(((long) i12) + j10) != byteString.getByte(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    public boolean isOpen() {
        return true;
    }

    public final c j(OutputStream outputStream, long j10, long j11) throws IOException {
        if (outputStream != null) {
            b0.b(this.f94277b, j10, j11);
            if (j11 == 0) {
                return this;
            }
            v vVar = this.f94276a;
            while (true) {
                int i10 = vVar.f94360c;
                int i11 = vVar.f94359b;
                if (j10 < ((long) (i10 - i11))) {
                    break;
                }
                j10 -= (long) (i10 - i11);
                vVar = vVar.f94363f;
            }
            while (j11 > 0) {
                int i12 = (int) (((long) vVar.f94359b) + j10);
                int min = (int) Math.min((long) (vVar.f94360c - i12), j11);
                outputStream.write(vVar.f94358a, i12, min);
                j11 -= (long) min;
                vVar = vVar.f94363f;
                j10 = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    public final c l(c cVar, long j10, long j11) {
        if (cVar != null) {
            b0.b(this.f94277b, j10, j11);
            if (j11 == 0) {
                return this;
            }
            cVar.f94277b += j11;
            v vVar = this.f94276a;
            while (true) {
                int i10 = vVar.f94360c;
                int i11 = vVar.f94359b;
                if (j10 < ((long) (i10 - i11))) {
                    break;
                }
                j10 -= (long) (i10 - i11);
                vVar = vVar.f94363f;
            }
            while (j11 > 0) {
                v d10 = vVar.d();
                int i12 = (int) (((long) d10.f94359b) + j10);
                d10.f94359b = i12;
                d10.f94360c = Math.min(i12 + ((int) j11), d10.f94360c);
                v vVar2 = cVar.f94276a;
                if (vVar2 == null) {
                    d10.f94364g = d10;
                    d10.f94363f = d10;
                    cVar.f94276a = d10;
                } else {
                    vVar2.f94364g.c(d10);
                }
                j11 -= (long) (d10.f94360c - d10.f94359b);
                vVar = vVar.f94363f;
                j10 = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* access modifiers changed from: package-private */
    public List<Integer> l0() {
        if (this.f94276a == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        v vVar = this.f94276a;
        arrayList.add(Integer.valueOf(vVar.f94360c - vVar.f94359b));
        v vVar2 = this.f94276a;
        while (true) {
            vVar2 = vVar2.f94363f;
            if (vVar2 == this.f94276a) {
                return arrayList;
            }
            arrayList.add(Integer.valueOf(vVar2.f94360c - vVar2.f94359b));
        }
    }

    public byte[] m1(long j10) throws EOFException {
        b0.b(this.f94277b, 0, j10);
        if (j10 <= TTL.MAX_VALUE) {
            byte[] bArr = new byte[((int) j10)];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j10);
    }

    /* renamed from: m3 */
    public c r2(int i10) {
        return writeInt(b0.c(i10));
    }

    public long o0(ByteString byteString) throws IOException {
        return Z(byteString, 0);
    }

    public short o1() {
        return b0.e(readShort());
    }

    /* access modifiers changed from: package-private */
    public v o2(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException();
        }
        v vVar = this.f94276a;
        if (vVar == null) {
            v b10 = w.b();
            this.f94276a = b10;
            b10.f94364g = b10;
            b10.f94363f = b10;
            return b10;
        }
        v vVar2 = vVar.f94364g;
        return (vVar2.f94360c + i10 > 8192 || !vVar2.f94362e) ? vVar2.c(w.b()) : vVar2;
    }

    public OutputStream outputStream() {
        return new a();
    }

    public byte[] p2() {
        try {
            return m1(this.f94277b);
        } catch (EOFException e10) {
            throw new AssertionError(e10);
        }
    }

    public e peek() {
        return o.d(new q(this));
    }

    /* renamed from: r */
    public c z0() {
        return this;
    }

    /* renamed from: r3 */
    public c writeLong(long j10) {
        v o22 = o2(8);
        byte[] bArr = o22.f94358a;
        int i10 = o22.f94360c;
        int i11 = i10 + 1;
        bArr[i10] = (byte) ((int) ((j10 >>> 56) & 255));
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((int) ((j10 >>> 48) & 255));
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((int) ((j10 >>> 40) & 255));
        int i14 = i13 + 1;
        bArr[i13] = (byte) ((int) ((j10 >>> 32) & 255));
        int i15 = i14 + 1;
        bArr[i14] = (byte) ((int) ((j10 >>> 24) & 255));
        int i16 = i15 + 1;
        bArr[i15] = (byte) ((int) ((j10 >>> 16) & 255));
        int i17 = i16 + 1;
        bArr[i16] = (byte) ((int) ((j10 >>> 8) & 255));
        bArr[i17] = (byte) ((int) (j10 & 255));
        o22.f94360c = i17 + 1;
        this.f94277b += 8;
        return this;
    }

    public int read(ByteBuffer byteBuffer) throws IOException {
        v vVar = this.f94276a;
        if (vVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), vVar.f94360c - vVar.f94359b);
        byteBuffer.put(vVar.f94358a, vVar.f94359b, min);
        int i10 = vVar.f94359b + min;
        vVar.f94359b = i10;
        this.f94277b -= (long) min;
        if (i10 == vVar.f94360c) {
            this.f94276a = vVar.b();
            w.a(vVar);
        }
        return min;
    }

    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i10, int i11) {
        b0.b((long) bArr.length, (long) i10, (long) i11);
        v vVar = this.f94276a;
        if (vVar == null) {
            return -1;
        }
        int min = Math.min(i11, vVar.f94360c - vVar.f94359b);
        System.arraycopy(vVar.f94358a, vVar.f94359b, bArr, i10, min);
        int i12 = vVar.f94359b + min;
        vVar.f94359b = i12;
        this.f94277b -= (long) min;
        if (i12 == vVar.f94360c) {
            this.f94276a = vVar.b();
            w.a(vVar);
        }
        return min;
    }

    public byte readByte() {
        long j10 = this.f94277b;
        if (j10 != 0) {
            v vVar = this.f94276a;
            int i10 = vVar.f94359b;
            int i11 = vVar.f94360c;
            int i12 = i10 + 1;
            byte b10 = vVar.f94358a[i10];
            this.f94277b = j10 - 1;
            if (i12 == i11) {
                this.f94276a = vVar.b();
                w.a(vVar);
            } else {
                vVar.f94359b = i12;
            }
            return b10;
        }
        throw new IllegalStateException("size == 0");
    }

    public void readFully(byte[] bArr) throws EOFException {
        int i10 = 0;
        while (i10 < bArr.length) {
            int read = read(bArr, i10, bArr.length - i10);
            if (read != -1) {
                i10 += read;
            } else {
                throw new EOFException();
            }
        }
    }

    public int readInt() {
        long j10 = this.f94277b;
        if (j10 >= 4) {
            v vVar = this.f94276a;
            int i10 = vVar.f94359b;
            int i11 = vVar.f94360c;
            if (i11 - i10 < 4) {
                return ((readByte() & 255) << BinaryMemcacheOpcodes.FLUSHQ) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = vVar.f94358a;
            int i12 = i10 + 1;
            int i13 = i12 + 1;
            byte b10 = ((bArr[i10] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i12] & 255) << 16);
            int i14 = i13 + 1;
            byte b11 = b10 | ((bArr[i13] & 255) << 8);
            int i15 = i14 + 1;
            byte b12 = b11 | (bArr[i14] & 255);
            this.f94277b = j10 - 4;
            if (i15 == i11) {
                this.f94276a = vVar.b();
                w.a(vVar);
            } else {
                vVar.f94359b = i15;
            }
            return b12;
        }
        throw new IllegalStateException("size < 4: " + this.f94277b);
    }

    public long readLong() {
        long j10 = this.f94277b;
        if (j10 >= 8) {
            v vVar = this.f94276a;
            int i10 = vVar.f94359b;
            int i11 = vVar.f94360c;
            if (i11 - i10 < 8) {
                return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
            }
            byte[] bArr = vVar.f94358a;
            int i12 = i10 + 1;
            int i13 = i12 + 1;
            long j11 = (((long) bArr[i12]) & 255) << 48;
            int i14 = i13 + 1;
            int i15 = i14 + 1;
            int i16 = i15 + 1;
            int i17 = i16 + 1;
            int i18 = i17 + 1;
            int i19 = i18 + 1;
            long j12 = j11 | ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i13]) & 255) << 40) | ((((long) bArr[i14]) & 255) << 32) | ((((long) bArr[i15]) & 255) << 24) | ((((long) bArr[i16]) & 255) << 16) | ((((long) bArr[i17]) & 255) << 8) | (((long) bArr[i18]) & 255);
            this.f94277b = j10 - 8;
            if (i19 == i11) {
                this.f94276a = vVar.b();
                w.a(vVar);
            } else {
                vVar.f94359b = i19;
            }
            return j12;
        }
        throw new IllegalStateException("size < 8: " + this.f94277b);
    }

    public short readShort() {
        long j10 = this.f94277b;
        if (j10 >= 2) {
            v vVar = this.f94276a;
            int i10 = vVar.f94359b;
            int i11 = vVar.f94360c;
            if (i11 - i10 < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = vVar.f94358a;
            int i12 = i10 + 1;
            int i13 = i12 + 1;
            byte b10 = ((bArr[i10] & 255) << 8) | (bArr[i12] & 255);
            this.f94277b = j10 - 2;
            if (i13 == i11) {
                this.f94276a = vVar.b();
                w.a(vVar);
            } else {
                vVar.f94359b = i13;
            }
            return (short) b10;
        }
        throw new IllegalStateException("size < 2: " + this.f94277b);
    }

    public boolean request(long j10) {
        return this.f94277b >= j10;
    }

    public int s3() {
        return b0.c(readInt());
    }

    public void skip(long j10) throws EOFException {
        while (j10 > 0) {
            v vVar = this.f94276a;
            if (vVar != null) {
                int min = (int) Math.min(j10, (long) (vVar.f94360c - vVar.f94359b));
                long j11 = (long) min;
                this.f94277b -= j11;
                j10 -= j11;
                v vVar2 = this.f94276a;
                int i10 = vVar2.f94359b + min;
                vVar2.f94359b = i10;
                if (i10 == vVar2.f94360c) {
                    this.f94276a = vVar2.b();
                    w.a(vVar2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public long t0(byte b10, long j10) {
        return v0(b10, j10, Long.MAX_VALUE);
    }

    public long t1() {
        return b0.d(readLong());
    }

    public z timeout() {
        return z.f94368d;
    }

    public String toString() {
        return H1().toString();
    }

    public void u0(c cVar, long j10) throws EOFException {
        long j11 = this.f94277b;
        if (j11 >= j10) {
            cVar.R0(this, j10);
        } else {
            cVar.R0(this, j11);
            throw new EOFException();
        }
    }

    public long v0(byte b10, long j10, long j11) {
        v vVar;
        long j12 = 0;
        if (j10 < 0 || j11 < j10) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", new Object[]{Long.valueOf(this.f94277b), Long.valueOf(j10), Long.valueOf(j11)}));
        }
        long j13 = this.f94277b;
        long j14 = j11 > j13 ? j13 : j11;
        if (j10 == j14 || (vVar = this.f94276a) == null) {
            return -1;
        }
        if (j13 - j10 < j10) {
            while (j13 > j10) {
                vVar = vVar.f94364g;
                j13 -= (long) (vVar.f94360c - vVar.f94359b);
            }
        } else {
            while (true) {
                long j15 = ((long) (vVar.f94360c - vVar.f94359b)) + j12;
                if (j15 >= j10) {
                    break;
                }
                vVar = vVar.f94363f;
                j12 = j15;
            }
            j13 = j12;
        }
        long j16 = j10;
        while (j13 < j14) {
            byte[] bArr = vVar.f94358a;
            int min = (int) Math.min((long) vVar.f94360c, (((long) vVar.f94359b) + j14) - j13);
            for (int i10 = (int) ((((long) vVar.f94359b) + j16) - j13); i10 < min; i10++) {
                if (bArr[i10] == b10) {
                    return ((long) (i10 - vVar.f94359b)) + j13;
                }
            }
            byte b11 = b10;
            j13 += (long) (vVar.f94360c - vVar.f94359b);
            vVar = vVar.f94363f;
            j16 = j13;
        }
        return -1;
    }

    public boolean v2() {
        return this.f94277b == 0;
    }

    public long w0(ByteString byteString) {
        return I1(byteString, 0);
    }

    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i10 = remaining;
            while (i10 > 0) {
                v o22 = o2(1);
                int min = Math.min(i10, 8192 - o22.f94360c);
                byteBuffer.get(o22.f94358a, o22.f94360c, min);
                i10 -= min;
                o22.f94360c += min;
            }
            this.f94277b += (long) remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    public final byte x(long j10) {
        int i10;
        b0.b(this.f94277b, j10, 1);
        long j11 = this.f94277b;
        if (j11 - j10 > j10) {
            v vVar = this.f94276a;
            while (true) {
                int i11 = vVar.f94360c;
                int i12 = vVar.f94359b;
                long j12 = (long) (i11 - i12);
                if (j10 < j12) {
                    return vVar.f94358a[i12 + ((int) j10)];
                }
                j10 -= j12;
                vVar = vVar.f94363f;
            }
        } else {
            long j13 = j10 - j11;
            v vVar2 = this.f94276a;
            do {
                vVar2 = vVar2.f94364g;
                int i13 = vVar2.f94360c;
                i10 = vVar2.f94359b;
                j13 += (long) (i13 - i10);
            } while (j13 < 0);
            return vVar2.f94358a[i10 + ((int) j13)];
        }
    }

    public final long x1() {
        return this.f94277b;
    }

    public String x3() {
        try {
            return B3(this.f94277b, b0.f94273a);
        } catch (EOFException e10) {
            throw new AssertionError(e10);
        }
    }

    @Nullable
    public String y0() throws EOFException {
        long P1 = P1((byte) 10);
        if (P1 != -1) {
            return U(P1);
        }
        long j10 = this.f94277b;
        if (j10 != 0) {
            return T1(j10);
        }
        return null;
    }

    public final ByteString z(ByteString byteString) {
        return y("HmacSHA1", byteString);
    }

    /* renamed from: z2 */
    public c D3(ByteString byteString) {
        if (byteString != null) {
            byteString.write(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    /* renamed from: z3 */
    public c h0(long j10) {
        return writeLong(b0.d(j10));
    }
}
