package org.bouncycastle.operator.jcajce;

import java.security.PrivateKey;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.util.g;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.operator.c;

public class e extends c {

    /* renamed from: b  reason: collision with root package name */
    private OperatorHelper f101105b = new OperatorHelper(new org.bouncycastle.jcajce.util.c());

    /* renamed from: c  reason: collision with root package name */
    private Map f101106c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private PrivateKey f101107d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f101108e;

    public e(b bVar, PrivateKey privateKey) {
        super(bVar);
        this.f101107d = privateKey;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0043, code lost:
        if (r2.length == 0) goto L_0x0047;
     */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0049 A[SYNTHETIC, Splitter:B:20:0x0049] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.bouncycastle.operator.q b(org.bouncycastle.asn1.x509.b r6, byte[] r7) throws org.bouncycastle.operator.OperatorException {
        /*
            r5 = this;
            org.bouncycastle.operator.jcajce.OperatorHelper r0 = r5.f101105b     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            org.bouncycastle.asn1.x509.b r1 = r5.a()     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            org.bouncycastle.asn1.y r1 = r1.J()     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            java.util.Map r2 = r5.f101106c     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            javax.crypto.Cipher r0 = r0.d(r1, r2)     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            org.bouncycastle.operator.jcajce.OperatorHelper r1 = r5.f101105b     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            org.bouncycastle.asn1.x509.b r2 = r5.a()     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            java.security.AlgorithmParameters r1 = r1.c(r2)     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            r2 = 4
            r3 = 0
            if (r1 == 0) goto L_0x0024
            java.security.PrivateKey r4 = r5.f101107d     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x0047 }
            r0.init(r2, r4, r1)     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x0047 }
            goto L_0x0029
        L_0x0024:
            java.security.PrivateKey r1 = r5.f101107d     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x0047 }
            r0.init(r2, r1)     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x0047 }
        L_0x0029:
            org.bouncycastle.operator.jcajce.OperatorHelper r1 = r5.f101105b     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x0047 }
            org.bouncycastle.asn1.y r2 = r6.J()     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x0047 }
            java.lang.String r1 = r1.m(r2)     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x0047 }
            r2 = 3
            java.security.Key r1 = r0.unwrap(r7, r1, r2)     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x0047 }
            boolean r2 = r5.f101108e     // Catch:{ IllegalStateException | UnsupportedOperationException | GeneralSecurityException | ProviderException -> 0x0046 }
            if (r2 == 0) goto L_0x0046
            byte[] r2 = r1.getEncoded()     // Catch:{  }
            if (r2 == 0) goto L_0x0047
            int r2 = r2.length     // Catch:{  }
            if (r2 != 0) goto L_0x0046
            goto L_0x0047
        L_0x0046:
            r3 = r1
        L_0x0047:
            if (r3 != 0) goto L_0x0060
            java.security.PrivateKey r1 = r5.f101107d     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            r2 = 2
            r0.init(r2, r1)     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            javax.crypto.spec.SecretKeySpec r3 = new javax.crypto.spec.SecretKeySpec     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            byte[] r7 = r0.doFinal(r7)     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            org.bouncycastle.asn1.y r0 = r6.J()     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            java.lang.String r0 = r0.d0()     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            r3.<init>(r7, r0)     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
        L_0x0060:
            org.bouncycastle.operator.jcajce.g r7 = new org.bouncycastle.operator.jcajce.g     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            r7.<init>(r6, r3)     // Catch:{ InvalidKeyException -> 0x009e, IllegalBlockSizeException -> 0x0082, BadPaddingException -> 0x0066 }
            return r7
        L_0x0066:
            r6 = move-exception
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "bad padding: "
            r0.append(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        L_0x0082:
            r6 = move-exception
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "illegal blocksize: "
            r0.append(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        L_0x009e:
            r6 = move-exception
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "key invalid: "
            r0.append(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.operator.jcajce.e.b(org.bouncycastle.asn1.x509.b, byte[]):org.bouncycastle.operator.q");
    }

    public e c(y yVar, String str) {
        this.f101106c.put(yVar, str);
        return this;
    }

    public e d(boolean z10) {
        this.f101108e = z10;
        return this;
    }

    public e e(String str) {
        this.f101105b = new OperatorHelper(new g(str));
        return this;
    }

    public e f(Provider provider) {
        this.f101105b = new OperatorHelper(new i(provider));
        return this;
    }
}
