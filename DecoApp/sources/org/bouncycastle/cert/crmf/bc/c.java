package org.bouncycastle.cert.crmf.bc;

import java.security.SecureRandom;
import org.bouncycastle.cert.crmf.g;
import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.generators.d0;
import org.bouncycastle.crypto.params.o1;
import org.bouncycastle.crypto.s;

public class c implements g {

    /* renamed from: a  reason: collision with root package name */
    private int f97836a;

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f97837b;

    /* renamed from: c  reason: collision with root package name */
    private s f97838c;

    public c(int i10) {
        this(i10, (SecureRandom) null);
    }

    public c(int i10, SecureRandom secureRandom) {
        this.f97838c = new c0();
        this.f97836a = i10;
        this.f97837b = secureRandom;
    }

    public byte[] a(byte[] bArr) {
        int i10 = this.f97836a;
        byte[] bArr2 = new byte[i10];
        int e10 = this.f97838c.e();
        byte[] bArr3 = new byte[e10];
        int e11 = this.f97836a - this.f97838c.e();
        byte[] bArr4 = new byte[e11];
        if (this.f97837b == null) {
            this.f97837b = new SecureRandom();
        }
        this.f97837b.nextBytes(bArr3);
        d0 d0Var = new d0(this.f97838c);
        d0Var.a(new o1(bArr3));
        d0Var.b(bArr4, 0, e11);
        System.arraycopy(bArr3, 0, bArr2, 0, e10);
        System.arraycopy(bArr, 0, bArr2, e10, bArr.length);
        int length = bArr.length + e10;
        while (true) {
            length++;
            if (length == i10) {
                break;
            }
            bArr2[length] = (byte) (this.f97837b.nextInt(255) + 1);
        }
        for (int i11 = 0; i11 != e11; i11++) {
            int i12 = i11 + e10;
            bArr2[i12] = (byte) (bArr2[i12] ^ bArr4[i11]);
        }
        return bArr2;
    }

    public byte[] b(byte[] bArr) {
        int e10 = this.f97838c.e();
        byte[] bArr2 = new byte[e10];
        int e11 = this.f97836a - this.f97838c.e();
        byte[] bArr3 = new byte[e11];
        System.arraycopy(bArr, 0, bArr2, 0, e10);
        d0 d0Var = new d0(this.f97838c);
        d0Var.a(new o1(bArr2));
        d0Var.b(bArr3, 0, e11);
        for (int i10 = 0; i10 != e11; i10++) {
            int i11 = i10 + e10;
            bArr[i11] = (byte) (bArr[i11] ^ bArr3[i10]);
        }
        int length = bArr.length - 1;
        while (true) {
            if (length == e10) {
                length = 0;
                break;
            } else if (bArr[length] == 0) {
                break;
            } else {
                length--;
            }
        }
        if (length != 0) {
            int i12 = length - e10;
            byte[] bArr4 = new byte[i12];
            System.arraycopy(bArr, e10, bArr4, 0, i12);
            return bArr4;
        }
        throw new IllegalStateException("bad padding in encoding");
    }
}
