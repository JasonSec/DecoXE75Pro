package org.bouncycastle.jcajce.provider.digest;

import com.tplink.tls.codec.spake2p.bo.Spake2pBean;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.util.a;

abstract class e extends a {
    e() {
    }

    /* access modifiers changed from: protected */
    public void b(qo.a aVar, String str, String str2, String str3) {
        String str4 = Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_HMAC + str;
        aVar.addAlgorithm("Mac." + str4, str2);
        aVar.addAlgorithm("Alg.Alias.Mac.HMAC-" + str, str4);
        aVar.addAlgorithm("Alg.Alias.Mac.HMAC/" + str, str4);
        aVar.addAlgorithm("KeyGenerator." + str4, str3);
        aVar.addAlgorithm("Alg.Alias.KeyGenerator.HMAC-" + str, str4);
        aVar.addAlgorithm("Alg.Alias.KeyGenerator.HMAC/" + str, str4);
    }

    /* access modifiers changed from: protected */
    public void c(qo.a aVar, String str, y yVar) {
        String str2 = Spake2pBean.SPAKE2P_CIPHER_SUITE_MAC_HMAC + str;
        aVar.addAlgorithm("Alg.Alias.Mac." + yVar, str2);
        aVar.addAlgorithm("Alg.Alias.KeyGenerator." + yVar, str2);
    }
}
