package org.bouncycastle.jcajce.provider.util;

import org.bouncycastle.asn1.y;
import qo.a;

public abstract class b extends a {
    /* access modifiers changed from: protected */
    public void b(a aVar, String str, String str2, String str3) {
        c(aVar, str, str2, str3, (y) null);
    }

    /* access modifiers changed from: protected */
    public void c(a aVar, String str, String str2, String str3, y yVar) {
        String str4 = str + "WITH" + str2;
        String str5 = str + "with" + str2;
        String str6 = str + "With" + str2;
        aVar.addAlgorithm("Signature." + str4, str3);
        aVar.addAlgorithm("Alg.Alias.Signature." + str5, str4);
        aVar.addAlgorithm("Alg.Alias.Signature." + str6, str4);
        aVar.addAlgorithm("Alg.Alias.Signature." + (str + com.tplink.tpm5.component.more.wan.b.K + str2), str4);
        if (yVar != null) {
            aVar.addAlgorithm("Alg.Alias.Signature." + yVar, str4);
            aVar.addAlgorithm("Alg.Alias.Signature.OID." + yVar, str4);
        }
    }

    /* access modifiers changed from: protected */
    public void d(a aVar, String str, String str2, y yVar) {
        aVar.addAlgorithm("Signature." + str, str2);
        aVar.addAlgorithm("Alg.Alias.Signature." + yVar, str);
        aVar.addAlgorithm("Alg.Alias.Signature.OID." + yVar, str);
    }

    /* access modifiers changed from: protected */
    public void e(a aVar, y yVar, String str, c cVar) {
        aVar.addAlgorithm("Alg.Alias.KeyFactory." + yVar, str);
        aVar.addAlgorithm("Alg.Alias.KeyPairGenerator." + yVar, str);
        aVar.addKeyInfoConverter(yVar, cVar);
    }

    /* access modifiers changed from: protected */
    public void f(a aVar, y yVar, String str) {
        aVar.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + yVar, str);
        aVar.addAlgorithm("Alg.Alias.AlgorithmParameters." + yVar, str);
    }

    /* access modifiers changed from: protected */
    public void g(a aVar, y yVar, String str) {
        aVar.addAlgorithm("Alg.Alias.AlgorithmParameters." + yVar, str);
    }
}
