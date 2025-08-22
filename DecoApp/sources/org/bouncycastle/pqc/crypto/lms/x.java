package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import org.bouncycastle.util.g;

class x implements g {

    /* renamed from: a  reason: collision with root package name */
    private final w f101516a;

    /* renamed from: b  reason: collision with root package name */
    private final v f101517b;

    public x(w wVar, v vVar) {
        this.f101516a = wVar;
        this.f101517b = vVar;
    }

    public v a() {
        return this.f101517b;
    }

    public w b() {
        return this.f101516a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        x xVar = (x) obj;
        w wVar = this.f101516a;
        if (wVar == null ? xVar.f101516a != null : !wVar.equals(xVar.f101516a)) {
            return false;
        }
        v vVar = this.f101517b;
        v vVar2 = xVar.f101517b;
        return vVar != null ? vVar.equals(vVar2) : vVar2 == null;
    }

    public byte[] getEncoded() throws IOException {
        return a.i().d(this.f101516a.getEncoded()).d(this.f101517b.getEncoded()).b();
    }

    public int hashCode() {
        w wVar = this.f101516a;
        int i10 = 0;
        int hashCode = (wVar != null ? wVar.hashCode() : 0) * 31;
        v vVar = this.f101517b;
        if (vVar != null) {
            i10 = vVar.hashCode();
        }
        return hashCode + i10;
    }
}
