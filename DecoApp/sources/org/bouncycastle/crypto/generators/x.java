package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.crypto.params.f1;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.q;
import org.bouncycastle.crypto.r;
import org.bouncycastle.crypto.s;

public class x implements q {

    /* renamed from: a  reason: collision with root package name */
    private k f50460a;

    /* renamed from: b  reason: collision with root package name */
    private int f50461b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50462c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50463d;

    /* renamed from: e  reason: collision with root package name */
    private int f50464e;

    public x(s sVar) {
        this.f50460a = new k(sVar);
        this.f50461b = sVar.e();
    }

    private void d() throws DataLengthException {
        int i10 = this.f50464e;
        int i11 = this.f50461b;
        int i12 = (i10 / i11) + 1;
        if (i12 < 256) {
            if (i10 != 0) {
                this.f50460a.update(this.f50463d, 0, i11);
            }
            k kVar = this.f50460a;
            byte[] bArr = this.f50462c;
            kVar.update(bArr, 0, bArr.length);
            this.f50460a.update((byte) i12);
            this.f50460a.doFinal(this.f50463d, 0);
            return;
        }
        throw new DataLengthException("HKDF cannot generate more than 255 blocks of HashLen size");
    }

    private n1 e(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            this.f50460a.a(new n1(new byte[this.f50461b]));
        } else {
            this.f50460a.a(new n1(bArr));
        }
        this.f50460a.update(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[this.f50461b];
        this.f50460a.doFinal(bArr3, 0);
        return new n1(bArr3);
    }

    public void a(r rVar) {
        n1 n1Var;
        k kVar;
        if (rVar instanceof f1) {
            f1 f1Var = (f1) rVar;
            if (f1Var.e()) {
                kVar = this.f50460a;
                n1Var = new n1(f1Var.b());
            } else {
                kVar = this.f50460a;
                n1Var = e(f1Var.d(), f1Var.b());
            }
            kVar.a(n1Var);
            this.f50462c = f1Var.c();
            this.f50464e = 0;
            this.f50463d = new byte[this.f50461b];
            return;
        }
        throw new IllegalArgumentException("HKDF parameters required for HKDFBytesGenerator");
    }

    public int b(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        int i12 = this.f50464e;
        int i13 = i12 + i11;
        int i14 = this.f50461b;
        if (i13 <= i14 * 255) {
            if (i12 % i14 == 0) {
                d();
            }
            int i15 = this.f50464e;
            int i16 = this.f50461b;
            int i17 = i15 % i16;
            int min = Math.min(i16 - (i15 % i16), i11);
            System.arraycopy(this.f50463d, i17, bArr, i10, min);
            this.f50464e += min;
            int i18 = i11 - min;
            while (true) {
                i10 += min;
                if (i18 <= 0) {
                    return i11;
                }
                d();
                min = Math.min(this.f50461b, i18);
                System.arraycopy(this.f50463d, 0, bArr, i10, min);
                this.f50464e += min;
                i18 -= min;
            }
        } else {
            throw new DataLengthException("HKDF may only be used for 255 * HashLen bytes of output");
        }
    }

    public s c() {
        return this.f50460a.e();
    }
}
