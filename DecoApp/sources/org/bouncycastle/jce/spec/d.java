package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.math.ec.c;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.math.field.b;
import org.bouncycastle.math.field.f;
import org.bouncycastle.math.field.g;
import org.bouncycastle.util.a;

public class d extends ECParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private String f99787a;

    public d(String str, EllipticCurve ellipticCurve, ECPoint eCPoint, BigInteger bigInteger) {
        super(ellipticCurve, eCPoint, bigInteger, 1);
        this.f99787a = str;
    }

    public d(String str, EllipticCurve ellipticCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2) {
        super(ellipticCurve, eCPoint, bigInteger, bigInteger2.intValue());
        this.f99787a = str;
    }

    public d(String str, e eVar, i iVar, BigInteger bigInteger) {
        super(a(eVar, (byte[]) null), h.d(iVar), bigInteger, 1);
        this.f99787a = str;
    }

    public d(String str, e eVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2) {
        super(a(eVar, (byte[]) null), h.d(iVar), bigInteger, bigInteger2.intValue());
        this.f99787a = str;
    }

    public d(String str, e eVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(a(eVar, bArr), h.d(iVar), bigInteger, bigInteger2.intValue());
        this.f99787a = str;
    }

    private static EllipticCurve a(e eVar, byte[] bArr) {
        return new EllipticCurve(b(eVar.u()), eVar.o().v(), eVar.q().v(), bArr);
    }

    private static ECField b(b bVar) {
        if (c.p(bVar)) {
            return new ECFieldFp(bVar.c());
        }
        f e10 = ((g) bVar).e();
        int[] b10 = e10.b();
        return new ECFieldF2m(e10.a(), a.O0(a.Y(b10, 1, b10.length - 1)));
    }

    public String c() {
        return this.f99787a;
    }
}
