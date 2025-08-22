package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.cryptopro.b;
import org.bouncycastle.asn1.y;
import vn.a;

public class l implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final y f99472a;

    /* renamed from: b  reason: collision with root package name */
    private final y f99473b;

    /* renamed from: c  reason: collision with root package name */
    private final y f99474c;

    public l(String str) {
        this(d(str), a(str), (y) null);
    }

    public l(y yVar, y yVar2) {
        this(yVar, yVar2, (y) null);
    }

    public l(y yVar, y yVar2, y yVar3) {
        this.f99472a = yVar;
        this.f99473b = yVar2;
        this.f99474c = yVar3;
    }

    private static y a(String str) {
        return str.indexOf("12-512") > 0 ? a.f98435d : str.indexOf("12-256") > 0 ? a.f98434c : org.bouncycastle.asn1.cryptopro.a.f96038p;
    }

    private static y d(String str) {
        return b.j(str);
    }

    public y b() {
        return this.f99473b;
    }

    public y c() {
        return this.f99474c;
    }

    public y e() {
        return this.f99472a;
    }

    public String f() {
        return b.h(e());
    }
}
