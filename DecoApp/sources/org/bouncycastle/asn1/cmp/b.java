package org.bouncycastle.asn1.cmp;

import java.io.IOException;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.f;
import org.bouncycastle.asn1.x509.o;

public class b extends w implements g {

    /* renamed from: a  reason: collision with root package name */
    private o f95670a;

    /* renamed from: b  reason: collision with root package name */
    private int f95671b;

    /* renamed from: c  reason: collision with root package name */
    private w f95672c;

    public b(int i10, w wVar) {
        this.f95671b = i10;
        this.f95672c = wVar;
    }

    public b(f fVar) {
        this(1, fVar);
    }

    public b(o oVar) {
        if (oVar.b0() == 3) {
            this.f95670a = oVar;
            return;
        }
        throw new IllegalArgumentException("only version 3 certificates allowed");
    }

    public static b J(Object obj) {
        if (obj == null || (obj instanceof b)) {
            return (b) obj;
        }
        if (obj instanceof byte[]) {
            try {
                obj = c0.V((byte[]) obj);
            } catch (IOException unused) {
                throw new IllegalArgumentException("Invalid encoding in CMPCertificate");
            }
        }
        if (obj instanceof f0) {
            return new b(o.K(obj));
        }
        if (obj instanceof n0) {
            n0 n0Var = (n0) obj;
            return new b(n0Var.n(), n0Var.m0());
        }
        throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public w K() {
        return this.f95672c;
    }

    public int L() {
        return this.f95671b;
    }

    public f Q() {
        return f.K(this.f95672c);
    }

    public o S() {
        return this.f95670a;
    }

    public boolean T() {
        return this.f95670a != null;
    }

    public c0 o() {
        w wVar = this.f95672c;
        return wVar != null ? new n2(true, this.f95671b, (h) wVar) : this.f95670a.o();
    }
}
