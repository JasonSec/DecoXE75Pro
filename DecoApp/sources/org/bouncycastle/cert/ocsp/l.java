package org.bouncycastle.cert.ocsp;

import java.io.OutputStream;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.ocsp.j;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.z;
import org.bouncycastle.operator.o;

public class l {

    /* renamed from: b  reason: collision with root package name */
    public static final b f98008b = new b(org.bouncycastle.asn1.oiw.b.f96700i, d2.f96091b);

    /* renamed from: a  reason: collision with root package name */
    j f98009a;

    public l(j jVar) {
        this.f98009a = jVar;
    }

    public l(d dVar) {
        this.f98009a = new j(dVar);
    }

    public l(c1 c1Var, o oVar) throws OCSPException {
        try {
            if (oVar.a().equals(f98008b)) {
                OutputStream outputStream = oVar.getOutputStream();
                outputStream.write(c1Var.T().Z());
                outputStream.close();
                this.f98009a = new j((z) new f2(oVar.c()));
                return;
            }
            throw new IllegalArgumentException("only SHA-1 can be used with RespID - found: " + oVar.a().J());
        } catch (Exception e10) {
            throw new OCSPException("problem creating ID: " + e10, e10);
        }
    }

    public j a() {
        return this.f98009a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        return this.f98009a.equals(((l) obj).f98009a);
    }

    public int hashCode() {
        return this.f98009a.hashCode();
    }
}
