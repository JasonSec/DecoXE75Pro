package org.bouncycastle.eac.operator.jcajce;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.util.Hashtable;
import org.bouncycastle.asn1.eac.g;
import org.bouncycastle.asn1.y;

abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private static final Hashtable f98080a;

    static {
        Hashtable hashtable = new Hashtable();
        f98080a = hashtable;
        hashtable.put(g.f96161l, "SHA1withRSA");
        hashtable.put(g.f96162m, "SHA256withRSA");
        hashtable.put(g.f96163n, "SHA1withRSAandMGF1");
        hashtable.put(g.f96164o, "SHA256withRSAandMGF1");
        hashtable.put(g.f96165p, "SHA512withRSA");
        hashtable.put(g.f96166q, "SHA512withRSAandMGF1");
        hashtable.put(g.f96168s, "SHA1withECDSA");
        hashtable.put(g.f96169t, "SHA224withECDSA");
        hashtable.put(g.f96170u, "SHA256withECDSA");
        hashtable.put(g.f96171v, "SHA384withECDSA");
        hashtable.put(g.f96172w, "SHA512withECDSA");
    }

    b() {
    }

    /* access modifiers changed from: protected */
    public abstract Signature a(String str) throws NoSuchProviderException, NoSuchAlgorithmException;

    public Signature b(y yVar) throws NoSuchProviderException, NoSuchAlgorithmException {
        return a((String) f98080a.get(yVar));
    }
}
