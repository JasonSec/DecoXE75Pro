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

public class n extends w {

    /* renamed from: a  reason: collision with root package name */
    private final int f104559a;

    /* renamed from: b  reason: collision with root package name */
    private final long f104560b;

    /* renamed from: c  reason: collision with root package name */
    private final long f104561c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f104562d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f104563e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f104564f;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f104565g;

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f104566h;

    public n(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f104559a = 0;
        this.f104560b = j10;
        this.f104562d = a.p(bArr);
        this.f104563e = a.p(bArr2);
        this.f104564f = a.p(bArr3);
        this.f104565g = a.p(bArr4);
        this.f104566h = a.p(bArr5);
        this.f104561c = -1;
    }

    public n(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, long j11) {
        this.f104559a = 1;
        this.f104560b = j10;
        this.f104562d = a.p(bArr);
        this.f104563e = a.p(bArr2);
        this.f104564f = a.p(bArr3);
        this.f104565g = a.p(bArr4);
        this.f104566h = a.p(bArr5);
        this.f104561c = j11;
    }

    private n(f0 f0Var) {
        long j10;
        t Z = t.Z(f0Var.c0(0));
        if (Z.d0(0) || Z.d0(1)) {
            this.f104559a = Z.i0();
            if (f0Var.size() == 2 || f0Var.size() == 3) {
                f0 a02 = f0.a0(f0Var.c0(1));
                this.f104560b = t.Z(a02.c0(0)).l0();
                this.f104562d = a.p(z.Z(a02.c0(1)).b0());
                this.f104563e = a.p(z.Z(a02.c0(2)).b0());
                this.f104564f = a.p(z.Z(a02.c0(3)).b0());
                this.f104565g = a.p(z.Z(a02.c0(4)).b0());
                if (a02.size() == 6) {
                    n0 k02 = n0.k0(a02.c0(5));
                    if (k02.n() == 0) {
                        j10 = t.a0(k02, false).l0();
                    } else {
                        throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
                    }
                } else if (a02.size() == 5) {
                    j10 = -1;
                } else {
                    throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
                }
                this.f104561c = j10;
                if (f0Var.size() == 3) {
                    this.f104566h = a.p(z.a0(n0.k0(f0Var.c0(2)), true).b0());
                } else {
                    this.f104566h = null;
                }
            } else {
                throw new IllegalArgumentException("key sequence wrong size");
            }
        } else {
            throw new IllegalArgumentException("unknown version of sequence");
        }
    }

    public static n L(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(f0.a0(obj));
        }
        return null;
    }

    public byte[] J() {
        return a.p(this.f104566h);
    }

    public long K() {
        return this.f104560b;
    }

    public long Q() {
        return this.f104561c;
    }

    public byte[] S() {
        return a.p(this.f104564f);
    }

    public byte[] T() {
        return a.p(this.f104565g);
    }

    public byte[] V() {
        return a.p(this.f104563e);
    }

    public byte[] W() {
        return a.p(this.f104562d);
    }

    public int X() {
        return this.f104559a;
    }

    public c0 o() {
        i iVar = new i();
        iVar.a(this.f104561c >= 0 ? new t(1) : new t(0));
        i iVar2 = new i();
        iVar2.a(new t(this.f104560b));
        iVar2.a(new f2(this.f104562d));
        iVar2.a(new f2(this.f104563e));
        iVar2.a(new f2(this.f104564f));
        iVar2.a(new f2(this.f104565g));
        if (this.f104561c >= 0) {
            iVar2.a(new n2(false, 0, (h) new t(this.f104561c)));
        }
        iVar.a(new j2(iVar2));
        iVar.a(new n2(true, 0, (h) new f2(this.f104566h)));
        return new j2(iVar);
    }
}
