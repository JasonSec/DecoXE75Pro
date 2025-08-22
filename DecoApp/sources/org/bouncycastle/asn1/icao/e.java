package org.bouncycastle.asn1.icao;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i2;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;

public class e extends w {

    /* renamed from: a  reason: collision with root package name */
    private d0 f96439a;

    /* renamed from: b  reason: collision with root package name */
    private d0 f96440b;

    public e(String str, String str2) {
        this.f96439a = new i2(str);
        this.f96440b = new i2(str2);
    }

    private e(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f96439a = d0.Z(f0Var.c0(0));
            this.f96440b = d0.Z(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("sequence wrong size for LDSVersionInfo");
    }

    public static e J(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(f0.a0(obj));
        }
        return null;
    }

    public String K() {
        return this.f96439a.getString();
    }

    public String L() {
        return this.f96440b.getString();
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f96439a);
        iVar.a(this.f96440b);
        return new j2(iVar);
    }
}
