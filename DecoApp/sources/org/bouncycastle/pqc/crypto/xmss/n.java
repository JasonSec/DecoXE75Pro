package org.bouncycastle.pqc.crypto.xmss;

import java.security.SecureRandom;
import java.text.ParseException;
import org.bouncycastle.crypto.c;
import org.bouncycastle.pqc.crypto.xmss.e0;
import org.bouncycastle.pqc.crypto.xmss.f0;
import org.bouncycastle.util.a;

public class n {

    /* renamed from: a  reason: collision with root package name */
    private final d0 f102037a;

    /* renamed from: b  reason: collision with root package name */
    private h f102038b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f102039c;

    /* renamed from: d  reason: collision with root package name */
    private e0 f102040d;

    /* renamed from: e  reason: collision with root package name */
    private f0 f102041e;

    public n(d0 d0Var, SecureRandom secureRandom) {
        if (d0Var != null) {
            this.f102037a = d0Var;
            this.f102038b = d0Var.i();
            this.f102039c = secureRandom;
            return;
        }
        throw new NullPointerException("params == null");
    }

    public e0 a() {
        return this.f102040d;
    }

    public f0 b() {
        return this.f102041e;
    }

    public void c() {
        q qVar = new q();
        qVar.a(new p(e(), this.f102039c));
        c b10 = qVar.b();
        this.f102040d = (e0) b10.a();
        this.f102041e = (f0) b10.b();
        this.f102038b.l(new byte[this.f102037a.h()], this.f102040d.l());
    }

    public int d() {
        return this.f102040d.i();
    }

    public d0 e() {
        return this.f102037a;
    }

    public e0 f() {
        return this.f102040d;
    }

    public byte[] g() {
        return this.f102040d.l();
    }

    public byte[] h() {
        return this.f102040d.m();
    }

    /* access modifiers changed from: protected */
    public h i() {
        return this.f102038b;
    }

    public void j(e0 e0Var, f0 f0Var) {
        if (!a.g(e0Var.m(), f0Var.i())) {
            throw new IllegalStateException("root of private key and public key do not match");
        } else if (a.g(e0Var.l(), f0Var.h())) {
            this.f102040d = e0Var;
            this.f102041e = f0Var;
            this.f102038b.l(new byte[this.f102037a.h()], this.f102040d.l());
        } else {
            throw new IllegalStateException("public seed of private key and public key do not match");
        }
    }

    public void k(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("privateKey == null");
        } else if (bArr2 != null) {
            e0 j10 = new e0.b(this.f102037a).n(bArr).j();
            f0 e10 = new f0.b(this.f102037a).f(bArr2).e();
            if (!a.g(j10.m(), e10.i())) {
                throw new IllegalStateException("root of private key and public key do not match");
            } else if (a.g(j10.l(), e10.h())) {
                this.f102040d = j10;
                this.f102041e = e10;
                this.f102038b.l(new byte[this.f102037a.h()], this.f102040d.l());
            } else {
                throw new IllegalStateException("public seed of private key and public key do not match");
            }
        } else {
            throw new NullPointerException("publicKey == null");
        }
    }

    /* access modifiers changed from: protected */
    public void l(int i10) {
        this.f102040d = new e0.b(this.f102037a).r(this.f102040d.o()).q(this.f102040d.n()).o(this.f102040d.l()).p(this.f102040d.m()).k(this.f102040d.h()).j();
    }

    /* access modifiers changed from: protected */
    public void m(byte[] bArr) {
        this.f102040d = new e0.b(this.f102037a).r(this.f102040d.o()).q(this.f102040d.n()).o(bArr).p(h()).k(this.f102040d.h()).j();
        this.f102041e = new f0.b(this.f102037a).h(h()).g(bArr).e();
        this.f102038b.l(new byte[this.f102037a.h()], bArr);
    }

    /* access modifiers changed from: protected */
    public void n(byte[] bArr) {
        this.f102040d = new e0.b(this.f102037a).r(this.f102040d.o()).q(this.f102040d.n()).o(g()).p(bArr).k(this.f102040d.h()).j();
        this.f102041e = new f0.b(this.f102037a).h(bArr).g(g()).e();
    }

    public byte[] o(byte[] bArr) {
        if (bArr != null) {
            i0 i0Var = new i0();
            i0Var.a(true, this.f102040d);
            byte[] b10 = i0Var.b(bArr);
            e0 e0Var = (e0) i0Var.c();
            this.f102040d = e0Var;
            j(e0Var, this.f102041e);
            return b10;
        }
        throw new NullPointerException("message == null");
    }

    public boolean p(byte[] bArr, byte[] bArr2, byte[] bArr3) throws ParseException {
        if (bArr == null) {
            throw new NullPointerException("message == null");
        } else if (bArr2 == null) {
            throw new NullPointerException("signature == null");
        } else if (bArr3 != null) {
            i0 i0Var = new i0();
            i0Var.a(false, new f0.b(e()).f(bArr3).e());
            return i0Var.d(bArr, bArr2);
        } else {
            throw new NullPointerException("publicKey == null");
        }
    }

    /* access modifiers changed from: protected */
    public m q(byte[] bArr, g gVar) {
        if (bArr.length != this.f102037a.h()) {
            throw new IllegalArgumentException("size of messageDigest needs to be equal to size of digest");
        } else if (gVar != null) {
            h hVar = this.f102038b;
            hVar.l(hVar.k(this.f102040d.o(), gVar), g());
            return this.f102038b.m(bArr, gVar);
        } else {
            throw new NullPointerException("otsHashAddress == null");
        }
    }
}
