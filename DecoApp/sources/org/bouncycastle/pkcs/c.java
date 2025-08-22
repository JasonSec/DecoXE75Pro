package org.bouncycastle.pkcs;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.pkcs.a;
import org.bouncycastle.asn1.pkcs.e;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.operator.f;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private c1 f101189a;

    /* renamed from: b  reason: collision with root package name */
    private d f101190b;

    /* renamed from: c  reason: collision with root package name */
    private List f101191c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private boolean f101192d = false;

    public c(d dVar, c1 c1Var) {
        this.f101190b = dVar;
        this.f101189a = c1Var;
    }

    public c(c cVar) {
        this.f101189a = cVar.f101189a;
        this.f101190b = cVar.f101190b;
        this.f101192d = cVar.f101192d;
        this.f101191c = new ArrayList(cVar.f101191c);
    }

    public c a(y yVar, h hVar) {
        this.f101191c.add(new a(yVar, new l2(hVar)));
        return this;
    }

    public c b(y yVar, h[] hVarArr) {
        this.f101191c.add(new a(yVar, new l2(hVarArr)));
        return this;
    }

    public b c(f fVar) {
        org.bouncycastle.asn1.pkcs.f fVar2;
        if (this.f101191c.isEmpty()) {
            fVar2 = this.f101192d ? new org.bouncycastle.asn1.pkcs.f(this.f101190b, this.f101189a, (h0) null) : new org.bouncycastle.asn1.pkcs.f(this.f101190b, this.f101189a, (h0) new l2());
        } else {
            i iVar = new i();
            for (Object Q : this.f101191c) {
                iVar.a(a.Q(Q));
            }
            fVar2 = new org.bouncycastle.asn1.pkcs.f(this.f101190b, this.f101189a, (h0) new l2(iVar));
        }
        try {
            OutputStream outputStream = fVar.getOutputStream();
            outputStream.write(fVar2.G(j.f96487a));
            outputStream.close();
            return new b(new e(fVar2, fVar.a(), new u1(fVar.getSignature())));
        } catch (IOException unused) {
            throw new IllegalStateException("cannot produce certification request signature");
        }
    }

    public c d(y yVar, h hVar) {
        for (a J : this.f101191c) {
            if (J.J().T(yVar)) {
                throw new IllegalStateException("Attribute " + yVar.toString() + " is already set");
            }
        }
        a(yVar, hVar);
        return this;
    }

    public c e(y yVar, h[] hVarArr) {
        for (a J : this.f101191c) {
            if (J.J().T(yVar)) {
                throw new IllegalStateException("Attribute " + yVar.toString() + " is already set");
            }
        }
        b(yVar, hVarArr);
        return this;
    }

    public c f(boolean z10) {
        this.f101192d = z10;
        return this;
    }
}
