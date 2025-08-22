package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.g0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i0;
import org.bouncycastle.asn1.o0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.z;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private g0 f95876a;

    /* renamed from: b  reason: collision with root package name */
    private t f95877b;

    /* renamed from: c  reason: collision with root package name */
    private h f95878c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f95879d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f95880e;

    public e(g0 g0Var) throws IOException {
        this.f95876a = g0Var;
        t Z = t.Z(g0Var.readObject());
        this.f95877b = Z;
        if (!Z.d0(0)) {
            throw new ASN1ParsingException("AuthEnvelopedData version number must be 0");
        }
    }

    public i0 a() throws IOException {
        if (this.f95878c == null) {
            this.f95878c = this.f95876a.readObject();
        }
        h hVar = this.f95878c;
        if (hVar instanceof o0) {
            this.f95878c = null;
            return (i0) v0.p((o0) hVar, 1, false, 17);
        } else if (this.f95880e) {
            return null;
        } else {
            throw new ASN1ParsingException("authAttrs must be present with non-data content");
        }
    }

    public r b() throws IOException {
        if (this.f95878c == null) {
            this.f95878c = this.f95876a.readObject();
        }
        h hVar = this.f95878c;
        if (hVar == null) {
            return null;
        }
        this.f95878c = null;
        r rVar = new r((g0) hVar);
        this.f95880e = k.f95921t4.T(rVar.b());
        return rVar;
    }

    public z c() throws IOException {
        if (this.f95878c == null) {
            this.f95878c = this.f95876a.readObject();
        }
        h hVar = this.f95878c;
        this.f95878c = null;
        return z.Z(hVar.o());
    }

    public g0 d() throws IOException {
        this.f95879d = true;
        if (this.f95878c == null) {
            this.f95878c = this.f95876a.readObject();
        }
        h hVar = this.f95878c;
        if (hVar instanceof o0) {
            o0 o0Var = (o0) hVar;
            if (o0Var.v(0)) {
                this.f95878c = null;
                return g0.L(((g0) o0Var.m(false, 16)).k());
            }
        }
        return null;
    }

    public i0 e() throws IOException {
        if (!this.f95879d) {
            d();
        }
        if (this.f95878c == null) {
            this.f95878c = this.f95876a.readObject();
        }
        i0 i0Var = (i0) this.f95878c;
        this.f95878c = null;
        return i0Var;
    }

    public i0 f() throws IOException {
        if (this.f95878c == null) {
            this.f95878c = this.f95876a.readObject();
        }
        h hVar = this.f95878c;
        if (hVar == null) {
            return null;
        }
        this.f95878c = null;
        return (i0) v0.p((o0) hVar, 2, false, 17);
    }

    public t g() {
        return this.f95877b;
    }
}
