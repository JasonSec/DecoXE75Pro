package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.params.z1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.b;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private final s f34067a;

    /* renamed from: b  reason: collision with root package name */
    private l0 f34068b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f34069c;

    public j(s sVar) {
        this.f34067a = sVar;
    }

    private byte[] b(i iVar) {
        BigInteger v10 = iVar.f().v();
        BigInteger v11 = iVar.g().v();
        int i10 = v10.toByteArray().length > 33 ? 64 : 32;
        int i11 = i10 * 2;
        byte[] bArr = new byte[i11];
        byte[] b10 = b.b(i10, v10);
        byte[] b11 = b.b(i10, v11);
        for (int i12 = 0; i12 != i10; i12++) {
            bArr[i12] = b10[(i10 - i12) - 1];
        }
        for (int i13 = 0; i13 != i10; i13++) {
            bArr[i10 + i13] = b11[(i10 - i13) - 1];
        }
        this.f34067a.update(bArr, 0, i11);
        byte[] bArr2 = new byte[this.f34067a.e()];
        this.f34067a.doFinal(bArr2, 0);
        return bArr2;
    }

    private static BigInteger e(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr2[i10] = bArr[(bArr.length - i10) - 1];
        }
        return new BigInteger(1, bArr2);
    }

    public byte[] a(k kVar) {
        m0 m0Var = (m0) kVar;
        g0 f10 = this.f34068b.f();
        if (f10.equals(m0Var.f())) {
            BigInteger mod = f10.c().multiply(this.f34069c).multiply(this.f34068b.g()).mod(f10.e());
            i a10 = c.a(f10.a(), m0Var.g());
            if (!a10.v()) {
                i B = a10.z(mod).B();
                if (!B.v()) {
                    return b(B);
                }
                throw new IllegalStateException("Infinity is not a valid agreement value for ECVKO");
            }
            throw new IllegalStateException("Infinity is not a valid public key for ECDHC");
        }
        throw new IllegalStateException("ECVKO public key has wrong domain parameters");
    }

    public int c() {
        return (this.f34068b.f().a().v() + 7) / 8;
    }

    public void d(k kVar) {
        z1 z1Var = (z1) kVar;
        this.f34068b = (l0) z1Var.a();
        this.f34069c = e(z1Var.b());
    }
}
