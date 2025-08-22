package in;

import java.math.BigInteger;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.s0;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.util.b;

public class h {

    /* renamed from: k  reason: collision with root package name */
    private static final int f87836k = 1;

    /* renamed from: l  reason: collision with root package name */
    private static final int f87837l = 0;

    /* renamed from: m  reason: collision with root package name */
    private static final int f87838m = 1;

    /* renamed from: n  reason: collision with root package name */
    private static final int f87839n = 2;

    /* renamed from: o  reason: collision with root package name */
    private static final int f87840o = 3;

    /* renamed from: p  reason: collision with root package name */
    private static final int f87841p = 4;

    /* renamed from: a  reason: collision with root package name */
    private int f87842a = 1;

    /* renamed from: b  reason: collision with root package name */
    private final m f87843b;

    /* renamed from: c  reason: collision with root package name */
    private g f87844c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f87845d;

    /* renamed from: e  reason: collision with root package name */
    private j f87846e;

    /* renamed from: f  reason: collision with root package name */
    private c0 f87847f;

    /* renamed from: g  reason: collision with root package name */
    private s0 f87848g;

    /* renamed from: h  reason: collision with root package name */
    private c0 f87849h;

    /* renamed from: i  reason: collision with root package name */
    private c0 f87850i;

    /* renamed from: j  reason: collision with root package name */
    private z f87851j;

    public h(g gVar) {
        this.f87844c = gVar;
        this.f87843b = gVar.Y();
        this.f87842a = gVar.Z();
        this.f87845d = gVar.T();
        this.f87846e = gVar.W();
        this.f87848g = gVar.V();
        this.f87849h = gVar.J();
        this.f87850i = gVar.K();
    }

    public h(m mVar) {
        this.f87843b = mVar;
    }

    public g a() {
        i iVar = new i(9);
        if (this.f87842a != 1) {
            iVar.a(new t((long) this.f87842a));
        }
        iVar.a(this.f87843b);
        if (this.f87845d != null) {
            iVar.a(new t(this.f87845d));
        }
        j jVar = this.f87846e;
        if (jVar != null) {
            iVar.a(jVar);
        }
        int[] iArr = {0, 1, 2, 3, 4};
        org.bouncycastle.asn1.h[] hVarArr = {this.f87847f, this.f87848g, this.f87849h, this.f87850i, this.f87851j};
        for (int i10 = 0; i10 < 5; i10++) {
            int i11 = iArr[i10];
            org.bouncycastle.asn1.h hVar = hVarArr[i10];
            if (hVar != null) {
                iVar.a(new n2(false, i11, hVar));
            }
        }
        return g.Q(new j2(iVar));
    }

    public void b(b0 b0Var) {
        c(new c0(b0Var));
    }

    public void c(c0 c0Var) {
        this.f87849h = c0Var;
    }

    public void d(b0 b0Var) {
        e(new c0(b0Var));
    }

    public void e(c0 c0Var) {
        this.f87850i = c0Var;
    }

    public void f(z zVar) {
        if (this.f87844c == null) {
            this.f87851j = zVar;
            return;
        }
        throw new IllegalStateException("cannot change extensions in existing DVCSRequestInformation");
    }

    public void g(BigInteger bigInteger) {
        g gVar = this.f87844c;
        if (gVar != null) {
            if (gVar.T() == null) {
                this.f87845d = bigInteger;
            } else {
                byte[] byteArray = this.f87844c.T().toByteArray();
                byte[] c10 = b.c(bigInteger);
                byte[] bArr = new byte[(byteArray.length + c10.length)];
                System.arraycopy(byteArray, 0, bArr, 0, byteArray.length);
                System.arraycopy(c10, 0, bArr, byteArray.length, c10.length);
                this.f87845d = new BigInteger(bArr);
            }
        }
        this.f87845d = bigInteger;
    }

    public void h(s0 s0Var) {
        if (this.f87844c == null) {
            this.f87848g = s0Var;
            return;
        }
        throw new IllegalStateException("cannot change request policy in existing DVCSRequestInformation");
    }

    public void i(j jVar) {
        if (this.f87844c == null) {
            this.f87846e = jVar;
            return;
        }
        throw new IllegalStateException("cannot change request time in existing DVCSRequestInformation");
    }

    public void j(b0 b0Var) {
        k(new c0(b0Var));
    }

    public void k(c0 c0Var) {
        this.f87847f = c0Var;
    }

    public void l(int i10) {
        if (this.f87844c == null) {
            this.f87842a = i10;
            return;
        }
        throw new IllegalStateException("cannot change version in existing DVCSRequestInformation");
    }
}
