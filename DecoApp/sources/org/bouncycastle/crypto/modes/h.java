package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.macs.e;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.a;

public class h implements a {

    /* renamed from: m  reason: collision with root package name */
    private static final byte f50726m = 0;

    /* renamed from: n  reason: collision with root package name */
    private static final byte f50727n = 1;

    /* renamed from: o  reason: collision with root package name */
    private static final byte f50728o = 2;

    /* renamed from: a  reason: collision with root package name */
    private c0 f50729a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f50730b;

    /* renamed from: c  reason: collision with root package name */
    private int f50731c;

    /* renamed from: d  reason: collision with root package name */
    private a0 f50732d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50733e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50734f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f50735g = new byte[this.f50731c];

    /* renamed from: h  reason: collision with root package name */
    private int f50736h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f50737i;

    /* renamed from: j  reason: collision with root package name */
    private int f50738j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f50739k;

    /* renamed from: l  reason: collision with root package name */
    private byte[] f50740l;

    public h(f fVar) {
        this.f50731c = fVar.getBlockSize();
        e eVar = new e(fVar);
        this.f50732d = eVar;
        this.f50734f = new byte[eVar.c()];
        this.f50733e = new byte[this.f50732d.c()];
        this.f50729a = new c0(fVar);
    }

    private void j() {
        byte[] bArr = new byte[this.f50731c];
        int i10 = 0;
        this.f50732d.doFinal(bArr, 0);
        while (true) {
            byte[] bArr2 = this.f50735g;
            if (i10 < bArr2.length) {
                bArr2[i10] = (byte) ((this.f50733e[i10] ^ this.f50734f[i10]) ^ bArr[i10]);
                i10++;
            } else {
                return;
            }
        }
    }

    private void l() {
        if (!this.f50739k) {
            this.f50739k = true;
            this.f50732d.doFinal(this.f50734f, 0);
            int i10 = this.f50731c;
            byte[] bArr = new byte[i10];
            bArr[i10 - 1] = 2;
            this.f50732d.update(bArr, 0, i10);
        }
    }

    private int m(byte b10, byte[] bArr, int i10) {
        int i11;
        byte[] bArr2 = this.f50737i;
        int i12 = this.f50738j;
        int i13 = i12 + 1;
        this.f50738j = i13;
        bArr2[i12] = b10;
        if (i13 != bArr2.length) {
            return 0;
        }
        int length = bArr.length;
        int i14 = this.f50731c;
        if (length >= i10 + i14) {
            if (this.f50730b) {
                i11 = this.f50729a.d(bArr2, 0, bArr, i10);
                this.f50732d.update(bArr, i10, this.f50731c);
            } else {
                this.f50732d.update(bArr2, 0, i14);
                i11 = this.f50729a.d(this.f50737i, 0, bArr, i10);
            }
            this.f50738j = 0;
            if (!this.f50730b) {
                byte[] bArr3 = this.f50737i;
                System.arraycopy(bArr3, this.f50731c, bArr3, 0, this.f50736h);
                this.f50738j = this.f50736h;
            }
            return i11;
        }
        throw new OutputLengthException("Output buffer is too short");
    }

    private void n(boolean z10) {
        this.f50729a.reset();
        this.f50732d.reset();
        this.f50738j = 0;
        a.d0(this.f50737i, (byte) 0);
        if (z10) {
            a.d0(this.f50735g, (byte) 0);
        }
        int i10 = this.f50731c;
        byte[] bArr = new byte[i10];
        bArr[i10 - 1] = 1;
        this.f50732d.update(bArr, 0, i10);
        this.f50739k = false;
        byte[] bArr2 = this.f50740l;
        if (bArr2 != null) {
            i(bArr2, 0, bArr2.length);
        }
    }

    private boolean o(byte[] bArr, int i10) {
        byte b10 = 0;
        for (int i11 = 0; i11 < this.f50736h; i11++) {
            b10 |= this.f50735g[i11] ^ bArr[i10 + i11];
        }
        return b10 == 0;
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        k kVar2;
        byte[] bArr;
        this.f50730b = z10;
        if (kVar instanceof org.bouncycastle.crypto.params.a) {
            org.bouncycastle.crypto.params.a aVar = (org.bouncycastle.crypto.params.a) kVar;
            bArr = aVar.d();
            this.f50740l = aVar.a();
            this.f50736h = aVar.c() / 8;
            kVar2 = aVar.b();
        } else if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            bArr = v1Var.a();
            this.f50740l = null;
            this.f50736h = this.f50732d.c() / 2;
            kVar2 = v1Var.b();
        } else {
            throw new IllegalArgumentException("invalid parameters passed to EAX");
        }
        this.f50737i = new byte[(z10 ? this.f50731c : this.f50731c + this.f50736h)];
        byte[] bArr2 = new byte[this.f50731c];
        this.f50732d.a(kVar2);
        int i10 = this.f50731c;
        bArr2[i10 - 1] = 0;
        this.f50732d.update(bArr2, 0, i10);
        this.f50732d.update(bArr, 0, bArr.length);
        this.f50732d.doFinal(this.f50733e, 0);
        this.f50729a.a(true, new v1((k) null, this.f50733e));
        reset();
    }

    public String b() {
        return this.f50729a.g().b() + "/EAX";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        l();
        if (bArr.length >= i10 + i11) {
            int i13 = 0;
            for (int i14 = 0; i14 != i11; i14++) {
                i13 += m(bArr[i10 + i14], bArr2, i12 + i13);
            }
            return i13;
        }
        throw new DataLengthException("Input buffer too short");
    }

    public int d(int i10) {
        int i11 = i10 + this.f50738j;
        if (!this.f50730b) {
            int i12 = this.f50736h;
            if (i11 < i12) {
                return 0;
            }
            i11 -= i12;
        }
        return i11 - (i11 % this.f50731c);
    }

    public int doFinal(byte[] bArr, int i10) throws IllegalStateException, InvalidCipherTextException {
        l();
        int i11 = this.f50738j;
        byte[] bArr2 = this.f50737i;
        byte[] bArr3 = new byte[bArr2.length];
        this.f50738j = 0;
        if (this.f50730b) {
            int i12 = i10 + i11;
            if (bArr.length >= this.f50736h + i12) {
                this.f50729a.d(bArr2, 0, bArr3, 0);
                System.arraycopy(bArr3, 0, bArr, i10, i11);
                this.f50732d.update(bArr3, 0, i11);
                j();
                System.arraycopy(this.f50735g, 0, bArr, i12, this.f50736h);
                n(false);
                return i11 + this.f50736h;
            }
            throw new OutputLengthException("Output buffer too short");
        }
        int i13 = this.f50736h;
        if (i11 < i13) {
            throw new InvalidCipherTextException("data too short");
        } else if (bArr.length >= (i10 + i11) - i13) {
            if (i11 > i13) {
                this.f50732d.update(bArr2, 0, i11 - i13);
                this.f50729a.d(this.f50737i, 0, bArr3, 0);
                System.arraycopy(bArr3, 0, bArr, i10, i11 - this.f50736h);
            }
            j();
            if (o(this.f50737i, i11 - this.f50736h)) {
                n(false);
                return i11 - this.f50736h;
            }
            throw new InvalidCipherTextException("mac check in EAX failed");
        } else {
            throw new OutputLengthException("Output buffer too short");
        }
    }

    public int e(int i10) {
        int i11 = i10 + this.f50738j;
        if (this.f50730b) {
            return i11 + this.f50736h;
        }
        int i12 = this.f50736h;
        if (i11 < i12) {
            return 0;
        }
        return i11 - i12;
    }

    public f f() {
        return this.f50729a.g();
    }

    public int g(byte b10, byte[] bArr, int i10) throws DataLengthException {
        l();
        return m(b10, bArr, i10);
    }

    public byte[] getMac() {
        int i10 = this.f50736h;
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f50735g, 0, bArr, 0, i10);
        return bArr;
    }

    public void h(byte b10) {
        if (!this.f50739k) {
            this.f50732d.update(b10);
            return;
        }
        throw new IllegalStateException("AAD data cannot be added after encryption/decryption processing has begun.");
    }

    public void i(byte[] bArr, int i10, int i11) {
        if (!this.f50739k) {
            this.f50732d.update(bArr, i10, i11);
            return;
        }
        throw new IllegalStateException("AAD data cannot be added after encryption/decryption processing has begun.");
    }

    public int k() {
        return this.f50729a.getBlockSize();
    }

    public void reset() {
        n(true);
    }
}
