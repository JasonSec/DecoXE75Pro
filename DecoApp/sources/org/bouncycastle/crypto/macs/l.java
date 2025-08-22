package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.engines.s;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.modes.c;
import org.bouncycastle.crypto.paddings.a;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;

public class l implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50565a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50566b;

    /* renamed from: c  reason: collision with root package name */
    private int f50567c;

    /* renamed from: d  reason: collision with root package name */
    private f f50568d;

    /* renamed from: e  reason: collision with root package name */
    private a f50569e;

    /* renamed from: f  reason: collision with root package name */
    private int f50570f;

    /* renamed from: g  reason: collision with root package name */
    private n1 f50571g;

    /* renamed from: h  reason: collision with root package name */
    private n1 f50572h;

    public l(f fVar) {
        this(fVar, fVar.getBlockSize() * 8, (a) null);
    }

    public l(f fVar, int i10) {
        this(fVar, i10, (a) null);
    }

    public l(f fVar, int i10, a aVar) {
        if (i10 % 8 != 0) {
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        } else if (fVar instanceof s) {
            this.f50568d = new c(fVar);
            this.f50569e = aVar;
            this.f50570f = i10 / 8;
            this.f50565a = new byte[fVar.getBlockSize()];
            this.f50566b = new byte[fVar.getBlockSize()];
            this.f50567c = 0;
        } else {
            throw new IllegalArgumentException("cipher must be instance of DESEngine");
        }
    }

    public l(f fVar, a aVar) {
        this(fVar, fVar.getBlockSize() * 8, aVar);
    }

    public void a(k kVar) {
        n1 n1Var;
        reset();
        boolean z10 = kVar instanceof n1;
        if (z10 || (kVar instanceof v1)) {
            byte[] a10 = (z10 ? (n1) kVar : (n1) ((v1) kVar).b()).a();
            if (a10.length == 16) {
                n1Var = new n1(a10, 0, 8);
                this.f50571g = new n1(a10, 8, 8);
                this.f50572h = n1Var;
            } else if (a10.length == 24) {
                n1Var = new n1(a10, 0, 8);
                this.f50571g = new n1(a10, 8, 8);
                this.f50572h = new n1(a10, 16, 8);
            } else {
                throw new IllegalArgumentException("Key must be either 112 or 168 bit long");
            }
            if (kVar instanceof v1) {
                this.f50568d.a(true, new v1(n1Var, ((v1) kVar).a()));
            } else {
                this.f50568d.a(true, n1Var);
            }
        } else {
            throw new IllegalArgumentException("params must be an instance of KeyParameter or ParametersWithIV");
        }
    }

    public String b() {
        return "ISO9797Alg3";
    }

    public int c() {
        return this.f50570f;
    }

    public int doFinal(byte[] bArr, int i10) {
        int blockSize = this.f50568d.getBlockSize();
        if (this.f50569e == null) {
            while (true) {
                int i11 = this.f50567c;
                if (i11 >= blockSize) {
                    break;
                }
                this.f50566b[i11] = 0;
                this.f50567c = i11 + 1;
            }
        } else {
            if (this.f50567c == blockSize) {
                this.f50568d.d(this.f50566b, 0, this.f50565a, 0);
                this.f50567c = 0;
            }
            this.f50569e.d(this.f50566b, this.f50567c);
        }
        this.f50568d.d(this.f50566b, 0, this.f50565a, 0);
        s sVar = new s();
        sVar.a(false, this.f50571g);
        byte[] bArr2 = this.f50565a;
        sVar.d(bArr2, 0, bArr2, 0);
        sVar.a(true, this.f50572h);
        byte[] bArr3 = this.f50565a;
        sVar.d(bArr3, 0, bArr3, 0);
        System.arraycopy(this.f50565a, 0, bArr, i10, this.f50570f);
        reset();
        return this.f50570f;
    }

    public void reset() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f50566b;
            if (i10 < bArr.length) {
                bArr[i10] = 0;
                i10++;
            } else {
                this.f50567c = 0;
                this.f50568d.reset();
                return;
            }
        }
    }

    public void update(byte b10) {
        int i10 = this.f50567c;
        byte[] bArr = this.f50566b;
        if (i10 == bArr.length) {
            this.f50568d.d(bArr, 0, this.f50565a, 0);
            this.f50567c = 0;
        }
        byte[] bArr2 = this.f50566b;
        int i11 = this.f50567c;
        this.f50567c = i11 + 1;
        bArr2[i11] = b10;
    }

    public void update(byte[] bArr, int i10, int i11) {
        if (i11 >= 0) {
            int blockSize = this.f50568d.getBlockSize();
            int i12 = this.f50567c;
            int i13 = blockSize - i12;
            if (i11 > i13) {
                System.arraycopy(bArr, i10, this.f50566b, i12, i13);
                this.f50568d.d(this.f50566b, 0, this.f50565a, 0);
                this.f50567c = 0;
                i11 -= i13;
                i10 += i13;
                while (i11 > blockSize) {
                    this.f50568d.d(bArr, i10, this.f50565a, 0);
                    i11 -= blockSize;
                    i10 += blockSize;
                }
            }
            System.arraycopy(bArr, i10, this.f50566b, this.f50567c, i11);
            this.f50567c += i11;
            return;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
