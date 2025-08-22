package org.bouncycastle.x509;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.pkcs.a0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.teletrust.b;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.Strings;

class w {

    /* renamed from: a  reason: collision with root package name */
    private static Hashtable f102547a = new Hashtable();

    /* renamed from: b  reason: collision with root package name */
    private static Hashtable f102548b = new Hashtable();

    /* renamed from: c  reason: collision with root package name */
    private static Set f102549c = new HashSet();

    static class a {

        /* renamed from: a  reason: collision with root package name */
        Object f102550a;

        /* renamed from: b  reason: collision with root package name */
        Provider f102551b;

        a(Object obj, Provider provider) {
            this.f102550a = obj;
            this.f102551b = provider;
        }

        /* access modifiers changed from: package-private */
        public Object a() {
            return this.f102550a;
        }

        /* access modifiers changed from: package-private */
        public Provider b() {
            return this.f102551b;
        }
    }

    static {
        Hashtable hashtable = f102547a;
        y yVar = s.f96792a5;
        hashtable.put("MD2WITHRSAENCRYPTION", yVar);
        f102547a.put("MD2WITHRSA", yVar);
        Hashtable hashtable2 = f102547a;
        y yVar2 = s.f96798c5;
        hashtable2.put("MD5WITHRSAENCRYPTION", yVar2);
        f102547a.put("MD5WITHRSA", yVar2);
        Hashtable hashtable3 = f102547a;
        y yVar3 = s.f96801d5;
        hashtable3.put("SHA1WITHRSAENCRYPTION", yVar3);
        f102547a.put("SHA1WITHRSA", yVar3);
        Hashtable hashtable4 = f102547a;
        y yVar4 = s.f96828m5;
        hashtable4.put("SHA224WITHRSAENCRYPTION", yVar4);
        f102547a.put("SHA224WITHRSA", yVar4);
        Hashtable hashtable5 = f102547a;
        y yVar5 = s.f96819j5;
        hashtable5.put("SHA256WITHRSAENCRYPTION", yVar5);
        f102547a.put("SHA256WITHRSA", yVar5);
        Hashtable hashtable6 = f102547a;
        y yVar6 = s.f96822k5;
        hashtable6.put("SHA384WITHRSAENCRYPTION", yVar6);
        f102547a.put("SHA384WITHRSA", yVar6);
        Hashtable hashtable7 = f102547a;
        y yVar7 = s.f96825l5;
        hashtable7.put("SHA512WITHRSAENCRYPTION", yVar7);
        f102547a.put("SHA512WITHRSA", yVar7);
        Hashtable hashtable8 = f102547a;
        y yVar8 = s.f96816i5;
        hashtable8.put("SHA1WITHRSAANDMGF1", yVar8);
        f102547a.put("SHA224WITHRSAANDMGF1", yVar8);
        f102547a.put("SHA256WITHRSAANDMGF1", yVar8);
        f102547a.put("SHA384WITHRSAANDMGF1", yVar8);
        f102547a.put("SHA512WITHRSAANDMGF1", yVar8);
        Hashtable hashtable9 = f102547a;
        y yVar9 = b.f97012f;
        hashtable9.put("RIPEMD160WITHRSAENCRYPTION", yVar9);
        f102547a.put("RIPEMD160WITHRSA", yVar9);
        Hashtable hashtable10 = f102547a;
        y yVar10 = b.f97013g;
        hashtable10.put("RIPEMD128WITHRSAENCRYPTION", yVar10);
        f102547a.put("RIPEMD128WITHRSA", yVar10);
        Hashtable hashtable11 = f102547a;
        y yVar11 = b.f97014h;
        hashtable11.put("RIPEMD256WITHRSAENCRYPTION", yVar11);
        f102547a.put("RIPEMD256WITHRSA", yVar11);
        Hashtable hashtable12 = f102547a;
        y yVar12 = r.F9;
        hashtable12.put("SHA1WITHDSA", yVar12);
        f102547a.put("DSAWITHSHA1", yVar12);
        Hashtable hashtable13 = f102547a;
        y yVar13 = d.X;
        hashtable13.put("SHA224WITHDSA", yVar13);
        Hashtable hashtable14 = f102547a;
        y yVar14 = d.Y;
        hashtable14.put("SHA256WITHDSA", yVar14);
        Hashtable hashtable15 = f102547a;
        y yVar15 = d.Z;
        hashtable15.put("SHA384WITHDSA", yVar15);
        Hashtable hashtable16 = f102547a;
        y yVar16 = d.f96583a0;
        hashtable16.put("SHA512WITHDSA", yVar16);
        Hashtable hashtable17 = f102547a;
        y yVar17 = r.S8;
        hashtable17.put("SHA1WITHECDSA", yVar17);
        f102547a.put("ECDSAWITHSHA1", yVar17);
        Hashtable hashtable18 = f102547a;
        y yVar18 = r.W8;
        hashtable18.put("SHA224WITHECDSA", yVar18);
        Hashtable hashtable19 = f102547a;
        y yVar19 = r.X8;
        hashtable19.put("SHA256WITHECDSA", yVar19);
        Hashtable hashtable20 = f102547a;
        y yVar20 = r.Y8;
        hashtable20.put("SHA384WITHECDSA", yVar20);
        Hashtable hashtable21 = f102547a;
        y yVar21 = r.Z8;
        hashtable21.put("SHA512WITHECDSA", yVar21);
        Hashtable hashtable22 = f102547a;
        y yVar22 = org.bouncycastle.asn1.cryptopro.a.f96036n;
        hashtable22.put("GOST3411WITHGOST3410", yVar22);
        f102547a.put("GOST3411WITHGOST3410-94", yVar22);
        Hashtable hashtable23 = f102547a;
        y yVar23 = org.bouncycastle.asn1.cryptopro.a.f96037o;
        hashtable23.put("GOST3411WITHECGOST3410", yVar23);
        f102547a.put("GOST3411WITHECGOST3410-2001", yVar23);
        f102547a.put("GOST3411WITHGOST3410-2001", yVar23);
        f102549c.add(yVar17);
        f102549c.add(yVar18);
        f102549c.add(yVar19);
        f102549c.add(yVar20);
        f102549c.add(yVar21);
        f102549c.add(yVar12);
        f102549c.add(org.bouncycastle.asn1.oiw.b.f96701j);
        f102549c.add(yVar13);
        f102549c.add(yVar14);
        f102549c.add(yVar15);
        f102549c.add(yVar16);
        f102549c.add(yVar22);
        f102549c.add(yVar23);
        y yVar24 = org.bouncycastle.asn1.oiw.b.f96700i;
        d2 d2Var = d2.f96091b;
        f102548b.put("SHA1WITHRSAANDMGF1", d(new org.bouncycastle.asn1.x509.b(yVar24, d2Var), 20));
        f102548b.put("SHA224WITHRSAANDMGF1", d(new org.bouncycastle.asn1.x509.b(d.f96592f, d2Var), 28));
        Object obj = "SHA256WITHRSAANDMGF1";
        f102548b.put(obj, d(new org.bouncycastle.asn1.x509.b(d.f96586c, d2Var), 32));
        Object obj2 = "SHA384WITHRSAANDMGF1";
        f102548b.put(obj2, d(new org.bouncycastle.asn1.x509.b(d.f96588d, d2Var), 48));
        Object obj3 = "SHA512WITHRSAANDMGF1";
        f102548b.put(obj3, d(new org.bouncycastle.asn1.x509.b(d.f96590e, d2Var), 64));
    }

    w() {
    }

    static byte[] a(y yVar, String str, String str2, PrivateKey privateKey, SecureRandom secureRandom, h hVar) throws IOException, NoSuchProviderException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        if (yVar != null) {
            Signature l10 = l(str, str2);
            if (secureRandom != null) {
                l10.initSign(privateKey, secureRandom);
            } else {
                l10.initSign(privateKey);
            }
            l10.update(hVar.o().G(j.f96487a));
            return l10.sign();
        }
        throw new IllegalStateException("no signature algorithm specified");
    }

    static byte[] b(y yVar, String str, PrivateKey privateKey, SecureRandom secureRandom, h hVar) throws IOException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        if (yVar != null) {
            Signature k10 = k(str);
            if (secureRandom != null) {
                k10.initSign(privateKey, secureRandom);
            } else {
                k10.initSign(privateKey);
            }
            k10.update(hVar.o().G(j.f96487a));
            return k10.sign();
        }
        throw new IllegalStateException("no signature algorithm specified");
    }

    static org.bouncycastle.jce.j c(X500Principal x500Principal) {
        try {
            return new org.bouncycastle.jce.j(x500Principal.getEncoded());
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot convert principal");
        }
    }

    private static a0 d(org.bouncycastle.asn1.x509.b bVar, int i10) {
        return new a0(bVar, new org.bouncycastle.asn1.x509.b(s.f96810g5, bVar), new t((long) i10), new t(1));
    }

    static Iterator e() {
        Enumeration keys = f102547a.keys();
        ArrayList arrayList = new ArrayList();
        while (keys.hasMoreElements()) {
            arrayList.add(keys.nextElement());
        }
        return arrayList.iterator();
    }

    static y f(String str) {
        String o10 = Strings.o(str);
        return f102547a.containsKey(o10) ? (y) f102547a.get(o10) : new y(o10);
    }

    static a g(String str, String str2) throws NoSuchAlgorithmException {
        Provider[] providers = Security.getProviders();
        for (int i10 = 0; i10 != providers.length; i10++) {
            a h10 = h(str, Strings.o(str2), providers[i10]);
            if (h10 != null) {
                return h10;
            }
            try {
                h(str, str2, providers[i10]);
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        throw new NoSuchAlgorithmException("cannot find implementation " + str2);
    }

    static a h(String str, String str2, Provider provider) throws NoSuchAlgorithmException {
        String o10 = Strings.o(str2);
        while (true) {
            String property = provider.getProperty("Alg.Alias." + str + com.alibaba.android.arouter.utils.b.f17338h + o10);
            if (property == null) {
                break;
            }
            o10 = property;
        }
        String property2 = provider.getProperty(str + com.alibaba.android.arouter.utils.b.f17338h + o10);
        if (property2 != null) {
            try {
                ClassLoader classLoader = provider.getClass().getClassLoader();
                return new a((classLoader != null ? classLoader.loadClass(property2) : Class.forName(property2)).newInstance(), provider);
            } catch (ClassNotFoundException unused) {
                throw new IllegalStateException("algorithm " + o10 + " in provider " + provider.getName() + " but no class \"" + property2 + "\" found!");
            } catch (Exception unused2) {
                throw new IllegalStateException("algorithm " + o10 + " in provider " + provider.getName() + " but class \"" + property2 + "\" inaccessible!");
            }
        } else {
            throw new NoSuchAlgorithmException("cannot find implementation " + o10 + " for provider " + provider.getName());
        }
    }

    static Provider i(String str) throws NoSuchProviderException {
        Provider provider = Security.getProvider(str);
        if (provider != null) {
            return provider;
        }
        throw new NoSuchProviderException("Provider " + str + " not found");
    }

    static org.bouncycastle.asn1.x509.b j(y yVar, String str) {
        if (f102549c.contains(yVar)) {
            return new org.bouncycastle.asn1.x509.b(yVar);
        }
        String o10 = Strings.o(str);
        return f102548b.containsKey(o10) ? new org.bouncycastle.asn1.x509.b(yVar, (h) f102548b.get(o10)) : new org.bouncycastle.asn1.x509.b(yVar, d2.f96091b);
    }

    static Signature k(String str) throws NoSuchAlgorithmException {
        return Signature.getInstance(str);
    }

    static Signature l(String str, String str2) throws NoSuchProviderException, NoSuchAlgorithmException {
        return str2 != null ? Signature.getInstance(str, str2) : Signature.getInstance(str);
    }
}
