package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;

public class s0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private y f97511a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f97512b;

    private s0(f0 f0Var) {
        if (f0Var.size() < 1 || f0Var.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
        }
        this.f97511a = y.e0(f0Var.c0(0));
        if (f0Var.size() > 1) {
            this.f97512b = f0.a0(f0Var.c0(1));
        }
    }

    public s0(y yVar) {
        this.f97511a = yVar;
    }

    public s0(y yVar, f0 f0Var) {
        this.f97511a = yVar;
        this.f97512b = f0Var;
    }

    public static s0 J(Object obj) {
        return (obj == null || (obj instanceof s0)) ? (s0) obj : new s0(f0.a0(obj));
    }

    public y K() {
        return this.f97511a;
    }

    public f0 L() {
        return this.f97512b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97511a);
        f0 f0Var = this.f97512b;
        if (f0Var != null) {
            iVar.a(f0Var);
        }
        return new j2(iVar);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Policy information: ");
        stringBuffer.append(this.f97511a);
        if (this.f97512b != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            for (int i10 = 0; i10 < this.f97512b.size(); i10++) {
                if (stringBuffer2.length() != 0) {
                    stringBuffer2.append(", ");
                }
                stringBuffer2.append(v0.J(this.f97512b.c0(i10)));
            }
            stringBuffer.append("[");
            stringBuffer.append(stringBuffer2);
            stringBuffer.append("]");
        }
        return stringBuffer.toString();
    }
}
