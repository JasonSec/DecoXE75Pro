package on;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.z;
import org.bouncycastle.util.a;

public class b extends w implements g {

    /* renamed from: d  reason: collision with root package name */
    public static final int f94374d = -1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f94375e = 0;

    /* renamed from: f  reason: collision with root package name */
    public static final int f94376f = 1;

    /* renamed from: a  reason: collision with root package name */
    private o f94377a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f94378b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f94379c;

    public b(int i10, byte[] bArr) {
        this((n0) new n2(i10, new f2(bArr)));
    }

    private b(n0 n0Var) {
        if (n0Var.n() == 0) {
            this.f94378b = z.a0(n0Var, true).b0();
        } else if (n0Var.n() == 1) {
            this.f94379c = z.a0(n0Var, true).b0();
        } else {
            throw new IllegalArgumentException("unknown tag number: " + n0Var.n());
        }
    }

    public b(o oVar) {
        this.f94377a = oVar;
    }

    public static b K(Object obj) {
        if (obj == null || (obj instanceof b)) {
            return (b) obj;
        }
        if (obj instanceof f0) {
            return new b(o.K(obj));
        }
        if (obj instanceof n0) {
            return new b((n0) obj);
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static b L(n0 n0Var, boolean z10) {
        if (z10) {
            return K(n0Var.m0());
        }
        throw new IllegalArgumentException("choice item must be explicitly tagged");
    }

    public byte[] J() {
        o oVar = this.f94377a;
        if (oVar != null) {
            try {
                return oVar.getEncoded();
            } catch (IOException e10) {
                throw new IllegalStateException("can't decode certificate: " + e10);
            }
        } else {
            byte[] bArr = this.f94378b;
            return bArr != null ? a.p(bArr) : a.p(this.f94379c);
        }
    }

    public int Q() {
        if (this.f94377a != null) {
            return -1;
        }
        return this.f94378b != null ? 0 : 1;
    }

    public c0 o() {
        return this.f94378b != null ? new n2(0, new f2(this.f94378b)) : this.f94379c != null ? new n2(1, new f2(this.f94379c)) : this.f94377a.o();
    }
}
