package org.bouncycastle.pqc.crypto.mceliece;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.pqc.math.linearalgebra.g;
import org.bouncycastle.pqc.math.linearalgebra.h;
import org.bouncycastle.pqc.math.linearalgebra.s;
import org.bouncycastle.pqc.math.linearalgebra.x;
import org.bouncycastle.pqc.math.linearalgebra.y;
import zo.e;

public class i implements e {

    /* renamed from: i  reason: collision with root package name */
    public static final String f101551i = "1.3.6.1.4.1.8301.3.1.3.4.1";

    /* renamed from: a  reason: collision with root package name */
    private SecureRandom f101552a;

    /* renamed from: b  reason: collision with root package name */
    private int f101553b;

    /* renamed from: c  reason: collision with root package name */
    private int f101554c;

    /* renamed from: d  reason: collision with root package name */
    private int f101555d;

    /* renamed from: e  reason: collision with root package name */
    public int f101556e;

    /* renamed from: f  reason: collision with root package name */
    public int f101557f;

    /* renamed from: g  reason: collision with root package name */
    private m f101558g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f101559h;

    private byte[] d(g gVar) throws InvalidCipherTextException {
        byte[] b10 = gVar.b();
        int length = b10.length - 1;
        while (length >= 0 && b10[length] == 0) {
            length--;
        }
        if (length < 0 || b10[length] != 1) {
            throw new InvalidCipherTextException("Bad Padding: invalid ciphertext");
        }
        byte[] bArr = new byte[length];
        System.arraycopy(b10, 0, bArr, 0, length);
        return bArr;
    }

    private g e(byte[] bArr) {
        byte[] bArr2 = new byte[(this.f101556e + ((this.f101554c & 7) != 0 ? 1 : 0))];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        bArr2[bArr.length] = 1;
        return g.f(this.f101554c, bArr2);
    }

    private void g(q qVar) {
        this.f101553b = qVar.k();
        int j10 = qVar.j();
        this.f101554c = j10;
        this.f101556e = j10 >> 3;
        this.f101557f = this.f101553b >> 3;
    }

    private void h(r rVar) {
        this.f101553b = rVar.i();
        this.f101554c = rVar.h();
        this.f101555d = rVar.j();
        this.f101557f = this.f101553b >> 3;
        this.f101556e = this.f101554c >> 3;
    }

    public void a(boolean z10, k kVar) {
        this.f101559h = z10;
        if (!z10) {
            q qVar = (q) kVar;
            this.f101558g = qVar;
            g(qVar);
        } else if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f101552a = w1Var.b();
            r rVar = (r) w1Var.a();
            this.f101558g = rVar;
            h(rVar);
        } else {
            this.f101552a = n.f();
            r rVar2 = (r) kVar;
            this.f101558g = rVar2;
            h(rVar2);
        }
    }

    public byte[] b(byte[] bArr) {
        if (this.f101559h) {
            g e10 = e(bArr);
            return ((g) ((r) this.f101558g).g().f(e10).a(new g(this.f101553b, this.f101555d, this.f101552a))).b();
        }
        throw new IllegalStateException("cipher initialised for decryption");
    }

    public byte[] c(byte[] bArr) throws InvalidCipherTextException {
        if (!this.f101559h) {
            g f10 = g.f(this.f101553b, bArr);
            q qVar = (q) this.f101558g;
            h g10 = qVar.g();
            y h10 = qVar.h();
            org.bouncycastle.pqc.math.linearalgebra.e o10 = qVar.o();
            x l10 = qVar.l();
            x m10 = qVar.m();
            org.bouncycastle.pqc.math.linearalgebra.e i10 = qVar.i();
            y[] n10 = qVar.n();
            x e10 = l10.e(m10);
            g gVar = (g) f10.e(e10.a());
            g c10 = s.c((g) i10.i(gVar), g10, h10, n10);
            g gVar2 = (g) c10.e(e10);
            return d((g) o10.f(((g) ((g) gVar.a(c10)).e(l10)).h(this.f101554c)));
        }
        throw new IllegalStateException("cipher initialised for decryption");
    }

    public int f(m mVar) {
        if (mVar instanceof r) {
            return ((r) mVar).i();
        }
        if (mVar instanceof q) {
            return ((q) mVar).k();
        }
        throw new IllegalArgumentException("unsupported type");
    }
}
