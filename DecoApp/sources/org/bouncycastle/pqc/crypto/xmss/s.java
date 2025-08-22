package org.bouncycastle.pqc.crypto.xmss;

import java.security.SecureRandom;
import java.text.ParseException;
import org.bouncycastle.crypto.c;
import org.bouncycastle.pqc.crypto.xmss.x;
import org.bouncycastle.pqc.crypto.xmss.y;
import org.bouncycastle.util.a;

public final class s {

    /* renamed from: a  reason: collision with root package name */
    private w f102058a;

    /* renamed from: b  reason: collision with root package name */
    private d0 f102059b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f102060c;

    /* renamed from: d  reason: collision with root package name */
    private x f102061d;

    /* renamed from: e  reason: collision with root package name */
    private y f102062e;

    public s(w wVar, SecureRandom secureRandom) {
        if (wVar != null) {
            this.f102058a = wVar;
            this.f102059b = wVar.j();
            this.f102060c = secureRandom;
            this.f102061d = new x.b(wVar).k();
            this.f102062e = new y.b(wVar).e();
            return;
        }
        throw new NullPointerException("params == null");
    }

    private void g(x xVar, y yVar) {
        this.f102059b.i().l(new byte[this.f102058a.g()], this.f102061d.l());
        this.f102061d = xVar;
        this.f102062e = yVar;
    }

    public byte[] a() {
        return this.f102061d.r();
    }

    public byte[] b() {
        return this.f102062e.r();
    }

    public void c() {
        u uVar = new u();
        uVar.a(new t(d(), this.f102060c));
        c b10 = uVar.b();
        this.f102061d = (x) b10.a();
        y yVar = (y) b10.b();
        this.f102062e = yVar;
        g(this.f102061d, yVar);
    }

    public w d() {
        return this.f102058a;
    }

    public byte[] e() {
        return this.f102061d.l();
    }

    /* access modifiers changed from: protected */
    public d0 f() {
        return this.f102059b;
    }

    public void h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("privateKey == null");
        } else if (bArr2 != null) {
            x k10 = new x.b(this.f102058a).o(bArr).k();
            y e10 = new y.b(this.f102058a).f(bArr2).e();
            if (!a.g(k10.m(), e10.i())) {
                throw new IllegalStateException("root of private key and public key do not match");
            } else if (a.g(k10.l(), e10.h())) {
                this.f102059b.i().l(new byte[this.f102058a.g()], k10.l());
                this.f102061d = k10;
                this.f102062e = e10;
            } else {
                throw new IllegalStateException("public seed of private key and public key do not match");
            }
        } else {
            throw new NullPointerException("publicKey == null");
        }
    }

    public byte[] i(byte[] bArr) {
        if (bArr != null) {
            a0 a0Var = new a0();
            a0Var.a(true, this.f102061d);
            byte[] b10 = a0Var.b(bArr);
            x xVar = (x) a0Var.c();
            this.f102061d = xVar;
            g(xVar, this.f102062e);
            return b10;
        }
        throw new NullPointerException("message == null");
    }

    public boolean j(byte[] bArr, byte[] bArr2, byte[] bArr3) throws ParseException {
        if (bArr == null) {
            throw new NullPointerException("message == null");
        } else if (bArr2 == null) {
            throw new NullPointerException("signature == null");
        } else if (bArr3 != null) {
            a0 a0Var = new a0();
            a0Var.a(false, new y.b(d()).f(bArr3).e());
            return a0Var.d(bArr, bArr2);
        } else {
            throw new NullPointerException("publicKey == null");
        }
    }
}
