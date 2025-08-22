package org.bouncycastle.operator.jcajce;

import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.security.ProviderException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.cryptopro.h;
import org.bouncycastle.asn1.cryptopro.j;
import org.bouncycastle.asn1.cryptopro.k;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.w;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.n;
import org.bouncycastle.jcajce.util.c;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.d;
import org.bouncycastle.operator.q;

public class f extends d {

    /* renamed from: f  reason: collision with root package name */
    private static final Set f101109f;

    /* renamed from: g  reason: collision with root package name */
    private static final Map f101110g;

    /* renamed from: b  reason: collision with root package name */
    private OperatorHelper f101111b;

    /* renamed from: c  reason: collision with root package name */
    private Map f101112c;

    /* renamed from: d  reason: collision with root package name */
    private PublicKey f101113d;

    /* renamed from: e  reason: collision with root package name */
    private SecureRandom f101114e;

    static {
        HashSet hashSet = new HashSet();
        f101109f = hashSet;
        hashSet.add(a.E);
        hashSet.add(a.f96035m);
        hashSet.add(vn.a.f98443l);
        hashSet.add(vn.a.f98444m);
        hashSet.add(vn.a.f98438g);
        hashSet.add(vn.a.f98439h);
        HashMap hashMap = new HashMap();
        f101110g = hashMap;
        y yVar = b.f96700i;
        d2 d2Var = d2.f96091b;
        hashMap.put("SHA1", new org.bouncycastle.asn1.x509.b(yVar, d2Var));
        hashMap.put("SHA-1", new org.bouncycastle.asn1.x509.b(yVar, d2Var));
        y yVar2 = org.bouncycastle.asn1.nist.d.f96592f;
        hashMap.put("SHA224", new org.bouncycastle.asn1.x509.b(yVar2, d2Var));
        hashMap.put("SHA-224", new org.bouncycastle.asn1.x509.b(yVar2, d2Var));
        y yVar3 = org.bouncycastle.asn1.nist.d.f96586c;
        hashMap.put("SHA256", new org.bouncycastle.asn1.x509.b(yVar3, d2Var));
        hashMap.put("SHA-256", new org.bouncycastle.asn1.x509.b(yVar3, d2Var));
        y yVar4 = org.bouncycastle.asn1.nist.d.f96588d;
        hashMap.put("SHA384", new org.bouncycastle.asn1.x509.b(yVar4, d2Var));
        hashMap.put("SHA-384", new org.bouncycastle.asn1.x509.b(yVar4, d2Var));
        y yVar5 = org.bouncycastle.asn1.nist.d.f96590e;
        hashMap.put("SHA512", new org.bouncycastle.asn1.x509.b(yVar5, d2Var));
        hashMap.put("SHA-512", new org.bouncycastle.asn1.x509.b(yVar5, d2Var));
        y yVar6 = org.bouncycastle.asn1.nist.d.f96594g;
        hashMap.put("SHA512/224", new org.bouncycastle.asn1.x509.b(yVar6, d2Var));
        hashMap.put(org.apache.commons.codec.digest.f.f94473h, new org.bouncycastle.asn1.x509.b(yVar6, d2Var));
        hashMap.put("SHA-512(224)", new org.bouncycastle.asn1.x509.b(yVar6, d2Var));
        y yVar7 = org.bouncycastle.asn1.nist.d.f96596h;
        hashMap.put("SHA512/256", new org.bouncycastle.asn1.x509.b(yVar7, d2Var));
        hashMap.put("SHA-512/256", new org.bouncycastle.asn1.x509.b(yVar7, d2Var));
        hashMap.put("SHA-512(256)", new org.bouncycastle.asn1.x509.b(yVar7, d2Var));
    }

    public f(AlgorithmParameters algorithmParameters, PublicKey publicKey) throws InvalidParameterSpecException {
        super(c(algorithmParameters.getParameterSpec(AlgorithmParameterSpec.class)));
        this.f101111b = new OperatorHelper(new c());
        this.f101112c = new HashMap();
        this.f101113d = publicKey;
    }

    public f(PublicKey publicKey) {
        super(c1.L(publicKey.getEncoded()).J());
        this.f101111b = new OperatorHelper(new c());
        this.f101112c = new HashMap();
        this.f101113d = publicKey;
    }

    public f(X509Certificate x509Certificate) {
        this(x509Certificate.getPublicKey());
    }

    public f(AlgorithmParameterSpec algorithmParameterSpec, PublicKey publicKey) {
        super(c(algorithmParameterSpec));
        this.f101111b = new OperatorHelper(new c());
        this.f101112c = new HashMap();
        this.f101113d = publicKey;
    }

    public f(org.bouncycastle.asn1.x509.b bVar, PublicKey publicKey) {
        super(bVar);
        this.f101111b = new OperatorHelper(new c());
        this.f101112c = new HashMap();
        this.f101113d = publicKey;
    }

    private static org.bouncycastle.asn1.x509.b c(AlgorithmParameterSpec algorithmParameterSpec) {
        if (algorithmParameterSpec instanceof OAEPParameterSpec) {
            OAEPParameterSpec oAEPParameterSpec = (OAEPParameterSpec) algorithmParameterSpec;
            if (!oAEPParameterSpec.getMGFAlgorithm().equals(OAEPParameterSpec.DEFAULT.getMGFAlgorithm())) {
                throw new IllegalArgumentException("unknown MGF: " + oAEPParameterSpec.getMGFAlgorithm());
            } else if (oAEPParameterSpec.getPSource() instanceof PSource.PSpecified) {
                return new org.bouncycastle.asn1.x509.b(s.f96807f5, new w(d(oAEPParameterSpec.getDigestAlgorithm()), new org.bouncycastle.asn1.x509.b(s.f96810g5, d(((MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters()).getDigestAlgorithm())), new org.bouncycastle.asn1.x509.b(s.f96813h5, new f2(((PSource.PSpecified) oAEPParameterSpec.getPSource()).getValue()))));
            } else {
                throw new IllegalArgumentException("unknown PSource: " + oAEPParameterSpec.getPSource().getAlgorithm());
            }
        } else {
            throw new IllegalArgumentException("unknown spec: " + algorithmParameterSpec.getClass().getName());
        }
    }

    private static org.bouncycastle.asn1.x509.b d(String str) {
        org.bouncycastle.asn1.x509.b bVar = (org.bouncycastle.asn1.x509.b) f101110g.get(str);
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalArgumentException("unknown digest name: " + str);
    }

    static boolean e(y yVar) {
        return f101109f.contains(yVar);
    }

    public byte[] b(q qVar) throws OperatorException {
        byte[] bArr;
        if (e(a().J())) {
            try {
                this.f101114e = n.g(this.f101114e);
                KeyPairGenerator h10 = this.f101111b.h(a().J());
                h10.initialize(((ECPublicKey) this.f101113d).getParams(), this.f101114e);
                KeyPair generateKeyPair = h10.generateKeyPair();
                byte[] bArr2 = new byte[8];
                this.f101114e.nextBytes(bArr2);
                c1 L = c1.L(generateKeyPair.getPublic().getEncoded());
                k kVar = L.J().J().i0(vn.a.f98433b) ? new k(vn.a.f98451t, L, bArr2) : new k(a.f96030h, L, bArr2);
                KeyAgreement g10 = this.f101111b.g(a().J());
                g10.init(generateKeyPair.getPrivate(), new org.bouncycastle.jcajce.spec.w(kVar.S()));
                g10.doPhase(this.f101113d, true);
                y yVar = a.f96027e;
                SecretKey generateSecret = g10.generateSecret(yVar.d0());
                byte[] encoded = m.a(qVar).getEncoded();
                Cipher e10 = this.f101111b.e(yVar);
                e10.init(3, generateSecret, new org.bouncycastle.jcajce.spec.k(kVar.J(), kVar.S()));
                byte[] wrap = e10.wrap(new SecretKeySpec(encoded, "GOST"));
                return new j(new h(org.bouncycastle.util.a.W(wrap, 0, 32), org.bouncycastle.util.a.W(wrap, 32, 36)), kVar).getEncoded();
            } catch (Exception e11) {
                throw new OperatorException("exception wrapping key: " + e11.getMessage(), e11);
            }
        } else {
            Cipher d10 = this.f101111b.d(a().J(), this.f101112c);
            try {
                AlgorithmParameters c10 = this.f101111b.c(a());
                if (c10 != null) {
                    d10.init(3, this.f101113d, c10, this.f101114e);
                } else {
                    d10.init(3, this.f101113d, this.f101114e);
                }
                bArr = d10.wrap(m.a(qVar));
            } catch (IllegalStateException | UnsupportedOperationException | GeneralSecurityException | InvalidKeyException | ProviderException unused) {
                bArr = null;
            }
            if (bArr != null) {
                return bArr;
            }
            try {
                d10.init(1, this.f101113d, this.f101114e);
                return d10.doFinal(m.a(qVar).getEncoded());
            } catch (InvalidKeyException e12) {
                throw new OperatorException("unable to encrypt contents key", e12);
            } catch (GeneralSecurityException e13) {
                throw new OperatorException("unable to encrypt contents key", e13);
            }
        }
    }

    public f f(y yVar, String str) {
        this.f101112c.put(yVar, str);
        return this;
    }

    public f g(String str) {
        this.f101111b = new OperatorHelper(new g(str));
        return this;
    }

    public f h(Provider provider) {
        this.f101111b = new OperatorHelper(new i(provider));
        return this;
    }

    public f i(SecureRandom secureRandom) {
        this.f101114e = secureRandom;
        return this;
    }
}
