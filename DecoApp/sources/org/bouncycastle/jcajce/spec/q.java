package org.bouncycastle.jcajce.spec;

import javax.crypto.spec.PBEKeySpec;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.b;

public class q extends PBEKeySpec {

    /* renamed from: b  reason: collision with root package name */
    private static final b f99492b = new b(s.J5, d2.f96091b);

    /* renamed from: a  reason: collision with root package name */
    private b f99493a;

    public q(char[] cArr, byte[] bArr, int i10, int i11, b bVar) {
        super(cArr, bArr, i10, i11);
        this.f99493a = bVar;
    }

    public b a() {
        return this.f99493a;
    }

    public boolean b() {
        return f99492b.equals(this.f99493a);
    }
}
