package org.bouncycastle.cms.bc;

import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.digests.d0;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.f0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.engines.o0;
import org.bouncycastle.crypto.engines.t;
import org.bouncycastle.crypto.engines.u0;
import org.bouncycastle.crypto.j;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.v;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.bc.l;

class p {

    /* renamed from: a  reason: collision with root package name */
    protected static final Map f21794a;

    /* renamed from: b  reason: collision with root package name */
    protected static final Map f21795b;

    /* renamed from: c  reason: collision with root package name */
    private static final Set f21796c;

    /* renamed from: d  reason: collision with root package name */
    private static final Map f21797d = d();

    static class a implements l {
        a() {
        }

        public v a(org.bouncycastle.asn1.x509.b bVar) {
            return new c0();
        }
    }

    static class b implements l {
        b() {
        }

        public v a(org.bouncycastle.asn1.x509.b bVar) {
            return new d0();
        }
    }

    static class c implements l {
        c() {
        }

        public v a(org.bouncycastle.asn1.x509.b bVar) {
            return new e0();
        }
    }

    static class d implements l {
        d() {
        }

        public v a(org.bouncycastle.asn1.x509.b bVar) {
            return new f0();
        }
    }

    static class e implements l {
        e() {
        }

        public v a(org.bouncycastle.asn1.x509.b bVar) {
            return new h0();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f21794a = hashMap;
        HashMap hashMap2 = new HashMap();
        f21795b = hashMap2;
        HashSet hashSet = new HashSet();
        f21796c = hashSet;
        y yVar = org.bouncycastle.cms.c.f21800b;
        hashMap.put(yVar, "DESEDE");
        y yVar2 = org.bouncycastle.cms.c.f21808f;
        hashMap.put(yVar2, "AES");
        y yVar3 = org.bouncycastle.cms.c.f21810g;
        hashMap.put(yVar3, "AES");
        y yVar4 = org.bouncycastle.cms.c.f21812h;
        hashMap.put(yVar4, "AES");
        hashMap2.put(yVar, "DESEDEMac");
        hashMap2.put(yVar2, "AESMac");
        hashMap2.put(yVar3, "AESMac");
        hashMap2.put(yVar4, "AESMac");
        hashMap2.put(org.bouncycastle.cms.c.f21802c, "RC2Mac");
        hashSet.add(org.bouncycastle.asn1.nist.d.C);
        hashSet.add(org.bouncycastle.asn1.nist.d.K);
        hashSet.add(org.bouncycastle.asn1.nist.d.S);
        hashSet.add(org.bouncycastle.asn1.nist.d.D);
        hashSet.add(org.bouncycastle.asn1.nist.d.L);
        hashSet.add(org.bouncycastle.asn1.nist.d.T);
    }

    p() {
    }

    static Object a(boolean z10, k kVar, org.bouncycastle.asn1.x509.b bVar) throws CMSException {
        try {
            return org.bouncycastle.crypto.util.c.c(z10, kVar, bVar);
        } catch (IllegalArgumentException e10) {
            throw new CMSException(e10.getMessage(), e10);
        }
    }

    static l0 c(y yVar) throws CMSException {
        if (org.bouncycastle.asn1.nist.d.f96619y.T(yVar) || org.bouncycastle.asn1.nist.d.G.T(yVar) || org.bouncycastle.asn1.nist.d.O.T(yVar)) {
            return new u0(new org.bouncycastle.crypto.engines.a());
        }
        if (s.B5.T(yVar)) {
            return new u0(new t());
        }
        if (org.bouncycastle.asn1.oiw.b.f96696e.T(yVar)) {
            return new u0(new org.bouncycastle.crypto.engines.s());
        }
        if (s.C5.T(yVar)) {
            return new u0(new o0());
        }
        throw new CMSException("cannot recognise wrapper: " + yVar);
    }

    private static Map d() {
        HashMap hashMap = new HashMap();
        hashMap.put(s.J5, new a());
        hashMap.put(s.K5, new b());
        hashMap.put(s.L5, new c());
        hashMap.put(s.N5, new d());
        hashMap.put(s.O5, new e());
        return Collections.unmodifiableMap(hashMap);
    }

    static v f(org.bouncycastle.asn1.x509.b bVar) throws OperatorCreationException {
        return ((l) f21797d.get(bVar.J())).a((org.bouncycastle.asn1.x509.b) null);
    }

    /* access modifiers changed from: package-private */
    public j b(y yVar, int i10, SecureRandom secureRandom) throws CMSException {
        try {
            return org.bouncycastle.crypto.util.d.b(yVar, secureRandom);
        } catch (IllegalArgumentException e10) {
            throw new CMSException(e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: package-private */
    public org.bouncycastle.asn1.x509.b e(y yVar, n1 n1Var, SecureRandom secureRandom) throws CMSException {
        try {
            return org.bouncycastle.crypto.util.a.a(yVar, n1Var.a().length * 8, secureRandom);
        } catch (IllegalArgumentException e10) {
            throw new CMSException(e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean g(y yVar) {
        return f21796c.contains(yVar);
    }
}
