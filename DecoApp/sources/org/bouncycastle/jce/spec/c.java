package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;

public class c extends e {

    /* renamed from: f  reason: collision with root package name */
    private String f99786f;

    public c(String str, e eVar, i iVar, BigInteger bigInteger) {
        super(eVar, iVar, bigInteger);
        this.f99786f = str;
    }

    public c(String str, e eVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2) {
        super(eVar, iVar, bigInteger, bigInteger2);
        this.f99786f = str;
    }

    public c(String str, e eVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(eVar, iVar, bigInteger, bigInteger2, bArr);
        this.f99786f = str;
    }

    public String f() {
        return this.f99786f;
    }
}
