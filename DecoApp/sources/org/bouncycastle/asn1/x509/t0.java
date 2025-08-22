package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class t0 extends w {

    /* renamed from: a  reason: collision with root package name */
    f0 f97515a;

    public t0(Hashtable hashtable) {
        this.f97515a = null;
        i iVar = new i(hashtable.size());
        Enumeration keys = hashtable.keys();
        while (keys.hasMoreElements()) {
            String str = (String) keys.nextElement();
            i iVar2 = new i(2);
            iVar2.a(new y(str));
            iVar2.a(new y((String) hashtable.get(str)));
            iVar.a(new j2(iVar2));
        }
        this.f97515a = new j2(iVar);
    }

    private t0(f0 f0Var) {
        this.f97515a = f0Var;
    }

    public t0(n nVar, n nVar2) {
        this.f97515a = null;
        i iVar = new i(2);
        iVar.a(nVar);
        iVar.a(nVar2);
        this.f97515a = new j2((h) new j2(iVar));
    }

    public t0(n[] nVarArr, n[] nVarArr2) {
        this.f97515a = null;
        i iVar = new i(nVarArr.length);
        for (int i10 = 0; i10 != nVarArr.length; i10++) {
            i iVar2 = new i(2);
            iVar2.a(nVarArr[i10]);
            iVar2.a(nVarArr2[i10]);
            iVar.a(new j2(iVar2));
        }
        this.f97515a = new j2(iVar);
    }

    public static t0 J(Object obj) {
        if (obj instanceof t0) {
            return (t0) obj;
        }
        if (obj != null) {
            return new t0(f0.a0(obj));
        }
        return null;
    }

    public c0 o() {
        return this.f97515a;
    }
}
