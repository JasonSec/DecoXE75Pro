package org.bouncycastle.jce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.cryptopro.e;
import org.bouncycastle.asn1.cryptopro.g;
import org.bouncycastle.asn1.y;
import to.f;

public class n implements AlgorithmParameterSpec, f {

    /* renamed from: a  reason: collision with root package name */
    private p f99801a;

    /* renamed from: b  reason: collision with root package name */
    private String f99802b;

    /* renamed from: c  reason: collision with root package name */
    private String f99803c;

    /* renamed from: d  reason: collision with root package name */
    private String f99804d;

    public n(String str) {
        this(str, a.f96038p.d0(), (String) null);
    }

    public n(String str, String str2) {
        this(str, str2, (String) null);
    }

    public n(String str, String str2, String str3) {
        org.bouncycastle.asn1.cryptopro.f fVar;
        try {
            fVar = e.b(new y(str));
        } catch (IllegalArgumentException unused) {
            y d10 = e.d(str);
            if (d10 != null) {
                str = d10.d0();
                fVar = e.b(d10);
            } else {
                fVar = null;
            }
        }
        if (fVar != null) {
            this.f99801a = new p(fVar.T(), fVar.V(), fVar.J());
            this.f99802b = str;
            this.f99803c = str2;
            this.f99804d = str3;
            return;
        }
        throw new IllegalArgumentException("no key parameter set for passed in name/OID.");
    }

    public n(p pVar) {
        this.f99801a = pVar;
        this.f99803c = a.f96038p.d0();
        this.f99804d = null;
    }

    public static n e(g gVar) {
        return gVar.K() != null ? new n(gVar.S().d0(), gVar.J().d0(), gVar.K().d0()) : new n(gVar.S().d0(), gVar.J().d0());
    }

    public p a() {
        return this.f99801a;
    }

    public String b() {
        return this.f99804d;
    }

    public String c() {
        return this.f99802b;
    }

    public String d() {
        return this.f99803c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (!this.f99801a.equals(nVar.f99801a) || !this.f99803c.equals(nVar.f99803c)) {
            return false;
        }
        String str = this.f99804d;
        String str2 = nVar.f99804d;
        return str == str2 || (str != null && str.equals(str2));
    }

    public int hashCode() {
        int hashCode = this.f99801a.hashCode() ^ this.f99803c.hashCode();
        String str = this.f99804d;
        return hashCode ^ (str != null ? str.hashCode() : 0);
    }
}
