package org.bouncycastle.x509.util;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.Principal;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.jce.i;
import org.bouncycastle.jce.provider.f0;
import org.bouncycastle.jce.provider.i0;
import org.bouncycastle.jce.provider.k0;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.x509.k;
import org.bouncycastle.x509.l;
import org.bouncycastle.x509.m;
import org.bouncycastle.x509.n;
import org.bouncycastle.x509.o;

public class a {

    /* renamed from: c  reason: collision with root package name */
    private static String f102539c = "com.sun.jndi.ldap.LdapCtxFactory";

    /* renamed from: d  reason: collision with root package name */
    private static String f102540d = "ignore";

    /* renamed from: e  reason: collision with root package name */
    private static final String f102541e = "none";

    /* renamed from: f  reason: collision with root package name */
    private static final String f102542f = "com.sun.jndi.url";

    /* renamed from: g  reason: collision with root package name */
    private static int f102543g = 32;

    /* renamed from: h  reason: collision with root package name */
    private static long f102544h = 60000;

    /* renamed from: a  reason: collision with root package name */
    private i f102545a;

    /* renamed from: b  reason: collision with root package name */
    private Map f102546b = new HashMap(f102543g);

    public a(i iVar) {
        this.f102545a = iVar;
    }

    private String[] A(String str) {
        return str.split("\\s+");
    }

    private synchronized void a(String str, List list) {
        Map map;
        Date date = new Date(System.currentTimeMillis());
        ArrayList arrayList = new ArrayList();
        arrayList.add(date);
        arrayList.add(list);
        if (this.f102546b.containsKey(str)) {
            map = this.f102546b;
        } else {
            if (this.f102546b.size() >= f102543g) {
                long time = date.getTime();
                Object obj = null;
                for (Map.Entry entry : this.f102546b.entrySet()) {
                    long time2 = ((Date) ((List) entry.getValue()).get(0)).getTime();
                    if (time2 < time) {
                        obj = entry.getKey();
                        time = time2;
                    }
                }
                this.f102546b.remove(obj);
            }
            map = this.f102546b;
        }
        map.put(str, arrayList);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0098 A[LOOP:0: B:26:0x0098->B:28:0x009b, LOOP_START, PHI: r4 
      PHI: (r4v5 int) = (r4v1 int), (r4v6 int) binds: [B:25:0x0096, B:28:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d5 A[LOOP:1: B:34:0x00cf->B:36:0x00d5, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List b(org.bouncycastle.x509.k r7, java.lang.String[] r8, java.lang.String[] r9, java.lang.String[] r10) throws org.bouncycastle.util.StoreException {
        /*
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            org.bouncycastle.x509.a r2 = r7.i()
            r3 = 0
            if (r2 == 0) goto L_0x003d
            org.bouncycastle.x509.a r2 = r7.i()
            java.math.BigInteger r2 = r2.k()
            if (r2 == 0) goto L_0x002a
            org.bouncycastle.x509.a r2 = r7.i()
            java.math.BigInteger r2 = r2.k()
            java.lang.String r2 = r2.toString()
            r1.add(r2)
        L_0x002a:
            org.bouncycastle.x509.a r2 = r7.i()
            java.security.Principal[] r2 = r2.e()
            if (r2 == 0) goto L_0x003d
            org.bouncycastle.x509.a r2 = r7.i()
            java.security.Principal[] r2 = r2.e()
            goto L_0x003e
        L_0x003d:
            r2 = r3
        L_0x003e:
            org.bouncycastle.x509.l r4 = r7.g()
            if (r4 == 0) goto L_0x006d
            org.bouncycastle.x509.l r4 = r7.g()
            org.bouncycastle.x509.a r4 = r4.a()
            java.security.Principal[] r4 = r4.e()
            if (r4 == 0) goto L_0x005e
            org.bouncycastle.x509.l r2 = r7.g()
            org.bouncycastle.x509.a r2 = r2.a()
            java.security.Principal[] r2 = r2.e()
        L_0x005e:
            org.bouncycastle.x509.l r4 = r7.g()
            java.math.BigInteger r4 = r4.getSerialNumber()
            java.lang.String r4 = r4.toString()
            r1.add(r4)
        L_0x006d:
            r4 = 0
            if (r2 == 0) goto L_0x0083
            r2 = r2[r4]
            boolean r3 = r2 instanceof javax.security.auth.x500.X500Principal
            if (r3 == 0) goto L_0x007f
            javax.security.auth.x500.X500Principal r2 = (javax.security.auth.x500.X500Principal) r2
            java.lang.String r3 = "RFC1779"
            java.lang.String r3 = r2.getName(r3)
            goto L_0x0083
        L_0x007f:
            java.lang.String r3 = r2.getName()
        L_0x0083:
            java.math.BigInteger r2 = r7.k()
            if (r2 == 0) goto L_0x0094
            java.math.BigInteger r7 = r7.k()
            java.lang.String r7 = r7.toString()
            r1.add(r7)
        L_0x0094:
            java.lang.String r7 = "*"
            if (r3 == 0) goto L_0x00bd
        L_0x0098:
            int r2 = r10.length
            if (r4 >= r2) goto L_0x00bd
            r2 = r10[r4]
            java.lang.String r2 = r6.y(r3, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r7)
            r5.append(r2)
            r5.append(r7)
            java.lang.String r2 = r5.toString()
            java.util.List r2 = r6.z(r9, r2, r8)
            r0.addAll(r2)
            int r4 = r4 + 1
            goto L_0x0098
        L_0x00bd:
            int r10 = r1.size()
            if (r10 <= 0) goto L_0x00ed
            org.bouncycastle.jce.i r10 = r6.f102545a
            java.lang.String r10 = r10.N()
            if (r10 == 0) goto L_0x00ed
            java.util.Iterator r10 = r1.iterator()
        L_0x00cf:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L_0x00ed
            java.lang.Object r2 = r10.next()
            java.lang.String r2 = (java.lang.String) r2
            org.bouncycastle.jce.i r4 = r6.f102545a
            java.lang.String r4 = r4.N()
            java.lang.String[] r4 = r6.A(r4)
            java.util.List r2 = r6.z(r4, r2, r8)
            r0.addAll(r2)
            goto L_0x00cf
        L_0x00ed:
            int r10 = r1.size()
            if (r10 != 0) goto L_0x00fc
            if (r3 != 0) goto L_0x00fc
            java.util.List r7 = r6.z(r9, r7, r8)
            r0.addAll(r7)
        L_0x00fc:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.x509.util.a.b(org.bouncycastle.x509.k, java.lang.String[], java.lang.String[], java.lang.String[]):java.util.List");
    }

    private List c(m mVar, String[] strArr, String[] strArr2, String[] strArr3) throws StoreException {
        ArrayList arrayList = new ArrayList();
        HashSet<X500Principal> hashSet = new HashSet<>();
        if (mVar.getIssuers() != null) {
            hashSet.addAll(mVar.getIssuers());
        }
        if (mVar.getCertificateChecking() != null) {
            hashSet.add(r(mVar.getCertificateChecking()));
        }
        if (mVar.a() != null) {
            Principal[] b10 = mVar.a().g().b();
            for (Principal principal : b10) {
                if (principal instanceof X500Principal) {
                    hashSet.add(principal);
                }
            }
        }
        String str = null;
        for (X500Principal name : hashSet) {
            str = name.getName("RFC1779");
            for (String y10 : strArr3) {
                arrayList.addAll(z(strArr2, "*" + y(str, y10) + "*", strArr));
            }
        }
        if (str == null) {
            arrayList.addAll(z(strArr2, "*", strArr));
        }
        return arrayList;
    }

    private List d(o oVar, String[] strArr, String[] strArr2, String[] strArr3) throws StoreException {
        ArrayList arrayList = new ArrayList();
        String w10 = w(oVar);
        String bigInteger = oVar.getSerialNumber() != null ? oVar.getSerialNumber().toString() : null;
        if (oVar.getCertificate() != null) {
            w10 = oVar.getCertificate().getSubjectX500Principal().getName("RFC1779");
            bigInteger = oVar.getCertificate().getSerialNumber().toString();
        }
        if (w10 != null) {
            for (String y10 : strArr3) {
                arrayList.addAll(z(strArr2, "*" + y(w10, y10) + "*", strArr));
            }
        }
        if (!(bigInteger == null || this.f102545a.N() == null)) {
            arrayList.addAll(z(A(this.f102545a.N()), bigInteger, strArr));
        }
        if (bigInteger == null && w10 == null) {
            arrayList.addAll(z(strArr2, "*", strArr));
        }
        return arrayList;
    }

    private DirContext e() throws NamingException {
        Properties properties = new Properties();
        properties.setProperty("java.naming.factory.initial", f102539c);
        properties.setProperty("java.naming.batchsize", "0");
        properties.setProperty("java.naming.provider.url", this.f102545a.L());
        properties.setProperty("java.naming.factory.url.pkgs", f102542f);
        properties.setProperty("java.naming.referral", f102540d);
        properties.setProperty("java.naming.security.authentication", "none");
        return new InitialDirContext(properties);
    }

    private Set f(List list, k kVar) throws StoreException {
        HashSet hashSet = new HashSet();
        Iterator it2 = list.iterator();
        f0 f0Var = new f0();
        while (it2.hasNext()) {
            try {
                f0Var.a(new ByteArrayInputStream((byte[]) it2.next()));
                l lVar = (l) f0Var.b();
                if (kVar.h8(lVar)) {
                    hashSet.add(lVar);
                }
            } catch (StreamParsingException unused) {
            }
        }
        return hashSet;
    }

    private Set g(List list, m mVar) throws StoreException {
        HashSet hashSet = new HashSet();
        i0 i0Var = new i0();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            try {
                i0Var.a(new ByteArrayInputStream((byte[]) it2.next()));
                X509CRL x509crl = (X509CRL) i0Var.b();
                if (mVar.h8(x509crl)) {
                    hashSet.add(x509crl);
                }
            } catch (StreamParsingException unused) {
            }
        }
        return hashSet;
    }

    private Set h(List list, o oVar) throws StoreException {
        HashSet hashSet = new HashSet();
        Iterator it2 = list.iterator();
        k0 k0Var = new k0();
        while (it2.hasNext()) {
            try {
                k0Var.a(new ByteArrayInputStream((byte[]) it2.next()));
                X509Certificate x509Certificate = (X509Certificate) k0Var.b();
                if (oVar.h8(x509Certificate)) {
                    hashSet.add(x509Certificate);
                }
            } catch (Exception unused) {
            }
        }
        return hashSet;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:3|4|5|6|7|(2:9|14)(1:15)|10|1) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0026 */
    /* JADX WARNING: Removed duplicated region for block: B:11:? A[ExcHandler: IOException | CertificateParsingException (unused java.lang.Throwable), SYNTHETIC, Splitter:B:5:0x0026] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.Set i(java.util.List r9, org.bouncycastle.x509.n r10) throws org.bouncycastle.util.StoreException {
        /*
            r8 = this;
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1 = 0
        L_0x0006:
            int r2 = r9.size()
            if (r1 >= r2) goto L_0x0066
            org.bouncycastle.jce.provider.j0 r2 = new org.bouncycastle.jce.provider.j0     // Catch:{ StreamParsingException -> 0x0026 }
            r2.<init>()     // Catch:{ StreamParsingException -> 0x0026 }
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch:{ StreamParsingException -> 0x0026 }
            java.lang.Object r4 = r9.get(r1)     // Catch:{ StreamParsingException -> 0x0026 }
            byte[] r4 = (byte[]) r4     // Catch:{ StreamParsingException -> 0x0026 }
            r3.<init>(r4)     // Catch:{ StreamParsingException -> 0x0026 }
            r2.a(r3)     // Catch:{ StreamParsingException -> 0x0026 }
            java.lang.Object r2 = r2.b()     // Catch:{ StreamParsingException -> 0x0026 }
            org.bouncycastle.x509.p r2 = (org.bouncycastle.x509.p) r2     // Catch:{ StreamParsingException -> 0x0026 }
            goto L_0x005a
        L_0x0026:
            java.lang.Object r2 = r9.get(r1)     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            byte[] r2 = (byte[]) r2     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            int r3 = r1 + 1
            java.lang.Object r4 = r9.get(r3)     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            byte[] r4 = (byte[]) r4     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            org.bouncycastle.x509.p r5 = new org.bouncycastle.x509.p     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            org.bouncycastle.asn1.x509.q r6 = new org.bouncycastle.asn1.x509.q     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            org.bouncycastle.asn1.s r7 = new org.bouncycastle.asn1.s     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            r7.<init>((byte[]) r2)     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            org.bouncycastle.asn1.c0 r2 = r7.r()     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            org.bouncycastle.asn1.x509.o r2 = org.bouncycastle.asn1.x509.o.K(r2)     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            org.bouncycastle.asn1.s r7 = new org.bouncycastle.asn1.s     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            r7.<init>((byte[]) r4)     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            org.bouncycastle.asn1.c0 r4 = r7.r()     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            org.bouncycastle.asn1.x509.o r4 = org.bouncycastle.asn1.x509.o.K(r4)     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            r6.<init>(r2, r4)     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            r5.<init>(r6)     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            r1 = r3
            r2 = r5
        L_0x005a:
            boolean r3 = r10.h8(r2)     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
            if (r3 == 0) goto L_0x0063
            r0.add(r2)     // Catch:{ IOException | CertificateParsingException -> 0x0063, IOException | CertificateParsingException -> 0x0063 }
        L_0x0063:
            int r1 = r1 + 1
            goto L_0x0006
        L_0x0066:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.x509.util.a.i(java.util.List, org.bouncycastle.x509.n):java.util.Set");
    }

    private List j(n nVar, String[] strArr, String[] strArr2, String[] strArr3) throws StoreException {
        ArrayList arrayList = new ArrayList();
        String w10 = nVar.b() != null ? w(nVar.b()) : null;
        if (!(nVar.a() == null || nVar.a().b() == null)) {
            w10 = nVar.a().b().getSubjectX500Principal().getName("RFC1779");
        }
        if (w10 != null) {
            for (String y10 : strArr3) {
                arrayList.addAll(z(strArr2, "*" + y(w10, y10) + "*", strArr));
            }
        }
        if (w10 == null) {
            arrayList.addAll(z(strArr2, "*", strArr));
        }
        return arrayList;
    }

    private X500Principal r(X509Certificate x509Certificate) {
        return x509Certificate.getIssuerX500Principal();
    }

    private List v(String str) {
        List list = (List) this.f102546b.get(str);
        long currentTimeMillis = System.currentTimeMillis();
        if (list == null || ((Date) list.get(0)).getTime() < currentTimeMillis - f102544h) {
            return null;
        }
        return (List) list.get(1);
    }

    private String w(o oVar) {
        try {
            byte[] subjectAsBytes = oVar.getSubjectAsBytes();
            if (subjectAsBytes != null) {
                return new X500Principal(subjectAsBytes).getName("RFC1779");
            }
            return null;
        } catch (IOException e10) {
            throw new StoreException("exception processing name: " + e10.getMessage(), e10);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004b A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0042  */
    private java.lang.String y(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = r5.toLowerCase()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r6.toLowerCase()
            r1.append(r2)
            java.lang.String r2 = "="
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            int r0 = r0.indexOf(r1)
            r1 = -1
            if (r0 != r1) goto L_0x0023
            java.lang.String r5 = ""
            return r5
        L_0x0023:
            int r6 = r6.length()
            int r0 = r0 + r6
            java.lang.String r5 = r5.substring(r0)
            r6 = 44
            int r0 = r5.indexOf(r6)
            if (r0 != r1) goto L_0x0038
        L_0x0034:
            int r0 = r5.length()
        L_0x0038:
            int r2 = r0 + -1
            char r2 = r5.charAt(r2)
            r3 = 92
            if (r2 != r3) goto L_0x004b
            int r0 = r0 + 1
            int r0 = r5.indexOf(r6, r0)
            if (r0 != r1) goto L_0x0038
            goto L_0x0034
        L_0x004b:
            r6 = 0
            java.lang.String r5 = r5.substring(r6, r0)
            r0 = 61
            int r0 = r5.indexOf(r0)
            r1 = 1
            int r0 = r0 + r1
            java.lang.String r5 = r5.substring(r0)
            char r0 = r5.charAt(r6)
            r2 = 32
            if (r0 != r2) goto L_0x0068
            java.lang.String r5 = r5.substring(r1)
        L_0x0068:
            java.lang.String r0 = "\""
            boolean r2 = r5.startsWith(r0)
            if (r2 == 0) goto L_0x0074
            java.lang.String r5 = r5.substring(r1)
        L_0x0074:
            boolean r0 = r5.endsWith(r0)
            if (r0 == 0) goto L_0x0083
            int r0 = r5.length()
            int r0 = r0 - r1
            java.lang.String r5 = r5.substring(r6, r0)
        L_0x0083:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.x509.util.a.y(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0106, code lost:
        if (r3 == null) goto L_0x0109;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List z(java.lang.String[] r10, java.lang.String r11, java.lang.String[] r12) throws org.bouncycastle.util.StoreException {
        /*
            r9 = this;
            java.lang.String r0 = "("
            java.lang.String r1 = "(|"
            r2 = 0
            r3 = 0
            java.lang.String r4 = ""
            java.lang.String r5 = ")"
            if (r10 != 0) goto L_0x000e
            r10 = r3
            goto L_0x0051
        L_0x000e:
            java.lang.String r6 = "**"
            boolean r6 = r11.equals(r6)
            if (r6 == 0) goto L_0x0018
            java.lang.String r11 = "*"
        L_0x0018:
            r6 = r2
            r7 = r4
        L_0x001a:
            int r8 = r10.length
            if (r6 >= r8) goto L_0x003f
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r7)
            r8.append(r0)
            r7 = r10[r6]
            r8.append(r7)
            java.lang.String r7 = "="
            r8.append(r7)
            r8.append(r11)
            r8.append(r5)
            java.lang.String r7 = r8.toString()
            int r6 = r6 + 1
            goto L_0x001a
        L_0x003f:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r1)
            r10.append(r7)
            r10.append(r5)
            java.lang.String r10 = r10.toString()
        L_0x0051:
            r11 = r4
        L_0x0052:
            int r6 = r12.length
            if (r2 >= r6) goto L_0x0071
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r11)
            r6.append(r0)
            r11 = r12[r2]
            r6.append(r11)
            java.lang.String r11 = "=*)"
            r6.append(r11)
            java.lang.String r11 = r6.toString()
            int r2 = r2 + 1
            goto L_0x0052
        L_0x0071:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r0.append(r11)
            r0.append(r5)
            java.lang.String r11 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "(&"
            r0.append(r1)
            r0.append(r10)
            r0.append(r4)
            r0.append(r11)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            if (r10 != 0) goto L_0x00a0
            goto L_0x00a1
        L_0x00a0:
            r11 = r0
        L_0x00a1:
            java.util.List r10 = r9.v(r11)
            if (r10 == 0) goto L_0x00a8
            return r10
        L_0x00a8:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            javax.naming.directory.DirContext r3 = r9.e()     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            javax.naming.directory.SearchControls r0 = new javax.naming.directory.SearchControls     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            r0.<init>()     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            r1 = 2
            r0.setSearchScope(r1)     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            r1 = 0
            r0.setCountLimit(r1)     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            r0.setReturningAttributes(r12)     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            org.bouncycastle.jce.i r12 = r9.f102545a     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            java.lang.String r12 = r12.r()     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            javax.naming.NamingEnumeration r12 = r3.search(r12, r11, r0)     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
        L_0x00cc:
            boolean r0 = r12.hasMoreElements()     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            if (r0 == 0) goto L_0x00f8
            java.lang.Object r0 = r12.next()     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            javax.naming.directory.SearchResult r0 = (javax.naming.directory.SearchResult) r0     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            javax.naming.directory.Attributes r0 = r0.getAttributes()     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            javax.naming.NamingEnumeration r0 = r0.getAll()     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            java.lang.Object r0 = r0.next()     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            javax.naming.directory.Attribute r0 = (javax.naming.directory.Attribute) r0     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            javax.naming.NamingEnumeration r0 = r0.getAll()     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
        L_0x00ea:
            boolean r1 = r0.hasMore()     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            if (r1 == 0) goto L_0x00cc
            java.lang.Object r1 = r0.next()     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            r10.add(r1)     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
            goto L_0x00ea
        L_0x00f8:
            r9.a(r11, r10)     // Catch:{ NamingException -> 0x0106, all -> 0x00ff }
        L_0x00fb:
            r3.close()     // Catch:{ Exception -> 0x0109 }
            goto L_0x0109
        L_0x00ff:
            r10 = move-exception
            if (r3 == 0) goto L_0x0105
            r3.close()     // Catch:{ Exception -> 0x0105 }
        L_0x0105:
            throw r10
        L_0x0106:
            if (r3 == 0) goto L_0x0109
            goto L_0x00fb
        L_0x0109:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.x509.util.a.z(java.lang.String[], java.lang.String, java.lang.String[]):java.util.List");
    }

    public Collection k(k kVar) throws StoreException {
        String[] A = A(this.f102545a.e());
        String[] A2 = A(this.f102545a.B());
        String[] A3 = A(this.f102545a.f());
        Set f10 = f(b(kVar, A, A2, A3), kVar);
        if (f10.size() == 0) {
            f10.addAll(f(b(new k(), A, A2, A3), kVar));
        }
        return f10;
    }

    public Collection l(m mVar) throws StoreException {
        String[] A = A(this.f102545a.g());
        String[] A2 = A(this.f102545a.C());
        String[] A3 = A(this.f102545a.h());
        Set g10 = g(c(mVar, A, A2, A3), mVar);
        if (g10.size() == 0) {
            g10.addAll(g(c(new m(), A, A2, A3), mVar));
        }
        return g10;
    }

    public Collection m(k kVar) throws StoreException {
        String[] A = A(this.f102545a.i());
        String[] A2 = A(this.f102545a.D());
        String[] A3 = A(this.f102545a.j());
        Set f10 = f(b(kVar, A, A2, A3), kVar);
        if (f10.size() == 0) {
            f10.addAll(f(b(new k(), A, A2, A3), kVar));
        }
        return f10;
    }

    public Collection n(m mVar) throws StoreException {
        String[] A = A(this.f102545a.k());
        String[] A2 = A(this.f102545a.E());
        String[] A3 = A(this.f102545a.l());
        Set g10 = g(c(mVar, A, A2, A3), mVar);
        if (g10.size() == 0) {
            g10.addAll(g(c(new m(), A, A2, A3), mVar));
        }
        return g10;
    }

    public Collection o(k kVar) throws StoreException {
        String[] A = A(this.f102545a.n());
        String[] A2 = A(this.f102545a.F());
        String[] A3 = A(this.f102545a.o());
        Set f10 = f(b(kVar, A, A2, A3), kVar);
        if (f10.size() == 0) {
            f10.addAll(f(b(new k(), A, A2, A3), kVar));
        }
        return f10;
    }

    public Collection p(m mVar) throws StoreException {
        String[] A = A(this.f102545a.p());
        String[] A2 = A(this.f102545a.G());
        String[] A3 = A(this.f102545a.q());
        Set g10 = g(c(mVar, A, A2, A3), mVar);
        if (g10.size() == 0) {
            g10.addAll(g(c(new m(), A, A2, A3), mVar));
        }
        return g10;
    }

    public Collection q(o oVar) throws StoreException {
        String[] A = A(this.f102545a.s());
        String[] A2 = A(this.f102545a.H());
        String[] A3 = A(this.f102545a.t());
        Set h10 = h(d(oVar, A, A2, A3), oVar);
        if (h10.size() == 0) {
            h10.addAll(h(d(new o(), A, A2, A3), oVar));
        }
        return h10;
    }

    public Collection s(m mVar) throws StoreException {
        String[] A = A(this.f102545a.u());
        String[] A2 = A(this.f102545a.I());
        String[] A3 = A(this.f102545a.v());
        Set g10 = g(c(mVar, A, A2, A3), mVar);
        if (g10.size() == 0) {
            g10.addAll(g(c(new m(), A, A2, A3), mVar));
        }
        return g10;
    }

    public Collection t(n nVar) throws StoreException {
        String[] A = A(this.f102545a.w());
        String[] A2 = A(this.f102545a.J());
        String[] A3 = A(this.f102545a.x());
        Set i10 = i(j(nVar, A, A2, A3), nVar);
        if (i10.size() == 0) {
            o oVar = new o();
            n nVar2 = new n();
            nVar2.f(oVar);
            nVar2.g(oVar);
            i10.addAll(i(j(nVar2, A, A2, A3), nVar));
        }
        return i10;
    }

    public Collection u(m mVar) throws StoreException {
        String[] A = A(this.f102545a.y());
        String[] A2 = A(this.f102545a.K());
        String[] A3 = A(this.f102545a.z());
        Set g10 = g(c(mVar, A, A2, A3), mVar);
        if (g10.size() == 0) {
            g10.addAll(g(c(new m(), A, A2, A3), mVar));
        }
        return g10;
    }

    public Collection x(o oVar) throws StoreException {
        String[] A = A(this.f102545a.O());
        String[] A2 = A(this.f102545a.M());
        String[] A3 = A(this.f102545a.P());
        Set h10 = h(d(oVar, A, A2, A3), oVar);
        if (h10.size() == 0) {
            h10.addAll(h(d(new o(), A, A2, A3), oVar));
        }
        return h10;
    }
}
