package org.bouncycastle.pqc.crypto.qtesla;

import java.security.SecureRandom;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.w1;
import zo.f;

public class h implements f {

    /* renamed from: a  reason: collision with root package name */
    private f f101668a;

    /* renamed from: b  reason: collision with root package name */
    private e f101669b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f101670c;

    public void a(boolean z10, k kVar) {
        int i10;
        if (z10) {
            if (kVar instanceof w1) {
                w1 w1Var = (w1) kVar;
                this.f101670c = w1Var.b();
                this.f101669b = (e) w1Var.a();
            } else {
                this.f101670c = n.f();
                this.f101669b = (e) kVar;
            }
            this.f101668a = null;
            i10 = this.f101669b.g();
        } else {
            this.f101669b = null;
            f fVar = (f) kVar;
            this.f101668a = fVar;
            i10 = fVar.g();
        }
        g.e(i10);
    }

    public byte[] b(byte[] bArr) {
        byte[] bArr2 = new byte[g.d(this.f101669b.g())];
        int g10 = this.f101669b.g();
        if (g10 == 5) {
            i.m(bArr2, bArr, 0, bArr.length, this.f101669b.f(), this.f101670c);
        } else if (g10 == 6) {
            j.n(bArr2, bArr, 0, bArr.length, this.f101669b.f(), this.f101670c);
        } else {
            throw new IllegalArgumentException("unknown security category: " + this.f101669b.g());
        }
        return bArr2;
    }

    public boolean d(byte[] bArr, byte[] bArr2) {
        int i10;
        int g10 = this.f101668a.g();
        if (g10 == 5) {
            i10 = i.u(bArr, bArr2, 0, bArr2.length, this.f101668a.f());
        } else if (g10 == 6) {
            i10 = j.v(bArr, bArr2, 0, bArr2.length, this.f101668a.f());
        } else {
            throw new IllegalArgumentException("unknown security category: " + this.f101668a.g());
        }
        return i10 == 0;
    }
}
