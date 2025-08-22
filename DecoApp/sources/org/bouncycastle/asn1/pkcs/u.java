package org.bouncycastle.asn1.pkcs;

import java.io.IOException;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;

public class u extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f96872a;

    /* renamed from: b  reason: collision with root package name */
    private b f96873b;

    /* renamed from: c  reason: collision with root package name */
    private z f96874c;

    /* renamed from: d  reason: collision with root package name */
    private h0 f96875d;

    /* renamed from: e  reason: collision with root package name */
    private d f96876e;

    private u(f0 f0Var) {
        Enumeration d02 = f0Var.d0();
        t Z = t.Z(d02.nextElement());
        this.f96872a = Z;
        int W = W(Z);
        this.f96873b = b.K(d02.nextElement());
        this.f96874c = z.Z(d02.nextElement());
        int i10 = -1;
        while (d02.hasMoreElements()) {
            n0 n0Var = (n0) d02.nextElement();
            int n10 = n0Var.n();
            if (n10 > i10) {
                if (n10 == 0) {
                    this.f96875d = h0.a0(n0Var, false);
                } else if (n10 != 1) {
                    throw new IllegalArgumentException("unknown optional field in private key info");
                } else if (W >= 1) {
                    this.f96876e = u1.k0(n0Var, false);
                } else {
                    throw new IllegalArgumentException("'publicKey' requires version v2(1) or later");
                }
                i10 = n10;
            } else {
                throw new IllegalArgumentException("invalid optional field in private key info");
            }
        }
    }

    public u(b bVar, h hVar) throws IOException {
        this(bVar, hVar, (h0) null, (byte[]) null);
    }

    public u(b bVar, h hVar, h0 h0Var) throws IOException {
        this(bVar, hVar, h0Var, (byte[]) null);
    }

    public u(b bVar, h hVar, h0 h0Var, byte[] bArr) throws IOException {
        this.f96872a = new t(bArr != null ? org.bouncycastle.util.b.f102379b : org.bouncycastle.util.b.f102378a);
        this.f96873b = bVar;
        this.f96874c = new f2(hVar);
        this.f96875d = h0Var;
        this.f96876e = bArr == null ? null : new u1(bArr);
    }

    public static u K(Object obj) {
        if (obj instanceof u) {
            return (u) obj;
        }
        if (obj != null) {
            return new u(f0.a0(obj));
        }
        return null;
    }

    public static u L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    private static int W(t tVar) {
        int i02 = tVar.i0();
        if (i02 >= 0 && i02 <= 1) {
            return i02;
        }
        throw new IllegalArgumentException("invalid version for private key info");
    }

    public h0 J() {
        return this.f96875d;
    }

    public z Q() {
        return new f2(this.f96874c.b0());
    }

    public b S() {
        return this.f96873b;
    }

    public d T() {
        return this.f96876e;
    }

    public t V() {
        return this.f96872a;
    }

    public boolean X() {
        return this.f96876e != null;
    }

    public h Y() throws IOException {
        return c0.V(this.f96874c.b0());
    }

    public h Z() throws IOException {
        d dVar = this.f96876e;
        if (dVar == null) {
            return null;
        }
        return c0.V(dVar.d0());
    }

    public c0 o() {
        i iVar = new i(5);
        iVar.a(this.f96872a);
        iVar.a(this.f96873b);
        iVar.a(this.f96874c);
        h0 h0Var = this.f96875d;
        if (h0Var != null) {
            iVar.a(new n2(false, 0, (h) h0Var));
        }
        d dVar = this.f96876e;
        if (dVar != null) {
            iVar.a(new n2(false, 1, (h) dVar));
        }
        return new j2(iVar);
    }
}
