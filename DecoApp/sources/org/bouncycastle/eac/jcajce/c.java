package org.bouncycastle.eac.jcajce;

import java.math.BigInteger;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPublicKeySpec;
import org.bouncycastle.asn1.eac.l;
import org.bouncycastle.asn1.eac.m;
import org.bouncycastle.asn1.y;
import org.bouncycastle.eac.EACException;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.math.field.b;
import org.bouncycastle.math.field.f;
import org.bouncycastle.math.field.g;
import org.bouncycastle.util.a;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private b f87263a = new a();

    private static EllipticCurve a(e eVar) {
        return new EllipticCurve(c(eVar.u()), eVar.o().v(), eVar.q().v(), (byte[]) null);
    }

    private static e b(EllipticCurve ellipticCurve, BigInteger bigInteger, int i10) {
        ECField field = ellipticCurve.getField();
        BigInteger a10 = ellipticCurve.getA();
        BigInteger b10 = ellipticCurve.getB();
        if (field instanceof ECFieldFp) {
            return new e.f(((ECFieldFp) field).getP(), a10, b10, bigInteger, BigInteger.valueOf((long) i10));
        }
        throw new IllegalStateException("not implemented yet!!!");
    }

    private static ECField c(b bVar) {
        if (org.bouncycastle.math.ec.c.p(bVar)) {
            return new ECFieldFp(bVar.c());
        }
        f e10 = ((g) bVar).e();
        int[] b10 = e10.b();
        return new ECFieldF2m(e10.a(), a.O0(a.Y(b10, 1, b10.length - 1)));
    }

    private static i d(e eVar, ECPoint eCPoint) {
        return eVar.h(eCPoint.getAffineX(), eCPoint.getAffineY());
    }

    private PublicKey e(org.bouncycastle.asn1.eac.i iVar) throws EACException, InvalidKeySpecException {
        try {
            return this.f87263a.b("ECDSA").generatePublic(new ECPublicKeySpec(i(iVar), g(iVar)));
        } catch (NoSuchProviderException e10) {
            throw new EACException("cannot find provider: " + e10.getMessage(), e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new EACException("cannot find algorithm ECDSA: " + e11.getMessage(), e11);
        }
    }

    private ECParameterSpec g(org.bouncycastle.asn1.eac.i iVar) {
        if (iVar.Z()) {
            e.f fVar = new e.f(iVar.W(), iVar.T(), iVar.Y(), iVar.V(), iVar.S());
            i k10 = fVar.k(iVar.Q());
            return new ECParameterSpec(a(fVar), new ECPoint(k10.f().v(), k10.g().v()), iVar.V(), iVar.S().intValue());
        }
        throw new IllegalArgumentException("Public key does not contains EC Params");
    }

    private ECPoint i(org.bouncycastle.asn1.eac.i iVar) {
        if (iVar.Z()) {
            i.e eVar = (i.e) new e.f(iVar.W(), iVar.T(), iVar.Y(), iVar.V(), iVar.S()).k(iVar.X());
            return new ECPoint(eVar.f().v(), eVar.g().v());
        }
        throw new IllegalArgumentException("Public key does not contains EC Params");
    }

    public PublicKey f(l lVar) throws EACException, InvalidKeySpecException {
        if (lVar.K().i0(org.bouncycastle.asn1.eac.g.f96167r)) {
            return e((org.bouncycastle.asn1.eac.i) lVar);
        }
        m mVar = (m) lVar;
        try {
            return this.f87263a.b("RSA").generatePublic(new RSAPublicKeySpec(mVar.L(), mVar.Q()));
        } catch (NoSuchProviderException e10) {
            throw new EACException("cannot find provider: " + e10.getMessage(), e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new EACException("cannot find algorithm ECDSA: " + e11.getMessage(), e11);
        }
    }

    public l h(y yVar, PublicKey publicKey) {
        if (publicKey instanceof RSAPublicKey) {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) publicKey;
            return new m(yVar, rSAPublicKey.getModulus(), rSAPublicKey.getPublicExponent());
        }
        ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
        ECParameterSpec params = eCPublicKey.getParams();
        EllipticCurve curve = params.getCurve();
        e b10 = b(curve, params.getOrder(), params.getCofactor());
        return new org.bouncycastle.asn1.eac.i(yVar, ((ECFieldFp) curve.getField()).getP(), curve.getA(), curve.getB(), d(b10, params.getGenerator()).l(false), params.getOrder(), d(b10, eCPublicKey.getW()).l(false), params.getCofactor());
    }

    public c j(String str) {
        this.f87263a = new d(str);
        return this;
    }

    public c k(Provider provider) {
        this.f87263a = new e(provider);
        return this;
    }
}
