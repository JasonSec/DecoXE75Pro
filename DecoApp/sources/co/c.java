package co;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.b;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.util.a;
import org.bouncycastle.util.p;

public class c implements b {

    /* renamed from: i  reason: collision with root package name */
    public static final String f22500i = "org.bouncycastle.pkcs1.strict";

    /* renamed from: j  reason: collision with root package name */
    public static final String f22501j = "org.bouncycastle.pkcs1.not_strict";

    /* renamed from: k  reason: collision with root package name */
    private static final int f22502k = 10;

    /* renamed from: a  reason: collision with root package name */
    private SecureRandom f22503a;

    /* renamed from: b  reason: collision with root package name */
    private b f22504b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f22505c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f22506d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f22507e;

    /* renamed from: f  reason: collision with root package name */
    private int f22508f = -1;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f22509g = null;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f22510h;

    public c(b bVar) {
        this.f22504b = bVar;
        this.f22507e = k();
    }

    public c(b bVar, int i10) {
        this.f22504b = bVar;
        this.f22507e = k();
        this.f22508f = i10;
    }

    public c(b bVar, byte[] bArr) {
        this.f22504b = bVar;
        this.f22507e = k();
        this.f22509g = bArr;
        this.f22508f = bArr.length;
    }

    private static int e(byte[] bArr, int i10) {
        byte b10 = 0 | (bArr[0] ^ 2);
        int i11 = i10 + 1;
        int length = bArr.length - i11;
        for (int i12 = 1; i12 < length; i12++) {
            byte b11 = bArr[i12];
            byte b12 = b11 | (b11 >> 1);
            byte b13 = b12 | (b12 >> 2);
            b10 |= ((b13 | (b13 >> 4)) & 1) - 1;
        }
        byte b14 = bArr[bArr.length - i11] | b10;
        byte b15 = b14 | (b14 >> 1);
        byte b16 = b15 | (b15 >> 2);
        return ~(((b16 | (b16 >> 4)) & 1) - 1);
    }

    private byte[] f(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (this.f22508f != -1) {
            return g(bArr, i10, i11);
        }
        byte[] d10 = this.f22504b.d(bArr, i10, i11);
        boolean z10 = true;
        boolean z11 = this.f22507e & (d10.length != this.f22504b.b());
        if (d10.length < b()) {
            d10 = this.f22510h;
        }
        byte b10 = d10[0];
        boolean z12 = !this.f22506d ? b10 != 1 : b10 != 2;
        int i12 = i(b10, d10) + 1;
        if (i12 >= 10) {
            z10 = false;
        }
        if (z12 || z10) {
            a.d0(d10, (byte) 0);
            throw new InvalidCipherTextException("block incorrect");
        } else if (!z11) {
            int length = d10.length - i12;
            byte[] bArr2 = new byte[length];
            System.arraycopy(d10, i12, bArr2, 0, length);
            return bArr2;
        } else {
            a.d0(d10, (byte) 0);
            throw new InvalidCipherTextException("block incorrect size");
        }
    }

    private byte[] g(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (this.f22506d) {
            byte[] d10 = this.f22504b.d(bArr, i10, i11);
            byte[] bArr2 = this.f22509g;
            if (bArr2 == null) {
                bArr2 = new byte[this.f22508f];
                this.f22503a.nextBytes(bArr2);
            }
            if (this.f22507e && (d10.length != this.f22504b.b())) {
                d10 = this.f22510h;
            }
            int e10 = e(d10, this.f22508f);
            byte[] bArr3 = new byte[this.f22508f];
            int i12 = 0;
            while (true) {
                int i13 = this.f22508f;
                if (i12 < i13) {
                    bArr3[i12] = (byte) ((d10[(d10.length - i13) + i12] & (~e10)) | (bArr2[i12] & e10));
                    i12++;
                } else {
                    a.d0(d10, (byte) 0);
                    return bArr3;
                }
            }
        } else {
            throw new InvalidCipherTextException("sorry, this method is only for decryption, not for signing");
        }
    }

    private byte[] h(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (i11 <= c()) {
            int c10 = this.f22504b.c();
            byte[] bArr2 = new byte[c10];
            if (this.f22506d) {
                bArr2[0] = 1;
                for (int i12 = 1; i12 != (c10 - i11) - 1; i12++) {
                    bArr2[i12] = -1;
                }
            } else {
                this.f22503a.nextBytes(bArr2);
                bArr2[0] = 2;
                for (int i13 = 1; i13 != (c10 - i11) - 1; i13++) {
                    while (bArr2[i13] == 0) {
                        bArr2[i13] = (byte) this.f22503a.nextInt();
                    }
                }
            }
            int i14 = c10 - i11;
            bArr2[i14 - 1] = 0;
            System.arraycopy(bArr, i10, bArr2, i14, i11);
            return this.f22504b.d(bArr2, 0, c10);
        }
        throw new IllegalArgumentException("input data too large");
    }

    private int i(byte b10, byte[] bArr) throws InvalidCipherTextException {
        int i10 = -1;
        boolean z10 = false;
        for (int i11 = 1; i11 != bArr.length; i11++) {
            byte b11 = bArr[i11];
            if ((b11 == 0) && (i10 < 0)) {
                i10 = i11;
            }
            z10 |= (b11 != -1) & (b10 == 1) & (i10 < 0);
        }
        if (z10) {
            return -1;
        }
        return i10;
    }

    private boolean k() {
        if (p.e(f22501j, true)) {
            return false;
        }
        return !p.e(f22500i, false);
    }

    public void a(boolean z10, k kVar) {
        org.bouncycastle.crypto.params.c cVar;
        if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f22503a = w1Var.b();
            cVar = (org.bouncycastle.crypto.params.c) w1Var.a();
        } else {
            cVar = (org.bouncycastle.crypto.params.c) kVar;
            if (!cVar.e() && z10) {
                this.f22503a = n.f();
            }
        }
        this.f22504b.a(z10, kVar);
        this.f22506d = cVar.e();
        this.f22505c = z10;
        this.f22510h = new byte[this.f22504b.b()];
        if (this.f22508f > 0 && this.f22509g == null && this.f22503a == null) {
            throw new IllegalArgumentException("encoder requires random");
        }
    }

    public int b() {
        int b10 = this.f22504b.b();
        return this.f22505c ? b10 : b10 - 10;
    }

    public int c() {
        int c10 = this.f22504b.c();
        return this.f22505c ? c10 - 10 : c10;
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        return this.f22505c ? h(bArr, i10, i11) : f(bArr, i10, i11);
    }

    public b j() {
        return this.f22504b;
    }
}
