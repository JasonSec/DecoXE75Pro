package org.bouncycastle.crypto.macs;

import com.tplink.tpm5.component.more.wireless.repository.bo.result.BandwidthType;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.modes.c;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.util.o;
import org.xbill.DNS.WKSRecord;

public class e implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50519a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50520b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50521c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50522d;

    /* renamed from: e  reason: collision with root package name */
    private int f50523e;

    /* renamed from: f  reason: collision with root package name */
    private f f50524f;

    /* renamed from: g  reason: collision with root package name */
    private int f50525g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f50526h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f50527i;

    public e(f fVar) {
        this(fVar, fVar.getBlockSize() * 8);
    }

    public e(f fVar, int i10) {
        if (i10 % 8 != 0) {
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        } else if (i10 <= fVar.getBlockSize() * 8) {
            this.f50524f = new c(fVar);
            this.f50525g = i10 / 8;
            this.f50519a = e(fVar.getBlockSize());
            this.f50521c = new byte[fVar.getBlockSize()];
            this.f50522d = new byte[fVar.getBlockSize()];
            this.f50520b = new byte[fVar.getBlockSize()];
            this.f50523e = 0;
        } else {
            throw new IllegalArgumentException("MAC size must be less or equal to " + (fVar.getBlockSize() * 8));
        }
    }

    private byte[] d(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        byte b10 = (-f(bArr, bArr2)) & 255;
        int length = bArr.length - 3;
        byte b11 = bArr2[length];
        byte[] bArr3 = this.f50519a;
        bArr2[length] = (byte) (b11 ^ (bArr3[1] & b10));
        int length2 = bArr.length - 2;
        bArr2[length2] = (byte) ((bArr3[2] & b10) ^ bArr2[length2]);
        int length3 = bArr.length - 1;
        bArr2[length3] = (byte) ((b10 & bArr3[3]) ^ bArr2[length3]);
        return bArr2;
    }

    private static byte[] e(int i10) {
        int i11 = i10 * 8;
        int i12 = WKSRecord.Service.LOC_SRV;
        switch (i11) {
            case 64:
            case BandwidthType.BANDWIDTH320 /*320*/:
                i12 = 27;
                break;
            case 128:
            case 192:
                break;
            case 160:
                i12 = 45;
                break;
            case p1.f96724s4 /*224*/:
                i12 = 777;
                break;
            case 256:
                i12 = 1061;
                break;
            case 384:
                i12 = 4109;
                break;
            case 448:
                i12 = 2129;
                break;
            case 512:
                i12 = 293;
                break;
            case 768:
                i12 = 655377;
                break;
            case 1024:
                i12 = 524355;
                break;
            case 2048:
                i12 = 548865;
                break;
            default:
                throw new IllegalArgumentException("Unknown block size for CMAC: " + i11);
        }
        return o.k(i12);
    }

    private static int f(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = 0;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            byte b10 = bArr[length] & 255;
            bArr2[length] = (byte) (i10 | (b10 << 1));
            i10 = (b10 >>> 7) & 1;
        }
    }

    public void a(k kVar) {
        g(kVar);
        this.f50524f.a(true, kVar);
        byte[] bArr = this.f50520b;
        byte[] bArr2 = new byte[bArr.length];
        this.f50524f.d(bArr, 0, bArr2, 0);
        byte[] d10 = d(bArr2);
        this.f50526h = d10;
        this.f50527i = d(d10);
        reset();
    }

    public String b() {
        return this.f50524f.b();
    }

    public int c() {
        return this.f50525g;
    }

    public int doFinal(byte[] bArr, int i10) {
        byte[] bArr2;
        if (this.f50523e == this.f50524f.getBlockSize()) {
            bArr2 = this.f50526h;
        } else {
            new org.bouncycastle.crypto.paddings.c().d(this.f50522d, this.f50523e);
            bArr2 = this.f50527i;
        }
        int i11 = 0;
        while (true) {
            byte[] bArr3 = this.f50521c;
            if (i11 < bArr3.length) {
                byte[] bArr4 = this.f50522d;
                bArr4[i11] = (byte) (bArr4[i11] ^ bArr2[i11]);
                i11++;
            } else {
                this.f50524f.d(this.f50522d, 0, bArr3, 0);
                System.arraycopy(this.f50521c, 0, bArr, i10, this.f50525g);
                reset();
                return this.f50525g;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void g(k kVar) {
        if (kVar != null && !(kVar instanceof n1)) {
            throw new IllegalArgumentException("CMac mode only permits key to be set.");
        }
    }

    public void reset() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f50522d;
            if (i10 < bArr.length) {
                bArr[i10] = 0;
                i10++;
            } else {
                this.f50523e = 0;
                this.f50524f.reset();
                return;
            }
        }
    }

    public void update(byte b10) {
        int i10 = this.f50523e;
        byte[] bArr = this.f50522d;
        if (i10 == bArr.length) {
            this.f50524f.d(bArr, 0, this.f50521c, 0);
            this.f50523e = 0;
        }
        byte[] bArr2 = this.f50522d;
        int i11 = this.f50523e;
        this.f50523e = i11 + 1;
        bArr2[i11] = b10;
    }

    public void update(byte[] bArr, int i10, int i11) {
        if (i11 >= 0) {
            int blockSize = this.f50524f.getBlockSize();
            int i12 = this.f50523e;
            int i13 = blockSize - i12;
            if (i11 > i13) {
                System.arraycopy(bArr, i10, this.f50522d, i12, i13);
                this.f50524f.d(this.f50522d, 0, this.f50521c, 0);
                this.f50523e = 0;
                i11 -= i13;
                i10 += i13;
                while (i11 > blockSize) {
                    this.f50524f.d(bArr, i10, this.f50521c, 0);
                    i11 -= blockSize;
                    i10 += blockSize;
                }
            }
            System.arraycopy(bArr, i10, this.f50522d, this.f50523e, i11);
            this.f50523e += i11;
            return;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
