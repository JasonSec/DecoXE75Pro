package org.bouncycastle.est;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.apps.data.subscription.model.ComponentListResult;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.cms.d;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.j;
import org.bouncycastle.operator.n;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.c;
import org.bouncycastle.util.encoders.h;

public class q implements e {

    /* renamed from: f  reason: collision with root package name */
    private static final n f98217f = new j();

    /* renamed from: g  reason: collision with root package name */
    private static final Set<String> f98218g;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f98219a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final String f98220b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final char[] f98221c;

    /* renamed from: d  reason: collision with root package name */
    private final SecureRandom f98222d;

    /* renamed from: e  reason: collision with root package name */
    private final p f98223e;

    class a implements i {
        a() {
        }

        public l a(j jVar, s sVar) throws IOException {
            l lVar = new l(jVar, sVar);
            if (lVar.l() != 401) {
                return lVar;
            }
            String f10 = lVar.f("WWW-Authenticate");
            if (f10 != null) {
                String k10 = Strings.k(f10);
                if (k10.startsWith(d.f21843b)) {
                    return q.this.f(lVar);
                }
                if (k10.startsWith(ComponentListResult.ComponentLabel.BASIC)) {
                    lVar.d();
                    Map<String, String> c10 = HttpUtil.c("Basic", lVar.f("WWW-Authenticate"));
                    if (q.this.f98219a == null || q.this.f98219a.equals(c10.get("realm"))) {
                        k g10 = new k(jVar).g((i) null);
                        if (q.this.f98219a != null && q.this.f98219a.length() > 0) {
                            g10.c("WWW-Authenticate", "Basic realm=\"" + q.this.f98219a + "\"");
                        }
                        if (!q.this.f98220b.contains(":")) {
                            char[] cArr = new char[(q.this.f98220b.length() + 1 + q.this.f98221c.length)];
                            System.arraycopy(q.this.f98220b.toCharArray(), 0, cArr, 0, q.this.f98220b.length());
                            cArr[q.this.f98220b.length()] = ':';
                            System.arraycopy(q.this.f98221c, 0, cArr, q.this.f98220b.length() + 1, q.this.f98221c.length);
                            g10.c("Authorization", "Basic " + c.i(Strings.j(cArr)));
                            l a10 = jVar.a().a(g10.b());
                            org.bouncycastle.util.a.f0(cArr, 0);
                            return a10;
                        }
                        throw new IllegalArgumentException("User must not contain a ':'");
                    }
                    throw new ESTException("Supplied realm '" + q.this.f98219a + "' does not match server realm '" + c10.get("realm") + "'", (Throwable) null, 401, (InputStream) null);
                }
                throw new ESTException("Unknown auth mode: " + k10);
            }
            throw new ESTException("Status of 401 but no WWW-Authenticate header");
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("realm");
        hashSet.add("nonce");
        hashSet.add("opaque");
        hashSet.add("algorithm");
        hashSet.add("qop");
        f98218g = Collections.unmodifiableSet(hashSet);
    }

    public q(String str, String str2, char[] cArr) {
        this(str, str2, cArr, (SecureRandom) null, (p) null);
    }

    public q(String str, String str2, char[] cArr, SecureRandom secureRandom, p pVar) {
        this.f98219a = str;
        this.f98220b = str2;
        this.f98221c = cArr;
        this.f98222d = secureRandom;
        this.f98223e = pVar;
    }

    public q(String str, char[] cArr) {
        this((String) null, str, cArr, (SecureRandom) null, (p) null);
    }

    public q(String str, char[] cArr, SecureRandom secureRandom, p pVar) {
        this((String) null, str, cArr, secureRandom, pVar);
    }

    /* access modifiers changed from: private */
    public l f(l lVar) throws IOException {
        String str;
        String str2;
        l lVar2 = lVar;
        lVar.d();
        j j10 = lVar.j();
        try {
            Map<String, String> c10 = HttpUtil.c("Digest", lVar2.f("WWW-Authenticate"));
            try {
                String path = j10.f().toURI().getPath();
                for (String next : c10.keySet()) {
                    if (!f98218g.contains(next)) {
                        throw new ESTException("Unrecognised entry in WWW-Authenticate header: '" + next + "'");
                    }
                }
                String e10 = j10.e();
                String str3 = c10.get("realm");
                String str4 = c10.get("nonce");
                String str5 = "algorithm";
                String str6 = c10.get(str5);
                String str7 = "qop";
                String str8 = c10.get(str7);
                String str9 = "Digest";
                ArrayList arrayList = new ArrayList();
                Object obj = "opaque";
                String str10 = this.f98219a;
                String str11 = c10.get("opaque");
                if (str10 == null || str10.equals(str3)) {
                    if (str6 == null) {
                        str6 = "MD5";
                    }
                    if (str6.length() != 0) {
                        String o10 = Strings.o(str6);
                        if (str8 == null) {
                            throw new ESTException("Qop is not defined in WWW-Authenticate header.");
                        } else if (str8.length() != 0) {
                            String[] split = Strings.k(str8).split(AppInfo.f17638o);
                            int i10 = 0;
                            while (true) {
                                String str12 = str5;
                                String str13 = str7;
                                if (i10 == split.length) {
                                    b h10 = h(o10);
                                    if (h10 == null || h10.J() == null) {
                                        throw new IOException("auth digest algorithm unknown: " + o10);
                                    }
                                    o g10 = g(o10, h10);
                                    OutputStream outputStream = g10.getOutputStream();
                                    String i11 = i(10);
                                    Object obj2 = "nonce";
                                    j(outputStream, this.f98220b);
                                    j(outputStream, ":");
                                    j(outputStream, str3);
                                    j(outputStream, ":");
                                    Object obj3 = "realm";
                                    k(outputStream, this.f98221c);
                                    outputStream.close();
                                    byte[] c11 = g10.c();
                                    if (o10.endsWith("-SESS")) {
                                        o g11 = g(o10, h10);
                                        OutputStream outputStream2 = g11.getOutputStream();
                                        j(outputStream2, h.j(c11));
                                        j(outputStream2, ":");
                                        j(outputStream2, str4);
                                        j(outputStream2, ":");
                                        j(outputStream2, i11);
                                        outputStream2.close();
                                        c11 = g11.c();
                                    }
                                    String j11 = h.j(c11);
                                    o g12 = g(o10, h10);
                                    OutputStream outputStream3 = g12.getOutputStream();
                                    String str14 = str3;
                                    if (((String) arrayList.get(0)).equals("auth-int")) {
                                        o g13 = g(o10, h10);
                                        str = "auth-int";
                                        OutputStream outputStream4 = g13.getOutputStream();
                                        j10.g(outputStream4);
                                        outputStream4.close();
                                        byte[] c12 = g13.c();
                                        j(outputStream3, e10);
                                        j(outputStream3, ":");
                                        j(outputStream3, path);
                                        j(outputStream3, ":");
                                        j(outputStream3, h.j(c12));
                                    } else {
                                        str = "auth-int";
                                        if (((String) arrayList.get(0)).equals("auth")) {
                                            j(outputStream3, e10);
                                            j(outputStream3, ":");
                                            j(outputStream3, path);
                                        }
                                    }
                                    outputStream3.close();
                                    String j12 = h.j(g12.c());
                                    o g14 = g(o10, h10);
                                    OutputStream outputStream5 = g14.getOutputStream();
                                    boolean contains = arrayList.contains("missing");
                                    j(outputStream5, j11);
                                    j(outputStream5, ":");
                                    j(outputStream5, str4);
                                    j(outputStream5, ":");
                                    if (contains) {
                                        j(outputStream5, j12);
                                        str2 = str;
                                    } else {
                                        j(outputStream5, "00000001");
                                        j(outputStream5, ":");
                                        j(outputStream5, i11);
                                        j(outputStream5, ":");
                                        str2 = str;
                                        if (((String) arrayList.get(0)).equals(str2)) {
                                            j(outputStream5, str2);
                                        } else {
                                            j(outputStream5, "auth");
                                        }
                                        j(outputStream5, ":");
                                        j(outputStream5, j12);
                                    }
                                    outputStream5.close();
                                    String j13 = h.j(g14.c());
                                    HashMap hashMap = new HashMap();
                                    hashMap.put("username", this.f98220b);
                                    hashMap.put(obj3, str14);
                                    hashMap.put(obj2, str4);
                                    hashMap.put("uri", path);
                                    hashMap.put("response", j13);
                                    if (((String) arrayList.get(0)).equals(str2)) {
                                        hashMap.put(str13, str2);
                                    } else {
                                        String str15 = str13;
                                        if (((String) arrayList.get(0)).equals("auth")) {
                                            hashMap.put(str15, "auth");
                                        }
                                        hashMap.put(str12, o10);
                                        if (str11 == null || str11.length() == 0) {
                                            hashMap.put(obj, i(20));
                                        }
                                        k g15 = new k(j10).g((i) null);
                                        g15.c("Authorization", HttpUtil.b(str9, hashMap));
                                        return j10.a().a(g15.b());
                                    }
                                    hashMap.put("nc", "00000001");
                                    hashMap.put("cnonce", i11);
                                    hashMap.put(str12, o10);
                                    hashMap.put(obj, i(20));
                                    k g152 = new k(j10).g((i) null);
                                    g152.c("Authorization", HttpUtil.b(str9, hashMap));
                                    return j10.a().a(g152.b());
                                } else if (split[i10].equals("auth") || split[i10].equals("auth-int")) {
                                    String trim = split[i10].trim();
                                    if (!arrayList.contains(trim)) {
                                        arrayList.add(trim);
                                    }
                                    i10++;
                                    str5 = str12;
                                    str7 = str13;
                                } else {
                                    throw new ESTException("QoP value unknown: '" + i10 + "'");
                                }
                            }
                        } else {
                            throw new ESTException("QoP value is empty.");
                        }
                    } else {
                        throw new ESTException("WWW-Authenticate no algorithm defined.");
                    }
                } else {
                    throw new ESTException("Supplied realm '" + this.f98219a + "' does not match server realm '" + str3 + "'", (Throwable) null, 401, (InputStream) null);
                }
            } catch (Exception e11) {
                throw new IOException("unable to process URL in request: " + e11.getMessage());
            }
        } catch (Throwable th2) {
            throw new ESTException("Parsing WWW-Authentication header: " + th2.getMessage(), th2, lVar.l(), new ByteArrayInputStream(lVar2.f("WWW-Authenticate").getBytes()));
        }
    }

    private o g(String str, b bVar) throws IOException {
        try {
            return this.f98223e.a(bVar);
        } catch (OperatorCreationException e10) {
            throw new IOException("cannot create digest calculator for " + str + kl.a.f87086c + e10.getMessage());
        }
    }

    private b h(String str) {
        if (str.endsWith("-SESS")) {
            str = str.substring(0, str.length() - 5);
        }
        return str.equals("SHA-512-256") ? f98217f.b(org.bouncycastle.asn1.nist.d.f96596h) : f98217f.a(str);
    }

    private String i(int i10) {
        byte[] bArr = new byte[i10];
        this.f98222d.nextBytes(bArr);
        return h.j(bArr);
    }

    private void j(OutputStream outputStream, String str) throws IOException {
        outputStream.write(Strings.m(str));
    }

    private void k(OutputStream outputStream, char[] cArr) throws IOException {
        outputStream.write(Strings.n(cArr));
    }

    public void a(k kVar) {
        kVar.g(new a());
    }
}
