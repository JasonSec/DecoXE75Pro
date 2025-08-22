package org.bouncycastle.crypto.kems;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.j0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.params.m1;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.q;
import org.bouncycastle.crypto.w;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.b;

public class a implements w {

    /* renamed from: g  reason: collision with root package name */
    private static final BigInteger f50489g = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    private q f50490a;

    /* renamed from: b  reason: collision with root package name */
    private SecureRandom f50491b;

    /* renamed from: c  reason: collision with root package name */
    private j0 f50492c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f50493d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f50494e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f50495f;

    public a(q qVar, SecureRandom secureRandom) {
        this.f50490a = qVar;
        this.f50491b = secureRandom;
        this.f50493d = false;
        this.f50494e = false;
        this.f50495f = false;
    }

    public a(q qVar, SecureRandom secureRandom, boolean z10, boolean z11, boolean z12) {
        this.f50490a = qVar;
        this.f50491b = secureRandom;
        this.f50493d = z10;
        if (z10) {
            this.f50494e = false;
        } else {
            this.f50494e = z11;
        }
        this.f50495f = z12;
    }

    public void a(k kVar) throws IllegalArgumentException {
        if (kVar instanceof j0) {
            this.f50492c = (j0) kVar;
            return;
        }
        throw new IllegalArgumentException("EC key required");
    }

    public k b(byte[] bArr, int i10, int i11) throws IllegalArgumentException {
        j0 j0Var = this.f50492c;
        if (j0Var instanceof m0) {
            m0 m0Var = (m0) j0Var;
            g0 f10 = m0Var.f();
            e a10 = f10.a();
            BigInteger e10 = f10.e();
            BigInteger c10 = f10.c();
            BigInteger g10 = b.g(f50489g, e10, this.f50491b);
            i[] iVarArr = {d().a(f10.b(), g10), m0Var.g().z(this.f50494e ? g10.multiply(c10).mod(e10) : g10)};
            a10.C(iVarArr);
            i iVar = iVarArr[0];
            i iVar2 = iVarArr[1];
            byte[] l10 = iVar.l(false);
            System.arraycopy(l10, 0, bArr, i10, l10.length);
            return f(i11, l10, iVar2.f().e());
        }
        throw new IllegalArgumentException("Public key required for encryption");
    }

    public k c(byte[] bArr, int i10, int i11, int i12) throws IllegalArgumentException {
        j0 j0Var = this.f50492c;
        if (j0Var instanceof l0) {
            l0 l0Var = (l0) j0Var;
            g0 f10 = l0Var.f();
            e a10 = f10.a();
            BigInteger e10 = f10.e();
            BigInteger c10 = f10.c();
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            i k10 = a10.k(bArr2);
            if (this.f50493d || this.f50494e) {
                k10 = k10.z(c10);
            }
            BigInteger g10 = l0Var.g();
            if (this.f50493d) {
                g10 = g10.multiply(f10.d()).mod(e10);
            }
            return f(i12, bArr2, k10.z(g10).B().f().e());
        }
        throw new IllegalArgumentException("Private key required for encryption");
    }

    /* access modifiers changed from: protected */
    public h d() {
        return new org.bouncycastle.math.ec.k();
    }

    public k e(byte[] bArr, int i10) {
        return c(bArr, 0, bArr.length, i10);
    }

    /* access modifiers changed from: protected */
    public n1 f(int i10, byte[] bArr, byte[] bArr2) {
        if (!this.f50495f) {
            byte[] B = org.bouncycastle.util.a.B(bArr, bArr2);
            org.bouncycastle.util.a.d0(bArr2, (byte) 0);
            bArr2 = B;
        }
        try {
            this.f50490a.a(new m1(bArr2, (byte[]) null));
            byte[] bArr3 = new byte[i10];
            this.f50490a.b(bArr3, 0, i10);
            return new n1(bArr3);
        } finally {
            org.bouncycastle.util.a.d0(bArr2, (byte) 0);
        }
    }

    public k g(byte[] bArr, int i10) {
        return b(bArr, 0, i10);
    }
}
