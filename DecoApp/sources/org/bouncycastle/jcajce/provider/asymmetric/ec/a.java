package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.io.IOException;
import java.math.BigInteger;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.x9.n;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jcajce.provider.asymmetric.util.i;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.d;
import org.bouncycastle.jce.spec.e;

public class a extends AlgorithmParametersSpi {

    /* renamed from: a  reason: collision with root package name */
    private ECParameterSpec f98876a;

    /* renamed from: b  reason: collision with root package name */
    private String f98877b;

    /* access modifiers changed from: protected */
    public boolean a(String str) {
        return str == null || str.equals("ASN.1");
    }

    /* access modifiers changed from: protected */
    public byte[] engineGetEncoded() throws IOException {
        return engineGetEncoded("ASN.1");
    }

    /* access modifiers changed from: protected */
    public byte[] engineGetEncoded(String str) throws IOException {
        j jVar;
        if (a(str)) {
            ECParameterSpec eCParameterSpec = this.f98876a;
            if (eCParameterSpec == null) {
                jVar = new j((u) d2.f96091b);
            } else {
                String str2 = this.f98877b;
                if (str2 != null) {
                    jVar = new j(i.k(str2));
                } else {
                    e h10 = h.h(eCParameterSpec);
                    jVar = new j(new l(h10.a(), new n(h10.b(), false), h10.d(), h10.c(), h10.e()));
                }
            }
            return jVar.getEncoded();
        }
        throw new IOException("Unknown parameters format in AlgorithmParameters object: " + str);
    }

    /* access modifiers changed from: protected */
    public <T extends AlgorithmParameterSpec> T engineGetParameterSpec(Class<T> cls) throws InvalidParameterSpecException {
        if (ECParameterSpec.class.isAssignableFrom(cls) || cls == AlgorithmParameterSpec.class) {
            return this.f98876a;
        }
        if (ECGenParameterSpec.class.isAssignableFrom(cls)) {
            String str = this.f98877b;
            if (str != null) {
                y k10 = i.k(str);
                return k10 != null ? new ECGenParameterSpec(k10.d0()) : new ECGenParameterSpec(this.f98877b);
            }
            y l10 = i.l(h.h(this.f98876a));
            if (l10 != null) {
                return new ECGenParameterSpec(l10.d0());
            }
        }
        throw new InvalidParameterSpecException("EC AlgorithmParameters cannot convert to " + cls.getName());
    }

    /* access modifiers changed from: protected */
    public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (algorithmParameterSpec instanceof ECGenParameterSpec) {
            ECGenParameterSpec eCGenParameterSpec = (ECGenParameterSpec) algorithmParameterSpec;
            l b10 = b.b(eCGenParameterSpec, BouncyCastleProvider.CONFIGURATION);
            if (b10 != null) {
                this.f98877b = eCGenParameterSpec.getName();
                ECParameterSpec j10 = h.j(b10);
                this.f98876a = new d(this.f98877b, j10.getCurve(), j10.getGenerator(), j10.getOrder(), BigInteger.valueOf((long) j10.getCofactor()));
                return;
            }
            throw new InvalidParameterSpecException("EC curve name not recognized: " + eCGenParameterSpec.getName());
        } else if (algorithmParameterSpec instanceof ECParameterSpec) {
            this.f98877b = algorithmParameterSpec instanceof d ? ((d) algorithmParameterSpec).c() : null;
            this.f98876a = (ECParameterSpec) algorithmParameterSpec;
        } else {
            throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: " + algorithmParameterSpec.getClass().getName());
        }
    }

    /* access modifiers changed from: protected */
    public void engineInit(byte[] bArr) throws IOException {
        engineInit(bArr, "ASN.1");
    }

    /* access modifiers changed from: protected */
    public void engineInit(byte[] bArr, String str) throws IOException {
        if (a(str)) {
            j J = j.J(bArr);
            org.bouncycastle.math.ec.e l10 = h.l(BouncyCastleProvider.CONFIGURATION, J);
            if (J.S()) {
                y e02 = y.e0(J.L());
                String d10 = org.bouncycastle.asn1.x9.e.d(e02);
                this.f98877b = d10;
                if (d10 == null) {
                    this.f98877b = e02.d0();
                }
            }
            this.f98876a = h.i(J, l10);
            return;
        }
        throw new IOException("Unknown encoded parameters format in AlgorithmParameters object: " + str);
    }

    /* access modifiers changed from: protected */
    public String engineToString() {
        return "EC Parameters";
    }
}
