package org.bouncycastle.crypto.engines;

import com.tplink.tpm5.component.more.wan.b;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.MaxBytesExceededException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.h0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.j;
import org.bouncycastle.util.o;

public class f1 implements h0 {

    /* renamed from: j  reason: collision with root package name */
    public static final int f49805j = 20;

    /* renamed from: k  reason: collision with root package name */
    private static final int f49806k = 16;

    /* renamed from: l  reason: collision with root package name */
    private static final int[] f49807l = o.u(Strings.i("expand 16-byte kexpand 32-byte k"), 0, 8);

    /* renamed from: m  reason: collision with root package name */
    protected static final byte[] f49808m = Strings.i("expand 32-byte k");

    /* renamed from: n  reason: collision with root package name */
    protected static final byte[] f49809n = Strings.i("expand 16-byte k");

    /* renamed from: a  reason: collision with root package name */
    protected int f49810a;

    /* renamed from: b  reason: collision with root package name */
    private int f49811b;

    /* renamed from: c  reason: collision with root package name */
    protected int[] f49812c;

    /* renamed from: d  reason: collision with root package name */
    protected int[] f49813d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f49814e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f49815f;

    /* renamed from: g  reason: collision with root package name */
    private int f49816g;

    /* renamed from: h  reason: collision with root package name */
    private int f49817h;

    /* renamed from: i  reason: collision with root package name */
    private int f49818i;

    public f1() {
        this(20);
    }

    public f1(int i10) {
        this.f49811b = 0;
        this.f49812c = new int[16];
        this.f49813d = new int[16];
        this.f49814e = new byte[64];
        this.f49815f = false;
        if (i10 <= 0 || (i10 & 1) != 0) {
            throw new IllegalArgumentException("'rounds' must be a positive, even number");
        }
        this.f49810a = i10;
    }

    private boolean j() {
        int i10 = this.f49816g + 1;
        this.f49816g = i10;
        if (i10 == 0) {
            int i11 = this.f49817h + 1;
            this.f49817h = i11;
            if (i11 == 0) {
                int i12 = this.f49818i + 1;
                this.f49818i = i12;
                return (i12 & 32) != 0;
            }
        }
        return false;
    }

    private boolean k(int i10) {
        int i11 = this.f49816g + i10;
        this.f49816g = i11;
        if (i11 >= i10 || i11 < 0) {
            return false;
        }
        int i12 = this.f49817h + 1;
        this.f49817h = i12;
        if (i12 != 0) {
            return false;
        }
        int i13 = this.f49818i + 1;
        this.f49818i = i13;
        return (i13 & 32) != 0;
    }

    private void n() {
        this.f49816g = 0;
        this.f49817h = 0;
        this.f49818i = 0;
    }

    public static void q(int i10, int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        if (iArr3.length != 16) {
            throw new IllegalArgumentException();
        } else if (iArr4.length != 16) {
            throw new IllegalArgumentException();
        } else if (i10 % 2 == 0) {
            boolean z10 = false;
            int i11 = iArr3[0];
            int i12 = iArr3[1];
            int i13 = iArr3[2];
            int i14 = iArr3[3];
            int i15 = iArr3[4];
            int i16 = iArr3[5];
            int i17 = iArr3[6];
            int i18 = 7;
            int i19 = iArr3[7];
            int i20 = iArr3[8];
            int i21 = 9;
            int i22 = iArr3[9];
            int i23 = iArr3[10];
            int i24 = iArr3[11];
            int i25 = iArr3[12];
            int i26 = 13;
            int i27 = iArr3[13];
            int i28 = iArr3[14];
            int i29 = iArr3[15];
            int i30 = i28;
            int i31 = i27;
            int i32 = i25;
            int i33 = i24;
            int i34 = i23;
            int i35 = i22;
            int i36 = i20;
            int i37 = i19;
            int i38 = i17;
            int i39 = i16;
            int i40 = i15;
            int i41 = i14;
            int i42 = i13;
            int i43 = i12;
            int i44 = i11;
            int i45 = i10;
            while (i45 > 0) {
                int e10 = j.e(i44 + i32, i18) ^ i40;
                int e11 = i36 ^ j.e(e10 + i44, i21);
                int e12 = i32 ^ j.e(e11 + e10, i26);
                int e13 = j.e(e12 + e11, 18) ^ i44;
                int e14 = i35 ^ j.e(i39 + i43, i18);
                int e15 = i31 ^ j.e(e14 + i39, i21);
                int e16 = i43 ^ j.e(e15 + e14, i26);
                int e17 = j.e(e16 + e15, 18) ^ i39;
                int e18 = i30 ^ j.e(i34 + i38, 7);
                int e19 = i42 ^ j.e(e18 + i34, 9);
                int e20 = i38 ^ j.e(e19 + e18, 13);
                int e21 = i34 ^ j.e(e20 + e19, 18);
                int e22 = i41 ^ j.e(i29 + i33, 7);
                int e23 = i37 ^ j.e(e22 + i29, 9);
                int i46 = i45;
                int e24 = i33 ^ j.e(e23 + e22, 13);
                int i47 = e15;
                int e25 = i29 ^ j.e(e24 + e23, 18);
                int i48 = e12;
                i43 = e16 ^ j.e(e13 + e22, 7);
                i42 = e19 ^ j.e(i43 + e13, 9);
                int e26 = e22 ^ j.e(i42 + i43, 13);
                int e27 = e13 ^ j.e(e26 + i42, 18);
                i38 = e20 ^ j.e(e17 + e10, 7);
                i37 = e23 ^ j.e(i38 + e17, 9);
                int e28 = j.e(i37 + i38, 13) ^ e10;
                i39 = e17 ^ j.e(e28 + i37, 18);
                i33 = e24 ^ j.e(e21 + e14, 7);
                int e29 = j.e(i33 + e21, 9) ^ e11;
                i35 = e14 ^ j.e(e29 + i33, 13);
                i34 = e21 ^ j.e(i35 + e29, 18);
                i32 = i48 ^ j.e(e25 + e18, 7);
                i31 = i47 ^ j.e(i32 + e25, 9);
                i30 = e18 ^ j.e(i31 + i32, 13);
                i29 = e25 ^ j.e(i30 + i31, 18);
                i41 = e26;
                i36 = e29;
                i44 = e27;
                i40 = e28;
                z10 = false;
                i26 = 13;
                i21 = 9;
                i18 = 7;
                int[] iArr5 = iArr;
                i45 = i46 - 2;
                int[] iArr6 = iArr2;
            }
            char c10 = z10;
            iArr2[c10] = i44 + iArr[c10];
            iArr2[1] = i43 + iArr[1];
            iArr2[2] = i42 + iArr[2];
            iArr2[3] = i41 + iArr[3];
            iArr2[4] = i40 + iArr[4];
            iArr2[5] = i39 + iArr[5];
            iArr2[6] = i38 + iArr[6];
            iArr2[7] = i37 + iArr[7];
            iArr2[8] = i36 + iArr[8];
            iArr2[9] = i35 + iArr[9];
            iArr2[10] = i34 + iArr[10];
            iArr2[11] = i33 + iArr[11];
            iArr2[12] = i32 + iArr[12];
            iArr2[13] = i31 + iArr[13];
            iArr2[14] = i30 + iArr[14];
            iArr2[15] = i29 + iArr[15];
        } else {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            if (a10 == null || a10.length != i()) {
                throw new IllegalArgumentException(b() + " requires exactly " + i() + " bytes of IV");
            }
            k b10 = v1Var.b();
            if (b10 == null) {
                if (this.f49815f) {
                    r((byte[]) null, a10);
                } else {
                    throw new IllegalStateException(b() + " KeyParameter can not be null for first initialisation");
                }
            } else if (b10 instanceof n1) {
                r(((n1) b10).a(), a10);
            } else {
                throw new IllegalArgumentException(b() + " Init parameters must contain a KeyParameter (or null for re-init)");
            }
            reset();
            this.f49815f = true;
            return;
        }
        throw new IllegalArgumentException(b() + " Init parameters must include an IV");
    }

    public String b() {
        if (this.f49810a == 20) {
            return "Salsa20";
        }
        return "Salsa20" + b.K + this.f49810a;
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (!this.f49815f) {
            throw new IllegalStateException(b() + " not initialised");
        } else if (i10 + i11 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i12 + i11 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        } else if (!k(i11)) {
            for (int i13 = 0; i13 < i11; i13++) {
                byte[] bArr3 = this.f49814e;
                int i14 = this.f49811b;
                bArr2[i13 + i12] = (byte) (bArr3[i14] ^ bArr[i13 + i10]);
                int i15 = (i14 + 1) & 63;
                this.f49811b = i15;
                if (i15 == 0) {
                    d();
                    g(this.f49814e);
                }
            }
            return i11;
        } else {
            throw new MaxBytesExceededException("2^70 byte limit per IV would be exceeded; Change IV");
        }
    }

    /* access modifiers changed from: protected */
    public void d() {
        int[] iArr = this.f49812c;
        int i10 = iArr[8] + 1;
        iArr[8] = i10;
        if (i10 == 0) {
            iArr[9] = iArr[9] + 1;
        }
    }

    public byte e(byte b10) {
        if (!j()) {
            byte[] bArr = this.f49814e;
            int i10 = this.f49811b;
            byte b11 = (byte) (b10 ^ bArr[i10]);
            int i11 = (i10 + 1) & 63;
            this.f49811b = i11;
            if (i11 == 0) {
                d();
                g(this.f49814e);
            }
            return b11;
        }
        throw new MaxBytesExceededException("2^70 byte limit per IV; Change IV");
    }

    /* access modifiers changed from: protected */
    public void f(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 > 0) {
            int[] iArr = this.f49812c;
            iArr[9] = iArr[9] + i10;
        }
        int[] iArr2 = this.f49812c;
        int i12 = iArr2[8];
        int i13 = i11 + i12;
        iArr2[8] = i13;
        if (i12 != 0 && i13 < i12) {
            iArr2[9] = iArr2[9] + 1;
        }
    }

    /* access modifiers changed from: protected */
    public void g(byte[] bArr) {
        q(this.f49810a, this.f49812c, this.f49813d);
        o.o(this.f49813d, bArr, 0);
    }

    public long getPosition() {
        return (h() * 64) + ((long) this.f49811b);
    }

    /* access modifiers changed from: protected */
    public long h() {
        int[] iArr = this.f49812c;
        return (((long) iArr[9]) << 32) | (((long) iArr[8]) & 4294967295L);
    }

    /* access modifiers changed from: protected */
    public int i() {
        return 8;
    }

    /* access modifiers changed from: protected */
    public void l(int i10, int[] iArr, int i11) {
        int i12 = (i10 - 16) / 4;
        int[] iArr2 = f49807l;
        iArr[i11] = iArr2[i12];
        iArr[i11 + 1] = iArr2[i12 + 1];
        iArr[i11 + 2] = iArr2[i12 + 2];
        iArr[i11 + 3] = iArr2[i12 + 3];
    }

    /* access modifiers changed from: protected */
    public void m() {
        int[] iArr = this.f49812c;
        iArr[9] = 0;
        iArr[8] = 0;
    }

    /* access modifiers changed from: protected */
    public void o() {
        int[] iArr = this.f49812c;
        int i10 = iArr[8];
        if (i10 == 0 && iArr[9] == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        int i11 = i10 - 1;
        iArr[8] = i11;
        if (i11 == -1) {
            iArr[9] = iArr[9] - 1;
        }
    }

    /* access modifiers changed from: protected */
    public void p(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 != 0) {
            int[] iArr = this.f49812c;
            int i12 = iArr[9];
            if ((((long) i12) & 4294967295L) >= (((long) i10) & 4294967295L)) {
                iArr[9] = i12 - i10;
            } else {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
        }
        int[] iArr2 = this.f49812c;
        int i13 = iArr2[8];
        if ((((long) i13) & 4294967295L) >= (4294967295L & ((long) i11))) {
            iArr2[8] = i13 - i11;
            return;
        }
        int i14 = iArr2[9];
        if (i14 != 0) {
            iArr2[9] = i14 - 1;
            iArr2[8] = i13 - i11;
            return;
        }
        throw new IllegalStateException("attempt to reduce counter past zero.");
    }

    /* access modifiers changed from: protected */
    public void r(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length == 16 || bArr.length == 32) {
                int length = (bArr.length - 16) / 4;
                int[] iArr = this.f49812c;
                int[] iArr2 = f49807l;
                iArr[0] = iArr2[length];
                iArr[5] = iArr2[length + 1];
                iArr[10] = iArr2[length + 2];
                iArr[15] = iArr2[length + 3];
                o.t(bArr, 0, iArr, 1, 4);
                o.t(bArr, bArr.length - 16, this.f49812c, 11, 4);
            } else {
                throw new IllegalArgumentException(b() + " requires 128 bit or 256 bit key");
            }
        }
        o.t(bArr2, 0, this.f49812c, 6, 2);
    }

    public void reset() {
        this.f49811b = 0;
        n();
        m();
        g(this.f49814e);
    }

    public long seekTo(long j10) {
        reset();
        return skip(j10);
    }

    public long skip(long j10) {
        long j11;
        if (j10 >= 0) {
            if (j10 >= 64) {
                long j12 = j10 / 64;
                f(j12);
                j11 = j10 - (j12 * 64);
            } else {
                j11 = j10;
            }
            int i10 = this.f49811b;
            int i11 = (((int) j11) + i10) & 63;
            this.f49811b = i11;
            if (i11 < i10) {
                d();
            }
        } else {
            long j13 = -j10;
            if (j13 >= 64) {
                long j14 = j13 / 64;
                p(j14);
                j13 -= j14 * 64;
            }
            for (long j15 = 0; j15 < j13; j15++) {
                if (this.f49811b == 0) {
                    o();
                }
                this.f49811b = (this.f49811b - 1) & 63;
            }
        }
        g(this.f49814e);
        return j10;
    }
}
