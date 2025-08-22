package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.digests.k0;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.j0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.params.u1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.b;
import org.bouncycastle.util.encoders.h;

public class y implements e0, d {

    /* renamed from: g  reason: collision with root package name */
    private final c f67679g;

    /* renamed from: h  reason: collision with root package name */
    private final s f67680h;

    /* renamed from: i  reason: collision with root package name */
    private final b f67681i;

    /* renamed from: j  reason: collision with root package name */
    private g0 f67682j;

    /* renamed from: k  reason: collision with root package name */
    private i f67683k;

    /* renamed from: l  reason: collision with root package name */
    private j0 f67684l;

    /* renamed from: m  reason: collision with root package name */
    private byte[] f67685m;

    public y() {
        this(z.f67686a, new k0());
    }

    public y(s sVar) {
        this(z.f67686a, sVar);
    }

    public y(b bVar) {
        this.f67679g = new x();
        this.f67681i = bVar;
        this.f67680h = new k0();
    }

    public y(b bVar, s sVar) {
        this.f67679g = new x();
        this.f67681i = bVar;
        this.f67680h = sVar;
    }

    private void g(s sVar, f fVar) {
        byte[] e10 = fVar.e();
        sVar.update(e10, 0, e10.length);
    }

    private void h(s sVar, byte[] bArr) {
        int length = bArr.length * 8;
        sVar.update((byte) ((length >> 8) & 255));
        sVar.update((byte) (length & 255));
        sVar.update(bArr, 0, bArr.length);
    }

    private byte[] k() {
        byte[] bArr = new byte[this.f67680h.e()];
        this.f67680h.doFinal(bArr, 0);
        reset();
        return bArr;
    }

    private byte[] l(byte[] bArr) {
        this.f67680h.reset();
        h(this.f67680h, bArr);
        g(this.f67680h, this.f67682j.a().o());
        g(this.f67680h, this.f67682j.a().q());
        g(this.f67680h, this.f67682j.b().f());
        g(this.f67680h, this.f67682j.b().g());
        g(this.f67680h, this.f67683k.f());
        g(this.f67680h, this.f67683k.g());
        byte[] bArr2 = new byte[this.f67680h.e()];
        this.f67680h.doFinal(bArr2, 0);
        return bArr2;
    }

    private boolean m(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger e10 = this.f67682j.e();
        BigInteger bigInteger3 = d.f100195b;
        if (bigInteger.compareTo(bigInteger3) < 0 || bigInteger.compareTo(e10) >= 0 || bigInteger2.compareTo(bigInteger3) < 0 || bigInteger2.compareTo(e10) >= 0) {
            return false;
        }
        BigInteger i10 = i(e10, k());
        BigInteger mod = bigInteger.add(bigInteger2).mod(e10);
        if (mod.equals(d.f100194a)) {
            return false;
        }
        i B = c.v(this.f67682j.b(), bigInteger2, ((m0) this.f67684l).g(), mod).B();
        if (B.v()) {
            return false;
        }
        return i10.add(B.f().v()).mod(e10).equals(bigInteger);
    }

    public void a(boolean z10, k kVar) {
        byte[] bArr;
        i iVar;
        if (kVar instanceof u1) {
            u1 u1Var = (u1) kVar;
            k b10 = u1Var.b();
            byte[] a10 = u1Var.a();
            if (a10.length < 8192) {
                k kVar2 = b10;
                bArr = a10;
                kVar = kVar2;
            } else {
                throw new IllegalArgumentException("SM2 user ID must be less than 2^16 bits long");
            }
        } else {
            bArr = h.d("31323334353637383132333435363738");
        }
        if (z10) {
            if (kVar instanceof w1) {
                w1 w1Var = (w1) kVar;
                j0 j0Var = (j0) w1Var.a();
                this.f67684l = j0Var;
                g0 f10 = j0Var.f();
                this.f67682j = f10;
                this.f67679g.a(f10.e(), w1Var.b());
            } else {
                j0 j0Var2 = (j0) kVar;
                this.f67684l = j0Var2;
                g0 f11 = j0Var2.f();
                this.f67682j = f11;
                this.f67679g.a(f11.e(), n.f());
            }
            iVar = j().a(this.f67682j.b(), ((l0) this.f67684l).g()).B();
        } else {
            j0 j0Var3 = (j0) kVar;
            this.f67684l = j0Var3;
            this.f67682j = j0Var3.f();
            iVar = ((m0) this.f67684l).g();
        }
        this.f67683k = iVar;
        byte[] l10 = l(bArr);
        this.f67685m = l10;
        this.f67680h.update(l10, 0, l10.length);
    }

    public boolean b(byte[] bArr) {
        try {
            BigInteger[] a10 = this.f67681i.a(this.f67682j.e(), bArr);
            return m(a10[0], a10[1]);
        } catch (Exception unused) {
            return false;
        }
    }

    public byte[] c() throws CryptoException {
        byte[] k10 = k();
        BigInteger e10 = this.f67682j.e();
        BigInteger i10 = i(e10, k10);
        BigInteger g10 = ((l0) this.f67684l).g();
        org.bouncycastle.math.ec.h j10 = j();
        while (true) {
            BigInteger b10 = this.f67679g.b();
            BigInteger mod = i10.add(j10.a(this.f67682j.b(), b10).B().f().v()).mod(e10);
            BigInteger bigInteger = d.f100194a;
            if (!mod.equals(bigInteger) && !mod.add(b10).equals(e10)) {
                BigInteger mod2 = b.n(e10, g10.add(d.f100195b)).multiply(b10.subtract(mod.multiply(g10)).mod(e10)).mod(e10);
                if (!mod2.equals(bigInteger)) {
                    try {
                        return this.f67681i.b(this.f67682j.e(), mod, mod2);
                    } catch (Exception e11) {
                        throw new CryptoException("unable to encode signature: " + e11.getMessage(), e11);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public BigInteger i(BigInteger bigInteger, byte[] bArr) {
        return new BigInteger(1, bArr);
    }

    /* access modifiers changed from: protected */
    public org.bouncycastle.math.ec.h j() {
        return new org.bouncycastle.math.ec.k();
    }

    public void reset() {
        this.f67680h.reset();
        byte[] bArr = this.f67685m;
        if (bArr != null) {
            this.f67680h.update(bArr, 0, bArr.length);
        }
    }

    public void update(byte b10) {
        this.f67680h.update(b10);
    }

    public void update(byte[] bArr, int i10, int i11) {
        this.f67680h.update(bArr, i10, i11);
    }
}
