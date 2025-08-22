package yo;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class p extends w {

    /* renamed from: a  reason: collision with root package name */
    private final int f104569a;

    /* renamed from: b  reason: collision with root package name */
    private final int f104570b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f104571c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f104572d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f104573e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f104574f;

    /* renamed from: g  reason: collision with root package name */
    private final int f104575g;

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f104576h;

    public p(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f104569a = 0;
        this.f104570b = i10;
        this.f104571c = a.p(bArr);
        this.f104572d = a.p(bArr2);
        this.f104573e = a.p(bArr3);
        this.f104574f = a.p(bArr4);
        this.f104576h = a.p(bArr5);
        this.f104575g = -1;
    }

    public p(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i11) {
        this.f104569a = 1;
        this.f104570b = i10;
        this.f104571c = a.p(bArr);
        this.f104572d = a.p(bArr2);
        this.f104573e = a.p(bArr3);
        this.f104574f = a.p(bArr4);
        this.f104576h = a.p(bArr5);
        this.f104575g = i11;
    }

    private p(f0 f0Var) {
        int i10;
        t Z = t.Z(f0Var.c0(0));
        if (Z.d0(0) || Z.d0(1)) {
            this.f104569a = Z.i0();
            if (f0Var.size() == 2 || f0Var.size() == 3) {
                f0 a02 = f0.a0(f0Var.c0(1));
                this.f104570b = t.Z(a02.c0(0)).i0();
                this.f104571c = a.p(z.Z(a02.c0(1)).b0());
                this.f104572d = a.p(z.Z(a02.c0(2)).b0());
                this.f104573e = a.p(z.Z(a02.c0(3)).b0());
                this.f104574f = a.p(z.Z(a02.c0(4)).b0());
                if (a02.size() == 6) {
                    n0 k02 = n0.k0(a02.c0(5));
                    if (k02.n() == 0) {
                        i10 = t.a0(k02, false).i0();
                    } else {
                        throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
                    }
                } else if (a02.size() == 5) {
                    i10 = -1;
                } else {
                    throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
                }
                this.f104575g = i10;
                if (f0Var.size() == 3) {
                    this.f104576h = a.p(z.a0(n0.k0(f0Var.c0(2)), true).b0());
                } else {
                    this.f104576h = null;
                }
            } else {
                throw new IllegalArgumentException("key sequence wrong size");
            }
        } else {
            throw new IllegalArgumentException("unknown version of sequence");
        }
    }

    public static p L(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(f0.a0(obj));
        }
        return null;
    }

    public byte[] J() {
        return a.p(this.f104576h);
    }

    public int K() {
        return this.f104570b;
    }

    public int Q() {
        return this.f104575g;
    }

    public byte[] S() {
        return a.p(this.f104573e);
    }

    public byte[] T() {
        return a.p(this.f104574f);
    }

    public byte[] V() {
        return a.p(this.f104572d);
    }

    public byte[] W() {
        return a.p(this.f104571c);
    }

    public int X() {
        return this.f104569a;
    }

    public c0 o() {
        i iVar = new i();
        iVar.a(this.f104575g >= 0 ? new t(1) : new t(0));
        i iVar2 = new i();
        iVar2.a(new t((long) this.f104570b));
        iVar2.a(new f2(this.f104571c));
        iVar2.a(new f2(this.f104572d));
        iVar2.a(new f2(this.f104573e));
        iVar2.a(new f2(this.f104574f));
        if (this.f104575g >= 0) {
            iVar2.a(new n2(false, 0, (h) new t((long) this.f104575g)));
        }
        iVar.a(new j2(iVar2));
        iVar.a(new n2(true, 0, (h) new f2(this.f104576h)));
        return new j2(iVar);
    }
}
