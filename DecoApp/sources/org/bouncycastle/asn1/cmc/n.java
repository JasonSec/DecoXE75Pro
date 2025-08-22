package org.bouncycastle.asn1.cmc;

import java.io.IOException;
import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;

public class n extends w {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final t f95610d = new t(0);

    /* renamed from: a  reason: collision with root package name */
    private final b f95611a;

    /* renamed from: b  reason: collision with root package name */
    private final org.bouncycastle.asn1.x509.b f95612b;

    /* renamed from: c  reason: collision with root package name */
    private final d f95613c;

    private class b extends w {

        /* renamed from: a  reason: collision with root package name */
        private final t f95614a;

        /* renamed from: b  reason: collision with root package name */
        private final org.bouncycastle.asn1.x500.d f95615b;

        /* renamed from: c  reason: collision with root package name */
        private final f0 f95616c;

        /* renamed from: d  reason: collision with root package name */
        private final h0 f95617d;

        private b(f0 f0Var) {
            if (f0Var.size() == 4) {
                this.f95614a = t.Z(f0Var.c0(0));
                this.f95615b = org.bouncycastle.asn1.x500.d.L(f0Var.c0(1));
                f0 a02 = f0.a0(f0Var.c0(2));
                this.f95616c = a02;
                if (a02.size() == 2) {
                    n0 n0Var = (n0) f0Var.c0(3);
                    if (n0Var.n() == 0) {
                        this.f95617d = h0.a0(n0Var, false);
                        return;
                    }
                    throw new IllegalArgumentException("incorrect tag number on attributes for CertificationRequestInfo");
                }
                throw new IllegalArgumentException("incorrect subjectPublicKeyInfo size for CertificationRequestInfo");
            }
            throw new IllegalArgumentException("incorrect sequence size for CertificationRequestInfo");
        }

        private b(org.bouncycastle.asn1.x500.d dVar, org.bouncycastle.asn1.x509.b bVar, d dVar2, h0 h0Var) {
            this.f95614a = n.f95610d;
            this.f95615b = dVar;
            this.f95616c = new j2(new h[]{bVar, dVar2});
            this.f95617d = h0Var;
        }

        /* access modifiers changed from: private */
        public h0 S() {
            return this.f95617d;
        }

        /* access modifiers changed from: private */
        public org.bouncycastle.asn1.x500.d T() {
            return this.f95615b;
        }

        /* access modifiers changed from: private */
        public f0 V() {
            return this.f95616c;
        }

        /* access modifiers changed from: private */
        public t W() {
            return this.f95614a;
        }

        public c0 o() {
            i iVar = new i(4);
            iVar.a(this.f95614a);
            iVar.a(this.f95615b);
            iVar.a(this.f95616c);
            iVar.a(new n2(false, 0, (h) this.f95617d));
            return new j2(iVar);
        }
    }

    private n(f0 f0Var) {
        if (f0Var.size() == 3) {
            this.f95611a = new b(f0.a0(f0Var.c0(0)));
            this.f95612b = org.bouncycastle.asn1.x509.b.K(f0Var.c0(1));
            this.f95613c = u1.j0(f0Var.c0(2));
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public n(org.bouncycastle.asn1.x500.d dVar, org.bouncycastle.asn1.x509.b bVar, d dVar2, h0 h0Var, org.bouncycastle.asn1.x509.b bVar2, d dVar3) {
        this.f95611a = new b(dVar, bVar, dVar2, h0Var);
        this.f95612b = bVar2;
        this.f95613c = dVar3;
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

    public h0 K() {
        return this.f95611a.S();
    }

    public d Q() {
        return this.f95613c;
    }

    public org.bouncycastle.asn1.x509.b S() {
        return this.f95612b;
    }

    public org.bouncycastle.asn1.x500.d T() {
        return this.f95611a.T();
    }

    public d V() {
        return u1.j0(this.f95611a.V().c0(1));
    }

    public org.bouncycastle.asn1.x509.b W() {
        return org.bouncycastle.asn1.x509.b.K(this.f95611a.V().c0(0));
    }

    public BigInteger X() {
        return this.f95611a.W().c0();
    }

    public c0 Y() throws IOException {
        return c0.V(V().d0());
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f95611a);
        iVar.a(this.f95612b);
        iVar.a(this.f95613c);
        return new j2(iVar);
    }
}
