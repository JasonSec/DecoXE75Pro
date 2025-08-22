package org.bouncycastle.crypto.modes;

import java.util.Vector;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.a;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.xbill.DNS.WKSRecord;

public class w implements a {

    /* renamed from: w  reason: collision with root package name */
    private static final int f50894w = 16;

    /* renamed from: a  reason: collision with root package name */
    private f f50895a;

    /* renamed from: b  reason: collision with root package name */
    private f f50896b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f50897c;

    /* renamed from: d  reason: collision with root package name */
    private int f50898d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50899e;

    /* renamed from: f  reason: collision with root package name */
    private Vector f50900f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f50901g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f50902h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f50903i = null;

    /* renamed from: j  reason: collision with root package name */
    private byte[] f50904j = new byte[24];

    /* renamed from: k  reason: collision with root package name */
    private byte[] f50905k = new byte[16];

    /* renamed from: l  reason: collision with root package name */
    private byte[] f50906l;

    /* renamed from: m  reason: collision with root package name */
    private byte[] f50907m;

    /* renamed from: n  reason: collision with root package name */
    private int f50908n;

    /* renamed from: o  reason: collision with root package name */
    private int f50909o;

    /* renamed from: p  reason: collision with root package name */
    private long f50910p;

    /* renamed from: q  reason: collision with root package name */
    private long f50911q;

    /* renamed from: r  reason: collision with root package name */
    private byte[] f50912r;

    /* renamed from: s  reason: collision with root package name */
    private byte[] f50913s;

    /* renamed from: t  reason: collision with root package name */
    private byte[] f50914t = new byte[16];

    /* renamed from: u  reason: collision with root package name */
    private byte[] f50915u;

    /* renamed from: v  reason: collision with root package name */
    private byte[] f50916v;

    public w(f fVar, f fVar2) {
        if (fVar == null) {
            throw new IllegalArgumentException("'hashCipher' cannot be null");
        } else if (fVar.getBlockSize() != 16) {
            throw new IllegalArgumentException("'hashCipher' must have a block size of 16");
        } else if (fVar2 == null) {
            throw new IllegalArgumentException("'mainCipher' cannot be null");
        } else if (fVar2.getBlockSize() != 16) {
            throw new IllegalArgumentException("'mainCipher' must have a block size of 16");
        } else if (fVar.b().equals(fVar2.b())) {
            this.f50895a = fVar;
            this.f50896b = fVar2;
        } else {
            throw new IllegalArgumentException("'hashCipher' and 'mainCipher' must be the same algorithm");
        }
    }

    protected static byte[] j(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int s10 = s(bArr, bArr2);
        bArr2[15] = (byte) ((WKSRecord.Service.LOC_SRV >>> ((1 - s10) << 3)) ^ bArr2[15]);
        return bArr2;
    }

    protected static void k(byte[] bArr, int i10) {
        bArr[i10] = Byte.MIN_VALUE;
        while (true) {
            i10++;
            if (i10 < 16) {
                bArr[i10] = 0;
            } else {
                return;
            }
        }
    }

    protected static int l(long j10) {
        if (j10 == 0) {
            return 64;
        }
        int i10 = 0;
        while ((1 & j10) == 0) {
            i10++;
            j10 >>>= 1;
        }
        return i10;
    }

    protected static int s(byte[] bArr, byte[] bArr2) {
        int i10 = 16;
        int i11 = 0;
        while (true) {
            i10--;
            if (i10 < 0) {
                return i11;
            }
            byte b10 = bArr[i10] & 255;
            bArr2[i10] = (byte) (i11 | (b10 << 1));
            i11 = (b10 >>> 7) & 1;
        }
    }

    protected static void u(byte[] bArr, byte[] bArr2) {
        for (int i10 = 15; i10 >= 0; i10--) {
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        n1 n1Var;
        byte[] bArr;
        boolean z11 = this.f50897c;
        this.f50897c = z10;
        this.f50916v = null;
        if (kVar instanceof a) {
            a aVar = (a) kVar;
            bArr = aVar.d();
            this.f50899e = aVar.a();
            int c10 = aVar.c();
            if (c10 < 64 || c10 > 128 || c10 % 8 != 0) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + c10);
            }
            this.f50898d = c10 / 8;
            n1Var = aVar.b();
        } else if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            bArr = v1Var.a();
            this.f50899e = null;
            this.f50898d = 16;
            n1Var = (n1) v1Var.b();
        } else {
            throw new IllegalArgumentException("invalid parameters passed to OCB");
        }
        this.f50906l = new byte[16];
        this.f50907m = new byte[(z10 ? 16 : this.f50898d + 16)];
        if (bArr == null) {
            bArr = new byte[0];
        }
        if (bArr.length <= 15) {
            if (n1Var != null) {
                this.f50895a.a(true, n1Var);
                this.f50896b.a(z10, n1Var);
                this.f50903i = null;
            } else if (z11 != z10) {
                throw new IllegalArgumentException("cannot change encrypting state without providing key.");
            }
            byte[] bArr2 = new byte[16];
            this.f50901g = bArr2;
            this.f50895a.d(bArr2, 0, bArr2, 0);
            this.f50902h = j(this.f50901g);
            Vector vector = new Vector();
            this.f50900f = vector;
            vector.addElement(j(this.f50902h));
            int q10 = q(bArr);
            int i10 = q10 % 8;
            int i11 = q10 / 8;
            if (i10 == 0) {
                System.arraycopy(this.f50904j, i11, this.f50905k, 0, 16);
            } else {
                for (int i12 = 0; i12 < 16; i12++) {
                    byte[] bArr3 = this.f50904j;
                    i11++;
                    this.f50905k[i12] = (byte) (((bArr3[i11] & 255) >>> (8 - i10)) | ((bArr3[i11] & 255) << i10));
                }
            }
            this.f50908n = 0;
            this.f50909o = 0;
            this.f50910p = 0;
            this.f50911q = 0;
            this.f50912r = new byte[16];
            this.f50913s = new byte[16];
            System.arraycopy(this.f50905k, 0, this.f50914t, 0, 16);
            this.f50915u = new byte[16];
            byte[] bArr4 = this.f50899e;
            if (bArr4 != null) {
                i(bArr4, 0, bArr4.length);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("IV must be no more than 15 bytes");
    }

    public String b() {
        return this.f50896b.b() + "/OCB";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        if (bArr.length >= i10 + i11) {
            int i13 = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                byte[] bArr3 = this.f50907m;
                int i15 = this.f50909o;
                bArr3[i15] = bArr[i10 + i14];
                int i16 = i15 + 1;
                this.f50909o = i16;
                if (i16 == bArr3.length) {
                    p(bArr2, i12 + i13);
                    i13 += 16;
                }
            }
            return i13;
        }
        throw new DataLengthException("Input buffer too short");
    }

    public int d(int i10) {
        int i11 = i10 + this.f50909o;
        if (!this.f50897c) {
            int i12 = this.f50898d;
            if (i11 < i12) {
                return 0;
            }
            i11 -= i12;
        }
        return i11 - (i11 % 16);
    }

    public int doFinal(byte[] bArr, int i10) throws IllegalStateException, InvalidCipherTextException {
        byte[] bArr2;
        if (!this.f50897c) {
            int i11 = this.f50909o;
            int i12 = this.f50898d;
            if (i11 >= i12) {
                int i13 = i11 - i12;
                this.f50909o = i13;
                bArr2 = new byte[i12];
                System.arraycopy(this.f50907m, i13, bArr2, 0, i12);
            } else {
                throw new InvalidCipherTextException("data too short");
            }
        } else {
            bArr2 = null;
        }
        int i14 = this.f50908n;
        if (i14 > 0) {
            k(this.f50906l, i14);
            t(this.f50901g);
        }
        int i15 = this.f50909o;
        if (i15 > 0) {
            if (this.f50897c) {
                k(this.f50907m, i15);
                u(this.f50915u, this.f50907m);
            }
            u(this.f50914t, this.f50901g);
            byte[] bArr3 = new byte[16];
            this.f50895a.d(this.f50914t, 0, bArr3, 0);
            u(this.f50907m, bArr3);
            int length = bArr.length;
            int i16 = this.f50909o;
            if (length >= i10 + i16) {
                System.arraycopy(this.f50907m, 0, bArr, i10, i16);
                if (!this.f50897c) {
                    k(this.f50907m, this.f50909o);
                    u(this.f50915u, this.f50907m);
                }
            } else {
                throw new OutputLengthException("Output buffer too short");
            }
        }
        u(this.f50915u, this.f50914t);
        u(this.f50915u, this.f50902h);
        f fVar = this.f50895a;
        byte[] bArr4 = this.f50915u;
        fVar.d(bArr4, 0, bArr4, 0);
        u(this.f50915u, this.f50913s);
        int i17 = this.f50898d;
        byte[] bArr5 = new byte[i17];
        this.f50916v = bArr5;
        System.arraycopy(this.f50915u, 0, bArr5, 0, i17);
        int i18 = this.f50909o;
        if (this.f50897c) {
            int length2 = bArr.length;
            int i19 = i10 + i18;
            int i20 = this.f50898d;
            if (length2 >= i19 + i20) {
                System.arraycopy(this.f50916v, 0, bArr, i19, i20);
                i18 += this.f50898d;
            } else {
                throw new OutputLengthException("Output buffer too short");
            }
        } else if (!org.bouncycastle.util.a.I(this.f50916v, bArr2)) {
            throw new InvalidCipherTextException("mac check in OCB failed");
        }
        r(false);
        return i18;
    }

    public int e(int i10) {
        int i11 = i10 + this.f50909o;
        if (this.f50897c) {
            return i11 + this.f50898d;
        }
        int i12 = this.f50898d;
        if (i11 < i12) {
            return 0;
        }
        return i11 - i12;
    }

    public f f() {
        return this.f50896b;
    }

    public int g(byte b10, byte[] bArr, int i10) throws DataLengthException {
        byte[] bArr2 = this.f50907m;
        int i11 = this.f50909o;
        bArr2[i11] = b10;
        int i12 = i11 + 1;
        this.f50909o = i12;
        if (i12 != bArr2.length) {
            return 0;
        }
        p(bArr, i10);
        return 16;
    }

    public byte[] getMac() {
        byte[] bArr = this.f50916v;
        return bArr == null ? new byte[this.f50898d] : org.bouncycastle.util.a.p(bArr);
    }

    public void h(byte b10) {
        byte[] bArr = this.f50906l;
        int i10 = this.f50908n;
        bArr[i10] = b10;
        int i11 = i10 + 1;
        this.f50908n = i11;
        if (i11 == bArr.length) {
            o();
        }
    }

    public void i(byte[] bArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr2 = this.f50906l;
            int i13 = this.f50908n;
            bArr2[i13] = bArr[i10 + i12];
            int i14 = i13 + 1;
            this.f50908n = i14;
            if (i14 == bArr2.length) {
                o();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void m(byte[] bArr) {
        if (bArr != null) {
            org.bouncycastle.util.a.d0(bArr, (byte) 0);
        }
    }

    /* access modifiers changed from: protected */
    public byte[] n(int i10) {
        while (i10 >= this.f50900f.size()) {
            Vector vector = this.f50900f;
            vector.addElement(j((byte[]) vector.lastElement()));
        }
        return (byte[]) this.f50900f.elementAt(i10);
    }

    /* access modifiers changed from: protected */
    public void o() {
        long j10 = this.f50910p + 1;
        this.f50910p = j10;
        t(n(l(j10)));
        this.f50908n = 0;
    }

    /* access modifiers changed from: protected */
    public void p(byte[] bArr, int i10) {
        if (bArr.length >= i10 + 16) {
            if (this.f50897c) {
                u(this.f50915u, this.f50907m);
                this.f50909o = 0;
            }
            byte[] bArr2 = this.f50914t;
            long j10 = this.f50911q + 1;
            this.f50911q = j10;
            u(bArr2, n(l(j10)));
            u(this.f50907m, this.f50914t);
            f fVar = this.f50896b;
            byte[] bArr3 = this.f50907m;
            fVar.d(bArr3, 0, bArr3, 0);
            u(this.f50907m, this.f50914t);
            System.arraycopy(this.f50907m, 0, bArr, i10, 16);
            if (!this.f50897c) {
                u(this.f50915u, this.f50907m);
                byte[] bArr4 = this.f50907m;
                System.arraycopy(bArr4, 16, bArr4, 0, this.f50898d);
                this.f50909o = this.f50898d;
                return;
            }
            return;
        }
        throw new OutputLengthException("Output buffer too short");
    }

    /* access modifiers changed from: protected */
    public int q(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i10 = 0;
        System.arraycopy(bArr, 0, bArr2, 16 - bArr.length, bArr.length);
        bArr2[0] = (byte) (this.f50898d << 4);
        int length = 15 - bArr.length;
        bArr2[length] = (byte) (bArr2[length] | 1);
        byte b10 = bArr2[15];
        byte b11 = b10 & 63;
        bArr2[15] = (byte) (b10 & 192);
        byte[] bArr3 = this.f50903i;
        if (bArr3 == null || !org.bouncycastle.util.a.g(bArr2, bArr3)) {
            byte[] bArr4 = new byte[16];
            this.f50903i = bArr2;
            this.f50895a.d(bArr2, 0, bArr4, 0);
            System.arraycopy(bArr4, 0, this.f50904j, 0, 16);
            while (i10 < 8) {
                byte[] bArr5 = this.f50904j;
                int i11 = i10 + 16;
                byte b12 = bArr4[i10];
                i10++;
                bArr5[i11] = (byte) (b12 ^ bArr4[i10]);
            }
        }
        return b11;
    }

    /* access modifiers changed from: protected */
    public void r(boolean z10) {
        this.f50895a.reset();
        this.f50896b.reset();
        m(this.f50906l);
        m(this.f50907m);
        this.f50908n = 0;
        this.f50909o = 0;
        this.f50910p = 0;
        this.f50911q = 0;
        m(this.f50912r);
        m(this.f50913s);
        System.arraycopy(this.f50905k, 0, this.f50914t, 0, 16);
        m(this.f50915u);
        if (z10) {
            this.f50916v = null;
        }
        byte[] bArr = this.f50899e;
        if (bArr != null) {
            i(bArr, 0, bArr.length);
        }
    }

    public void reset() {
        r(true);
    }

    /* access modifiers changed from: protected */
    public void t(byte[] bArr) {
        u(this.f50912r, bArr);
        u(this.f50906l, this.f50912r);
        f fVar = this.f50895a;
        byte[] bArr2 = this.f50906l;
        fVar.d(bArr2, 0, bArr2, 0);
        u(this.f50913s, this.f50906l);
    }
}
