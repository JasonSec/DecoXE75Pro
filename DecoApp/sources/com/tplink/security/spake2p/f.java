package com.tplink.security.spake2p;

import com.tplink.security.spake2p.cipher.l;
import java.math.BigInteger;
import org.bouncycastle.math.ec.i;

public class f extends a {
    public f(l lVar, String str, String str2, String str3, byte[] bArr, int i10) {
        super(lVar, str, str2, str3, bArr, i10);
    }

    private i q(e eVar) {
        return eVar.c().S().z(eVar.f()).a(eVar.e().z(eVar.g())).B();
    }

    private i[] r(e eVar, BigInteger bigInteger, i iVar) {
        org.bouncycastle.asn1.x9.l c10 = eVar.c();
        i z10 = c10.S().z(eVar.h());
        return new i[]{iVar.J(eVar.d().z(eVar.g())).z(c10.T().multiply(bigInteger)), z10.z(c10.T().multiply(bigInteger))};
    }

    /* access modifiers changed from: protected */
    public i c(e eVar) {
        return q(eVar);
    }

    /* access modifiers changed from: protected */
    public i[] e(e eVar, i iVar) {
        return r(eVar, eVar.f(), iVar);
    }

    /* access modifiers changed from: protected */
    public i l() {
        return j();
    }

    /* access modifiers changed from: protected */
    public i m() {
        return k();
    }
}
