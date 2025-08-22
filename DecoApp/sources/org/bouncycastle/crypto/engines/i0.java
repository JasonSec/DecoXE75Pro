package org.bouncycastle.crypto.engines;

import org.apache.commons.net.bsd.a;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.util.o;

public class i0 implements k0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f49861a = 8;

    /* renamed from: b  reason: collision with root package name */
    private final int f49862b = 256;

    /* renamed from: c  reason: collision with root package name */
    private int[] f49863c = null;

    /* renamed from: d  reason: collision with root package name */
    private int[] f49864d = null;

    /* renamed from: e  reason: collision with root package name */
    private int f49865e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f49866f = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f49867g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f49868h = 0;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f49869i = new byte[1024];

    /* renamed from: j  reason: collision with root package name */
    private byte[] f49870j = null;

    /* renamed from: k  reason: collision with root package name */
    private boolean f49871k = false;

    private void d() {
        int i10;
        int i11;
        int i12 = this.f49866f;
        int i13 = this.f49867g + 1;
        this.f49867g = i13;
        this.f49866f = i12 + i13;
        for (int i14 = 0; i14 < 256; i14++) {
            int[] iArr = this.f49863c;
            int i15 = iArr[i14];
            int i16 = i14 & 3;
            if (i16 == 0) {
                i11 = this.f49865e;
                i10 = i11 << 13;
            } else if (i16 == 1) {
                i11 = this.f49865e;
                i10 = i11 >>> 6;
            } else if (i16 == 2) {
                i11 = this.f49865e;
                i10 = i11 << 2;
            } else if (i16 != 3) {
                int i17 = this.f49865e + iArr[(i14 + 128) & 255];
                this.f49865e = i17;
                int i18 = iArr[(i15 >>> 2) & 255] + i17 + this.f49866f;
                iArr[i14] = i18;
                int[] iArr2 = this.f49864d;
                int i19 = iArr[(i18 >>> 10) & 255] + i15;
                this.f49866f = i19;
                iArr2[i14] = i19;
            } else {
                i11 = this.f49865e;
                i10 = i11 >>> 16;
            }
            this.f49865e = i11 ^ i10;
            int i172 = this.f49865e + iArr[(i14 + 128) & 255];
            this.f49865e = i172;
            int i182 = iArr[(i15 >>> 2) & 255] + i172 + this.f49866f;
            iArr[i14] = i182;
            int[] iArr22 = this.f49864d;
            int i192 = iArr[(i182 >>> 10) & 255] + i15;
            this.f49866f = i192;
            iArr22[i14] = i192;
        }
    }

    private void f(int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = i10 ^ (i11 << 11);
        iArr[0] = i12;
        int i13 = iArr[3] + i12;
        iArr[3] = i13;
        int i14 = iArr[2];
        int i15 = i11 + i14;
        iArr[1] = i15;
        int i16 = i15 ^ (i14 >>> 2);
        iArr[1] = i16;
        int i17 = iArr[4] + i16;
        iArr[4] = i17;
        int i18 = i14 + i13;
        iArr[2] = i18;
        int i19 = i18 ^ (i13 << 8);
        iArr[2] = i19;
        int i20 = iArr[5] + i19;
        iArr[5] = i20;
        int i21 = i13 + i17;
        iArr[3] = i21;
        int i22 = i21 ^ (i17 >>> 16);
        iArr[3] = i22;
        int i23 = iArr[6] + i22;
        iArr[6] = i23;
        int i24 = i17 + i20;
        iArr[4] = i24;
        int i25 = (i20 << 10) ^ i24;
        iArr[4] = i25;
        int i26 = iArr[7] + i25;
        iArr[7] = i26;
        int i27 = i20 + i23;
        iArr[5] = i27;
        int i28 = (i23 >>> 4) ^ i27;
        iArr[5] = i28;
        int i29 = i12 + i28;
        iArr[0] = i29;
        int i30 = i23 + i26;
        iArr[6] = i30;
        int i31 = (i26 << 8) ^ i30;
        iArr[6] = i31;
        int i32 = i16 + i31;
        iArr[1] = i32;
        int i33 = i26 + i29;
        iArr[7] = i33;
        int i34 = (i29 >>> 9) ^ i33;
        iArr[7] = i34;
        iArr[2] = i19 + i34;
        iArr[0] = i29 + i32;
    }

    private void g(byte[] bArr) {
        this.f49870j = bArr;
        if (this.f49863c == null) {
            this.f49863c = new int[256];
        }
        if (this.f49864d == null) {
            this.f49864d = new int[256];
        }
        for (int i10 = 0; i10 < 256; i10++) {
            int[] iArr = this.f49863c;
            this.f49864d[i10] = 0;
            iArr[i10] = 0;
        }
        this.f49867g = 0;
        this.f49866f = 0;
        this.f49865e = 0;
        this.f49868h = 0;
        int length = bArr.length + (bArr.length & 3);
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        for (int i11 = 0; i11 < length; i11 += 4) {
            this.f49864d[i11 >>> 2] = o.r(bArr2, i11);
        }
        int[] iArr2 = new int[8];
        for (int i12 = 0; i12 < 8; i12++) {
            iArr2[i12] = -1640531527;
        }
        for (int i13 = 0; i13 < 4; i13++) {
            f(iArr2);
        }
        int i14 = 0;
        while (i14 < 2) {
            for (int i15 = 0; i15 < 256; i15 += 8) {
                for (int i16 = 0; i16 < 8; i16++) {
                    iArr2[i16] = iArr2[i16] + (i14 < 1 ? this.f49864d[i15 + i16] : this.f49863c[i15 + i16]);
                }
                f(iArr2);
                for (int i17 = 0; i17 < 8; i17++) {
                    this.f49863c[i15 + i17] = iArr2[i17];
                }
            }
            i14++;
        }
        d();
        this.f49871k = true;
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            g(((n1) kVar).a());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to ISAAC init - " + kVar.getClass().getName());
    }

    public String b() {
        return "ISAAC";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (!this.f49871k) {
            throw new IllegalStateException(b() + " not initialised");
        } else if (i10 + i11 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i12 + i11 <= bArr2.length) {
            for (int i13 = 0; i13 < i11; i13++) {
                if (this.f49868h == 0) {
                    d();
                    this.f49869i = o.l(this.f49864d);
                }
                byte[] bArr3 = this.f49869i;
                int i14 = this.f49868h;
                bArr2[i13 + i12] = (byte) (bArr3[i14] ^ bArr[i13 + i10]);
                this.f49868h = (i14 + 1) & a.A;
            }
            return i11;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public byte e(byte b10) {
        if (this.f49868h == 0) {
            d();
            this.f49869i = o.l(this.f49864d);
        }
        byte[] bArr = this.f49869i;
        int i10 = this.f49868h;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        this.f49868h = (i10 + 1) & a.A;
        return b11;
    }

    public void reset() {
        g(this.f49870j);
    }
}
