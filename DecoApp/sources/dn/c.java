package dn;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.pkcs.j;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.o;

public class c extends w {

    /* renamed from: a  reason: collision with root package name */
    private final j f87602a;

    /* renamed from: b  reason: collision with root package name */
    private final o[] f87603b;

    private c(f0 f0Var) {
        int i10 = 0;
        this.f87602a = j.L(f0Var.c0(0));
        f0 a02 = f0.a0(f0Var.c0(1));
        this.f87603b = new o[a02.size()];
        while (true) {
            o[] oVarArr = this.f87603b;
            if (i10 != oVarArr.length) {
                oVarArr[i10] = o.K(a02.c0(i10));
                i10++;
            } else {
                return;
            }
        }
    }

    public c(j jVar, o[] oVarArr) {
        this.f87602a = jVar;
        o[] oVarArr2 = new o[oVarArr.length];
        this.f87603b = oVarArr2;
        System.arraycopy(oVarArr, 0, oVarArr2, 0, oVarArr.length);
    }

    public static c L(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(f0.a0(obj));
        }
        return null;
    }

    public o[] J() {
        o[] oVarArr = this.f87603b;
        o[] oVarArr2 = new o[oVarArr.length];
        System.arraycopy(oVarArr, 0, oVarArr2, 0, oVarArr.length);
        return oVarArr2;
    }

    public j K() {
        return this.f87602a;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f87602a);
        iVar.a(new j2((h[]) this.f87603b));
        return new j2(iVar);
    }
}
