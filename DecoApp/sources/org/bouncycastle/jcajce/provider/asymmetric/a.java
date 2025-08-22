package org.bouncycastle.jcajce.provider.asymmetric;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.CompositePrivateKey;
import org.bouncycastle.jcajce.CompositePublicKey;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f98796a = "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE";

    /* renamed from: b  reason: collision with root package name */
    private static final Map<String, String> f98797b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static org.bouncycastle.jcajce.provider.util.c f98798c;

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.a$a  reason: collision with other inner class name */
    private static class C0621a implements org.bouncycastle.jcajce.provider.util.c {

        /* renamed from: a  reason: collision with root package name */
        private final qo.a f98799a;

        public C0621a(qo.a aVar) {
            this.f98799a = aVar;
        }

        public PrivateKey a(u uVar) throws IOException {
            f0 a02 = f0.a0(uVar.Q().b0());
            PrivateKey[] privateKeyArr = new PrivateKey[a02.size()];
            for (int i10 = 0; i10 != a02.size(); i10++) {
                u K = u.K(a02.c0(i10));
                privateKeyArr[i10] = this.f98799a.getKeyInfoConverter(K.S().J()).a(K);
            }
            return new CompositePrivateKey(privateKeyArr);
        }

        public PublicKey b(c1 c1Var) throws IOException {
            f0 a02 = f0.a0(c1Var.T().Z());
            PublicKey[] publicKeyArr = new PublicKey[a02.size()];
            for (int i10 = 0; i10 != a02.size(); i10++) {
                c1 L = c1.L(a02.c0(i10));
                publicKeyArr[i10] = this.f98799a.getKeyInfoConverter(L.J().J()).b(L);
            }
            return new CompositePublicKey(publicKeyArr);
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.asymmetric.util.c {
        public PrivateKey a(u uVar) throws IOException {
            return a.f98798c.a(uVar);
        }

        public PublicKey b(c1 c1Var) throws IOException {
            return a.f98798c.b(c1Var);
        }

        /* access modifiers changed from: protected */
        public Key engineTranslateKey(Key key) throws InvalidKeyException {
            try {
                if (key instanceof PrivateKey) {
                    return a(u.K(key.getEncoded()));
                }
                if (key instanceof PublicKey) {
                    return b(c1.L(key.getEncoded()));
                }
                throw new InvalidKeyException("key not recognized");
            } catch (IOException e10) {
                throw new InvalidKeyException("key could not be parsed: " + e10.getMessage());
            }
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.util.b {
        public void a(qo.a aVar) {
            aVar.addAlgorithm("KeyFactory.COMPOSITE", "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("KeyFactory.");
            y yVar = org.bouncycastle.asn1.misc.c.N;
            sb2.append(yVar);
            aVar.addAlgorithm(sb2.toString(), "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory");
            aVar.addAlgorithm("KeyFactory.OID." + yVar, "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory");
            org.bouncycastle.jcajce.provider.util.c unused = a.f98798c = new C0621a(aVar);
            aVar.addKeyInfoConverter(yVar, a.f98798c);
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f98797b = hashMap;
        hashMap.put("SupportedKeyClasses", "org.bouncycastle.jcajce.CompositePublicKey|org.bouncycastle.jcajce.CompositePrivateKey");
        hashMap.put("SupportedKeyFormats", "PKCS#8|X.509");
    }
}
