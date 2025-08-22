package org.bouncycastle.crypto.engines;

import androidx.core.app.FrameMetricsAggregator;
import org.apache.commons.net.bsd.a;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;

public class e0 implements k0 {

    /* renamed from: a  reason: collision with root package name */
    private int[] f49776a = new int[512];

    /* renamed from: b  reason: collision with root package name */
    private int[] f49777b = new int[512];

    /* renamed from: c  reason: collision with root package name */
    private int f49778c = 0;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f49779d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f49780e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f49781f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f49782g = new byte[4];

    /* renamed from: h  reason: collision with root package name */
    private int f49783h = 0;

    private static int d(int i10, int i11) {
        return o(i10 - i11);
    }

    private static int f(int i10) {
        return (i10 >>> 3) ^ (q(i10, 7) ^ q(i10, 18));
    }

    private static int g(int i10) {
        return (i10 >>> 10) ^ (q(i10, 17) ^ q(i10, 19));
    }

    private int h(int i10, int i11, int i12) {
        return (q(i10, 10) ^ q(i12, 23)) + q(i11, 8);
    }

    private int i(int i10, int i11, int i12) {
        return (p(i10, 10) ^ p(i12, 23)) + p(i11, 8);
    }

    private byte j() {
        if (this.f49783h == 0) {
            int r10 = r();
            byte[] bArr = this.f49782g;
            bArr[0] = (byte) (r10 & 255);
            int i10 = r10 >> 8;
            bArr[1] = (byte) (i10 & 255);
            int i11 = i10 >> 8;
            bArr[2] = (byte) (i11 & 255);
            bArr[3] = (byte) ((i11 >> 8) & 255);
        }
        byte[] bArr2 = this.f49782g;
        int i12 = this.f49783h;
        byte b10 = bArr2[i12];
        this.f49783h = 3 & (i12 + 1);
        return b10;
    }

    private int k(int i10) {
        int[] iArr = this.f49777b;
        return iArr[i10 & 255] + iArr[((i10 >> 16) & 255) + 256];
    }

    private int l(int i10) {
        int[] iArr = this.f49776a;
        return iArr[i10 & 255] + iArr[((i10 >> 16) & 255) + 256];
    }

    private void m() {
        if (this.f49779d.length == 16) {
            this.f49783h = 0;
            this.f49778c = 0;
            int[] iArr = new int[1280];
            for (int i10 = 0; i10 < 16; i10++) {
                int i11 = i10 >> 2;
                iArr[i11] = ((this.f49779d[i10] & 255) << ((i10 & 3) * 8)) | iArr[i11];
            }
            System.arraycopy(iArr, 0, iArr, 4, 4);
            int i12 = 0;
            while (true) {
                byte[] bArr = this.f49780e;
                if (i12 >= bArr.length || i12 >= 16) {
                    System.arraycopy(iArr, 8, iArr, 12, 4);
                } else {
                    int i13 = (i12 >> 2) + 8;
                    iArr[i13] = ((bArr[i12] & 255) << ((i12 & 3) * 8)) | iArr[i13];
                    i12++;
                }
            }
            System.arraycopy(iArr, 8, iArr, 12, 4);
            for (int i14 = 16; i14 < 1280; i14++) {
                iArr[i14] = g(iArr[i14 - 2]) + iArr[i14 - 7] + f(iArr[i14 - 15]) + iArr[i14 - 16] + i14;
            }
            System.arraycopy(iArr, 256, this.f49776a, 0, 512);
            System.arraycopy(iArr, 768, this.f49777b, 0, 512);
            for (int i15 = 0; i15 < 512; i15++) {
                this.f49776a[i15] = r();
            }
            for (int i16 = 0; i16 < 512; i16++) {
                this.f49777b[i16] = r();
            }
            this.f49778c = 0;
            return;
        }
        throw new IllegalArgumentException("The key must be 128 bits long");
    }

    private static int n(int i10) {
        return i10 & a.A;
    }

    private static int o(int i10) {
        return i10 & FrameMetricsAggregator.f8108u;
    }

    private static int p(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
    }

    private static int q(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    private int r() {
        int i10;
        int i11;
        int o10 = o(this.f49778c);
        if (this.f49778c < 512) {
            int[] iArr = this.f49776a;
            iArr[o10] = iArr[o10] + h(iArr[d(o10, 3)], this.f49776a[d(o10, 10)], this.f49776a[d(o10, FrameMetricsAggregator.f8108u)]);
            i10 = k(this.f49776a[d(o10, 12)]);
            i11 = this.f49776a[o10];
        } else {
            int[] iArr2 = this.f49777b;
            iArr2[o10] = iArr2[o10] + i(iArr2[d(o10, 3)], this.f49777b[d(o10, 10)], this.f49777b[d(o10, FrameMetricsAggregator.f8108u)]);
            i10 = l(this.f49777b[d(o10, 12)]);
            i11 = this.f49777b[o10];
        }
        int i12 = i11 ^ i10;
        this.f49778c = n(this.f49778c + 1);
        return i12;
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        k kVar2;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            this.f49780e = v1Var.a();
            kVar2 = v1Var.b();
        } else {
            this.f49780e = new byte[0];
            kVar2 = kVar;
        }
        if (kVar2 instanceof n1) {
            this.f49779d = ((n1) kVar2).a();
            m();
            this.f49781f = true;
            return;
        }
        throw new IllegalArgumentException("Invalid parameter passed to HC128 init - " + kVar.getClass().getName());
    }

    public String b() {
        return "HC-128";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        if (!this.f49781f) {
            throw new IllegalStateException(b() + " not initialised");
        } else if (i10 + i11 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i12 + i11 <= bArr2.length) {
            for (int i13 = 0; i13 < i11; i13++) {
                bArr2[i12 + i13] = (byte) (bArr[i10 + i13] ^ j());
            }
            return i11;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public byte e(byte b10) {
        return (byte) (b10 ^ j());
    }

    public void reset() {
        m();
    }
}
