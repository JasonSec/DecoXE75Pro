package org.bouncycastle.est;

import com.tplink.tpm5.component.more.wan.b;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URL;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import org.bouncycastle.asn1.i2;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.f;
import org.bouncycastle.pkcs.c;
import org.bouncycastle.util.q;

public class m {

    /* renamed from: c  reason: collision with root package name */
    protected static final String f98197c = "/cacerts";

    /* renamed from: d  reason: collision with root package name */
    protected static final String f98198d = "/simpleenroll";

    /* renamed from: e  reason: collision with root package name */
    protected static final String f98199e = "/simplereenroll";

    /* renamed from: f  reason: collision with root package name */
    protected static final String f98200f = "/fullcmc";

    /* renamed from: g  reason: collision with root package name */
    protected static final String f98201g = "/serverkeygen";

    /* renamed from: h  reason: collision with root package name */
    protected static final String f98202h = "/csrattrs";

    /* renamed from: i  reason: collision with root package name */
    protected static final Set<String> f98203i;

    /* renamed from: j  reason: collision with root package name */
    private static final Pattern f98204j = Pattern.compile("^[0-9a-zA-Z_\\-.~!$&'()*+,;:=]+");

    /* renamed from: a  reason: collision with root package name */
    private final String f98205a;

    /* renamed from: b  reason: collision with root package name */
    private final g f98206b;

    class a implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f98207a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f98208b;

        a(c cVar, f fVar) {
            this.f98207a = cVar;
            this.f98208b = fVar;
        }

        public j a(s sVar, j jVar) throws IOException {
            if (sVar instanceof t) {
                t tVar = (t) sVar;
                if (tVar.a()) {
                    c cVar = new c(this.f98207a);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    cVar.d(s.f96808f6, new i2(org.bouncycastle.util.encoders.c.i(tVar.c())));
                    byteArrayOutputStream.write(m.this.b(cVar.c(this.f98208b).c()).getBytes());
                    byteArrayOutputStream.flush();
                    k f10 = new k(jVar).f(byteArrayOutputStream.toByteArray());
                    f10.c("Content-Type", "application/pkcs10");
                    f10.c(HttpHeaders.Names.CONTENT_TRANSFER_ENCODING, HttpHeaders.Values.BASE64);
                    f10.c("Content-Length", Long.toString((long) byteArrayOutputStream.size()));
                    return f10.b();
                }
            }
            throw new IOException("Source does not supply TLS unique.");
        }
    }

    static {
        HashSet hashSet = new HashSet();
        f98203i = hashSet;
        hashSet.add("cacerts");
        hashSet.add("simpleenroll");
        hashSet.add("simplereenroll");
        hashSet.add("fullcmc");
        hashSet.add("serverkeygen");
        hashSet.add("csrattrs");
    }

    m(String str, String str2, g gVar) {
        String str3;
        String l10 = l(str);
        if (str2 != null) {
            str3 = "https://" + l10 + "/.well-known/est/" + k(str2);
        } else {
            str3 = "https://" + l10 + "/.well-known/est";
        }
        this.f98205a = str3;
        this.f98206b = gVar;
    }

    /* access modifiers changed from: private */
    public String b(byte[] bArr) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        int i10 = 0;
        do {
            int i11 = i10 + 48;
            if (i11 < bArr.length) {
                printWriter.print(org.bouncycastle.util.encoders.c.j(bArr, i10, 48));
                i10 = i11;
            } else {
                printWriter.print(org.bouncycastle.util.encoders.c.j(bArr, i10, bArr.length - i10));
                i10 = bArr.length;
            }
            printWriter.print(10);
        } while (i10 < bArr.length);
        printWriter.flush();
        return stringWriter.toString();
    }

    public static X509CertificateHolder[] i(org.bouncycastle.util.s<X509CertificateHolder> sVar) {
        return j(sVar, (q<X509CertificateHolder>) null);
    }

    public static X509CertificateHolder[] j(org.bouncycastle.util.s<X509CertificateHolder> sVar, q<X509CertificateHolder> qVar) {
        Collection<X509CertificateHolder> b10 = sVar.b(qVar);
        return (X509CertificateHolder[]) b10.toArray(new X509CertificateHolder[b10.size()]);
    }

    private String k(String str) {
        while (str.endsWith(b.K) && str.length() > 0) {
            str = str.substring(0, str.length() - 1);
        }
        while (str.startsWith(b.K) && str.length() > 0) {
            str = str.substring(1);
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException("Label set but after trimming '/' is not zero length string.");
        } else if (!f98204j.matcher(str).matches()) {
            throw new IllegalArgumentException("Server path " + str + " contains invalid characters");
        } else if (!f98203i.contains(str)) {
            return str;
        } else {
            throw new IllegalArgumentException("Label " + str + " is a reserved path segment.");
        }
    }

    private String l(String str) {
        while (str.endsWith(b.K) && str.length() > 0) {
            try {
                str = str.substring(0, str.length() - 1);
            } catch (Exception e10) {
                if (e10 instanceof IllegalArgumentException) {
                    throw ((IllegalArgumentException) e10);
                }
                throw new IllegalArgumentException("Scheme and host is invalid: " + e10.getMessage(), e10);
            }
        }
        if (!str.contains("://")) {
            URL url = new URL("https://" + str);
            if (url.getPath().length() != 0) {
                if (!url.getPath().equals(b.K)) {
                    throw new IllegalArgumentException("Server contains path, must only be <dnsname/ipaddress>:port, a path of '/.well-known/est/<label>' will be added arbitrarily.");
                }
            }
            return str;
        }
        throw new IllegalArgumentException("Server contains scheme, must only be <dnsname/ipaddress>:port, https:// will be added arbitrarily.");
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x016f A[Catch:{ all -> 0x017c }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0172 A[Catch:{ all -> 0x017c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.bouncycastle.est.a c() throws org.bouncycastle.est.ESTException {
        /*
            r11 = this;
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch:{ all -> 0x0167 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0167 }
            r2.<init>()     // Catch:{ all -> 0x0167 }
            java.lang.String r3 = r11.f98205a     // Catch:{ all -> 0x0167 }
            r2.append(r3)     // Catch:{ all -> 0x0167 }
            java.lang.String r3 = "/cacerts"
            r2.append(r3)     // Catch:{ all -> 0x0167 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0167 }
            r1.<init>(r2)     // Catch:{ all -> 0x0167 }
            org.bouncycastle.est.g r2 = r11.f98206b     // Catch:{ all -> 0x0167 }
            org.bouncycastle.est.f r2 = r2.b()     // Catch:{ all -> 0x0167 }
            org.bouncycastle.est.k r3 = new org.bouncycastle.est.k     // Catch:{ all -> 0x0167 }
            java.lang.String r4 = "GET"
            r3.<init>(r4, r1)     // Catch:{ all -> 0x0167 }
            org.bouncycastle.est.k r3 = r3.d(r2)     // Catch:{ all -> 0x0167 }
            org.bouncycastle.est.j r7 = r3.b()     // Catch:{ all -> 0x0167 }
            org.bouncycastle.est.l r2 = r2.a(r7)     // Catch:{ all -> 0x0167 }
            int r3 = r2.l()     // Catch:{ all -> 0x0165 }
            r4 = 200(0xc8, float:2.8E-43)
            java.lang.String r10 = "Get CACerts: "
            if (r3 != r4) goto L_0x00fd
            org.bouncycastle.est.HttpUtil$Headers r3 = r2.g()     // Catch:{ all -> 0x0165 }
            java.lang.String r4 = "Content-Type"
            java.lang.String r3 = r3.h(r4)     // Catch:{ all -> 0x0165 }
            if (r3 == 0) goto L_0x00bc
            java.lang.String r4 = "application/pkcs7-mime"
            boolean r4 = r3.startsWith(r4)     // Catch:{ all -> 0x0165 }
            if (r4 != 0) goto L_0x0051
            goto L_0x00bc
        L_0x0051:
            java.lang.Long r3 = r2.e()     // Catch:{ all -> 0x008c }
            if (r3 == 0) goto L_0x0086
            java.lang.Long r3 = r2.e()     // Catch:{ all -> 0x008c }
            long r3 = r3.longValue()     // Catch:{ all -> 0x008c }
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x0086
            org.bouncycastle.asn1.s r3 = new org.bouncycastle.asn1.s     // Catch:{ all -> 0x008c }
            java.io.InputStream r4 = r2.i()     // Catch:{ all -> 0x008c }
            r3.<init>((java.io.InputStream) r4)     // Catch:{ all -> 0x008c }
            zn.a r4 = new zn.a     // Catch:{ all -> 0x008c }
            org.bouncycastle.asn1.c0 r3 = r3.r()     // Catch:{ all -> 0x008c }
            org.bouncycastle.asn1.f0 r3 = (org.bouncycastle.asn1.f0) r3     // Catch:{ all -> 0x008c }
            org.bouncycastle.asn1.cms.n r3 = org.bouncycastle.asn1.cms.n.L(r3)     // Catch:{ all -> 0x008c }
            r4.<init>((org.bouncycastle.asn1.cms.n) r3)     // Catch:{ all -> 0x008c }
            org.bouncycastle.util.s r3 = r4.b()     // Catch:{ all -> 0x008c }
            org.bouncycastle.util.s r4 = r4.a()     // Catch:{ all -> 0x008c }
            goto L_0x0088
        L_0x0086:
            r3 = r0
            r4 = r3
        L_0x0088:
            r5 = r3
            r6 = r4
            goto L_0x0107
        L_0x008c:
            r0 = move-exception
            org.bouncycastle.est.ESTException r3 = new org.bouncycastle.est.ESTException     // Catch:{ all -> 0x0165 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0165 }
            r4.<init>()     // Catch:{ all -> 0x0165 }
            java.lang.String r5 = "Decoding CACerts: "
            r4.append(r5)     // Catch:{ all -> 0x0165 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0165 }
            r4.append(r1)     // Catch:{ all -> 0x0165 }
            java.lang.String r1 = " "
            r4.append(r1)     // Catch:{ all -> 0x0165 }
            java.lang.String r1 = r0.getMessage()     // Catch:{ all -> 0x0165 }
            r4.append(r1)     // Catch:{ all -> 0x0165 }
            java.lang.String r1 = r4.toString()     // Catch:{ all -> 0x0165 }
            int r4 = r2.l()     // Catch:{ all -> 0x0165 }
            java.io.InputStream r5 = r2.i()     // Catch:{ all -> 0x0165 }
            r3.<init>(r1, r0, r4, r5)     // Catch:{ all -> 0x0165 }
            throw r3     // Catch:{ all -> 0x0165 }
        L_0x00bc:
            if (r3 == 0) goto L_0x00d0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0165 }
            r4.<init>()     // Catch:{ all -> 0x0165 }
            java.lang.String r5 = " got "
            r4.append(r5)     // Catch:{ all -> 0x0165 }
            r4.append(r3)     // Catch:{ all -> 0x0165 }
            java.lang.String r3 = r4.toString()     // Catch:{ all -> 0x0165 }
            goto L_0x00d2
        L_0x00d0:
            java.lang.String r3 = " but was not present."
        L_0x00d2:
            org.bouncycastle.est.ESTException r4 = new org.bouncycastle.est.ESTException     // Catch:{ all -> 0x0165 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0165 }
            r5.<init>()     // Catch:{ all -> 0x0165 }
            java.lang.String r6 = "Response : "
            r5.append(r6)     // Catch:{ all -> 0x0165 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0165 }
            r5.append(r1)     // Catch:{ all -> 0x0165 }
            java.lang.String r1 = "Expecting application/pkcs7-mime "
            r5.append(r1)     // Catch:{ all -> 0x0165 }
            r5.append(r3)     // Catch:{ all -> 0x0165 }
            java.lang.String r1 = r5.toString()     // Catch:{ all -> 0x0165 }
            int r3 = r2.l()     // Catch:{ all -> 0x0165 }
            java.io.InputStream r5 = r2.i()     // Catch:{ all -> 0x0165 }
            r4.<init>(r1, r0, r3, r5)     // Catch:{ all -> 0x0165 }
            throw r4     // Catch:{ all -> 0x0165 }
        L_0x00fd:
            int r3 = r2.l()     // Catch:{ all -> 0x0165 }
            r4 = 204(0xcc, float:2.86E-43)
            if (r3 != r4) goto L_0x0144
            r5 = r0
            r6 = r5
        L_0x0107:
            org.bouncycastle.est.a r3 = new org.bouncycastle.est.a     // Catch:{ all -> 0x0165 }
            org.bouncycastle.est.s r8 = r2.k()     // Catch:{ all -> 0x0165 }
            org.bouncycastle.est.g r4 = r11.f98206b     // Catch:{ all -> 0x0165 }
            boolean r9 = r4.a()     // Catch:{ all -> 0x0165 }
            r4 = r3
            r4.<init>(r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0165 }
            r2.d()     // Catch:{ Exception -> 0x011c }
            r4 = r0
            goto L_0x011d
        L_0x011c:
            r4 = move-exception
        L_0x011d:
            if (r4 == 0) goto L_0x0143
            boolean r3 = r4 instanceof org.bouncycastle.est.ESTException
            if (r3 == 0) goto L_0x0126
            org.bouncycastle.est.ESTException r4 = (org.bouncycastle.est.ESTException) r4
            throw r4
        L_0x0126:
            org.bouncycastle.est.ESTException r3 = new org.bouncycastle.est.ESTException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r10)
            java.lang.String r1 = r1.toString()
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            int r2 = r2.l()
            r3.<init>(r1, r4, r2, r0)
            throw r3
        L_0x0143:
            return r3
        L_0x0144:
            org.bouncycastle.est.ESTException r3 = new org.bouncycastle.est.ESTException     // Catch:{ all -> 0x0165 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0165 }
            r4.<init>()     // Catch:{ all -> 0x0165 }
            r4.append(r10)     // Catch:{ all -> 0x0165 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0165 }
            r4.append(r1)     // Catch:{ all -> 0x0165 }
            java.lang.String r1 = r4.toString()     // Catch:{ all -> 0x0165 }
            int r4 = r2.l()     // Catch:{ all -> 0x0165 }
            java.io.InputStream r5 = r2.i()     // Catch:{ all -> 0x0165 }
            r3.<init>(r1, r0, r4, r5)     // Catch:{ all -> 0x0165 }
            throw r3     // Catch:{ all -> 0x0165 }
        L_0x0165:
            r0 = move-exception
            goto L_0x016a
        L_0x0167:
            r1 = move-exception
            r2 = r0
            r0 = r1
        L_0x016a:
            boolean r1 = r0 instanceof org.bouncycastle.est.ESTException     // Catch:{ all -> 0x017c }
            if (r1 == 0) goto L_0x0172
            org.bouncycastle.est.ESTException r0 = (org.bouncycastle.est.ESTException) r0     // Catch:{ all -> 0x017c }
            throw r0     // Catch:{ all -> 0x017c }
        L_0x0172:
            org.bouncycastle.est.ESTException r1 = new org.bouncycastle.est.ESTException     // Catch:{ all -> 0x017c }
            java.lang.String r3 = r0.getMessage()     // Catch:{ all -> 0x017c }
            r1.<init>(r3, r0)     // Catch:{ all -> 0x017c }
            throw r1     // Catch:{ all -> 0x017c }
        L_0x017c:
            r0 = move-exception
            if (r2 == 0) goto L_0x0182
            r2.d()     // Catch:{ Exception -> 0x0182 }
        L_0x0182:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.est.m.c():org.bouncycastle.est.a");
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0103 A[Catch:{ all -> 0x0110 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0106 A[Catch:{ all -> 0x0110 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.bouncycastle.est.c d() throws org.bouncycastle.est.ESTException {
        /*
            r7 = this;
            org.bouncycastle.est.g r0 = r7.f98206b
            boolean r0 = r0.a()
            if (r0 == 0) goto L_0x0117
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch:{ all -> 0x00fb }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00fb }
            r2.<init>()     // Catch:{ all -> 0x00fb }
            java.lang.String r3 = r7.f98205a     // Catch:{ all -> 0x00fb }
            r2.append(r3)     // Catch:{ all -> 0x00fb }
            java.lang.String r3 = "/csrattrs"
            r2.append(r3)     // Catch:{ all -> 0x00fb }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x00fb }
            r1.<init>(r2)     // Catch:{ all -> 0x00fb }
            org.bouncycastle.est.g r2 = r7.f98206b     // Catch:{ all -> 0x00fb }
            org.bouncycastle.est.f r2 = r2.b()     // Catch:{ all -> 0x00fb }
            org.bouncycastle.est.k r3 = new org.bouncycastle.est.k     // Catch:{ all -> 0x00fb }
            java.lang.String r4 = "GET"
            r3.<init>(r4, r1)     // Catch:{ all -> 0x00fb }
            org.bouncycastle.est.k r3 = r3.d(r2)     // Catch:{ all -> 0x00fb }
            org.bouncycastle.est.j r3 = r3.b()     // Catch:{ all -> 0x00fb }
            org.bouncycastle.est.l r2 = r2.a(r3)     // Catch:{ all -> 0x00fb }
            int r4 = r2.l()     // Catch:{ all -> 0x00f9 }
            r5 = 200(0xc8, float:2.8E-43)
            if (r4 == r5) goto L_0x0072
            r1 = 204(0xcc, float:2.86E-43)
            if (r4 == r1) goto L_0x00a1
            r1 = 404(0x194, float:5.66E-43)
            if (r4 != r1) goto L_0x004b
            goto L_0x00a1
        L_0x004b:
            org.bouncycastle.est.ESTException r1 = new org.bouncycastle.est.ESTException     // Catch:{ all -> 0x00f9 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f9 }
            r4.<init>()     // Catch:{ all -> 0x00f9 }
            java.lang.String r5 = "CSR Attribute request: "
            r4.append(r5)     // Catch:{ all -> 0x00f9 }
            java.net.URL r3 = r3.f()     // Catch:{ all -> 0x00f9 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00f9 }
            r4.append(r3)     // Catch:{ all -> 0x00f9 }
            java.lang.String r3 = r4.toString()     // Catch:{ all -> 0x00f9 }
            int r4 = r2.l()     // Catch:{ all -> 0x00f9 }
            java.io.InputStream r5 = r2.i()     // Catch:{ all -> 0x00f9 }
            r1.<init>(r3, r0, r4, r5)     // Catch:{ all -> 0x00f9 }
            throw r1     // Catch:{ all -> 0x00f9 }
        L_0x0072:
            java.lang.Long r3 = r2.e()     // Catch:{ all -> 0x00c9 }
            if (r3 == 0) goto L_0x00a1
            java.lang.Long r3 = r2.e()     // Catch:{ all -> 0x00c9 }
            long r3 = r3.longValue()     // Catch:{ all -> 0x00c9 }
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x00a1
            org.bouncycastle.asn1.s r3 = new org.bouncycastle.asn1.s     // Catch:{ all -> 0x00c9 }
            java.io.InputStream r4 = r2.i()     // Catch:{ all -> 0x00c9 }
            r3.<init>((java.io.InputStream) r4)     // Catch:{ all -> 0x00c9 }
            org.bouncycastle.asn1.c0 r3 = r3.r()     // Catch:{ all -> 0x00c9 }
            org.bouncycastle.asn1.f0 r3 = org.bouncycastle.asn1.f0.a0(r3)     // Catch:{ all -> 0x00c9 }
            org.bouncycastle.est.b r4 = new org.bouncycastle.est.b     // Catch:{ all -> 0x00c9 }
            org.bouncycastle.asn1.est.b r3 = org.bouncycastle.asn1.est.b.K(r3)     // Catch:{ all -> 0x00c9 }
            r4.<init>((org.bouncycastle.asn1.est.b) r3)     // Catch:{ all -> 0x00c9 }
            goto L_0x00a2
        L_0x00a1:
            r4 = r0
        L_0x00a2:
            r2.d()     // Catch:{ Exception -> 0x00a7 }
            r1 = r0
            goto L_0x00a8
        L_0x00a7:
            r1 = move-exception
        L_0x00a8:
            if (r1 == 0) goto L_0x00bf
            boolean r3 = r1 instanceof org.bouncycastle.est.ESTException
            if (r3 == 0) goto L_0x00b1
            org.bouncycastle.est.ESTException r1 = (org.bouncycastle.est.ESTException) r1
            throw r1
        L_0x00b1:
            org.bouncycastle.est.ESTException r3 = new org.bouncycastle.est.ESTException
            java.lang.String r4 = r1.getMessage()
            int r2 = r2.l()
            r3.<init>(r4, r1, r2, r0)
            throw r3
        L_0x00bf:
            org.bouncycastle.est.c r0 = new org.bouncycastle.est.c
            org.bouncycastle.est.s r1 = r2.k()
            r0.<init>(r4, r1)
            return r0
        L_0x00c9:
            r0 = move-exception
            org.bouncycastle.est.ESTException r3 = new org.bouncycastle.est.ESTException     // Catch:{ all -> 0x00f9 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f9 }
            r4.<init>()     // Catch:{ all -> 0x00f9 }
            java.lang.String r5 = "Decoding CACerts: "
            r4.append(r5)     // Catch:{ all -> 0x00f9 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00f9 }
            r4.append(r1)     // Catch:{ all -> 0x00f9 }
            java.lang.String r1 = " "
            r4.append(r1)     // Catch:{ all -> 0x00f9 }
            java.lang.String r1 = r0.getMessage()     // Catch:{ all -> 0x00f9 }
            r4.append(r1)     // Catch:{ all -> 0x00f9 }
            java.lang.String r1 = r4.toString()     // Catch:{ all -> 0x00f9 }
            int r4 = r2.l()     // Catch:{ all -> 0x00f9 }
            java.io.InputStream r5 = r2.i()     // Catch:{ all -> 0x00f9 }
            r3.<init>(r1, r0, r4, r5)     // Catch:{ all -> 0x00f9 }
            throw r3     // Catch:{ all -> 0x00f9 }
        L_0x00f9:
            r0 = move-exception
            goto L_0x00fe
        L_0x00fb:
            r1 = move-exception
            r2 = r0
            r0 = r1
        L_0x00fe:
            boolean r1 = r0 instanceof org.bouncycastle.est.ESTException     // Catch:{ all -> 0x0110 }
            if (r1 == 0) goto L_0x0106
            org.bouncycastle.est.ESTException r0 = (org.bouncycastle.est.ESTException) r0     // Catch:{ all -> 0x0110 }
            throw r0     // Catch:{ all -> 0x0110 }
        L_0x0106:
            org.bouncycastle.est.ESTException r1 = new org.bouncycastle.est.ESTException     // Catch:{ all -> 0x0110 }
            java.lang.String r3 = r0.getMessage()     // Catch:{ all -> 0x0110 }
            r1.<init>(r3, r0)     // Catch:{ all -> 0x0110 }
            throw r1     // Catch:{ all -> 0x0110 }
        L_0x0110:
            r0 = move-exception
            if (r2 == 0) goto L_0x0116
            r2.d()     // Catch:{ Exception -> 0x0116 }
        L_0x0116:
            throw r0
        L_0x0117:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No trust anchors."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.est.m.d():org.bouncycastle.est.c");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x004a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x007d, code lost:
        throw new org.bouncycastle.est.ESTException("Unable to parse Retry-After header:" + r4.f().toString() + com.fasterxml.jackson.core.util.MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + r0.getMessage(), (java.lang.Throwable) null, r9.l(), r9.i());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
        r1 = new java.text.SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", java.util.Locale.US);
        r1.setTimeZone(java.util.TimeZone.getTimeZone("GMT"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003d, code lost:
        r2 = r1.parse(r0).getTime();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0023 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.bouncycastle.est.p e(org.bouncycastle.est.l r9) throws java.io.IOException {
        /*
            r8 = this;
            org.bouncycastle.est.j r4 = r9.j()
            int r0 = r9.l()
            r1 = 202(0xca, float:2.83E-43)
            r2 = 0
            if (r0 != r1) goto L_0x009d
            java.lang.String r0 = "Retry-After"
            java.lang.String r0 = r9.f(r0)
            if (r0 == 0) goto L_0x007e
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ NumberFormatException -> 0x0023 }
            long r0 = java.lang.Long.parseLong(r0)     // Catch:{ NumberFormatException -> 0x0023 }
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
            long r5 = r5 + r0
            r2 = r5
            goto L_0x003e
        L_0x0023:
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat     // Catch:{ Exception -> 0x004a }
            java.lang.String r3 = "EEE, dd MMM yyyy HH:mm:ss z"
            java.util.Locale r5 = java.util.Locale.US     // Catch:{ Exception -> 0x004a }
            r1.<init>(r3, r5)     // Catch:{ Exception -> 0x004a }
            java.lang.String r3 = "GMT"
            java.util.TimeZone r3 = java.util.TimeZone.getTimeZone(r3)     // Catch:{ Exception -> 0x004a }
            r1.setTimeZone(r3)     // Catch:{ Exception -> 0x004a }
            java.util.Date r0 = r1.parse(r0)     // Catch:{ Exception -> 0x004a }
            long r0 = r0.getTime()     // Catch:{ Exception -> 0x004a }
            r2 = r0
        L_0x003e:
            org.bouncycastle.est.p r6 = new org.bouncycastle.est.p
            r1 = 0
            org.bouncycastle.est.s r5 = r9.k()
            r0 = r6
            r0.<init>(r1, r2, r4, r5)
            return r6
        L_0x004a:
            r0 = move-exception
            org.bouncycastle.est.ESTException r1 = new org.bouncycastle.est.ESTException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Unable to parse Retry-After header:"
            r3.append(r5)
            java.net.URL r4 = r4.f()
            java.lang.String r4 = r4.toString()
            r3.append(r4)
            java.lang.String r4 = " "
            r3.append(r4)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            int r3 = r9.l()
            java.io.InputStream r9 = r9.i()
            r1.<init>(r0, r2, r3, r9)
            throw r1
        L_0x007e:
            org.bouncycastle.est.ESTException r9 = new org.bouncycastle.est.ESTException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Got Status 202 but not Retry-After header from: "
            r0.append(r1)
            java.net.URL r1 = r4.f()
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L_0x009d:
            int r0 = r9.l()
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L_0x00dc
            org.bouncycastle.asn1.s r0 = new org.bouncycastle.asn1.s
            java.io.InputStream r1 = r9.i()
            r0.<init>((java.io.InputStream) r1)
            zn.a r1 = new zn.a     // Catch:{ CMCException -> 0x00cd }
            org.bouncycastle.asn1.c0 r0 = r0.r()     // Catch:{ CMCException -> 0x00cd }
            org.bouncycastle.asn1.cms.n r0 = org.bouncycastle.asn1.cms.n.L(r0)     // Catch:{ CMCException -> 0x00cd }
            r1.<init>((org.bouncycastle.asn1.cms.n) r0)     // Catch:{ CMCException -> 0x00cd }
            org.bouncycastle.util.s r3 = r1.b()
            org.bouncycastle.est.p r0 = new org.bouncycastle.est.p
            r4 = -1
            r6 = 0
            org.bouncycastle.est.s r7 = r9.k()
            r2 = r0
            r2.<init>(r3, r4, r6, r7)
            return r0
        L_0x00cd:
            r9 = move-exception
            org.bouncycastle.est.ESTException r0 = new org.bouncycastle.est.ESTException
            java.lang.String r1 = r9.getMessage()
            java.lang.Throwable r9 = r9.getCause()
            r0.<init>(r1, r9)
            throw r0
        L_0x00dc:
            org.bouncycastle.est.ESTException r0 = new org.bouncycastle.est.ESTException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Simple Enroll: "
            r1.append(r3)
            java.net.URL r3 = r4.f()
            java.lang.String r3 = r3.toString()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            int r3 = r9.l()
            java.io.InputStream r9 = r9.i()
            r0.<init>(r1, r2, r3, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.est.m.e(org.bouncycastle.est.l):org.bouncycastle.est.p");
    }

    public p f(p pVar) throws Exception {
        if (this.f98206b.a()) {
            l lVar = null;
            try {
                f b10 = this.f98206b.b();
                l a10 = b10.a(new k(pVar.c()).d(b10).b());
                p e10 = e(a10);
                if (a10 != null) {
                    a10.d();
                }
                return e10;
            } catch (Throwable th2) {
                if (lVar != null) {
                    lVar.d();
                }
                throw th2;
            }
        } else {
            throw new IllegalStateException("No trust anchors.");
        }
    }

    public p g(boolean z10, org.bouncycastle.pkcs.b bVar, e eVar) throws IOException {
        if (this.f98206b.a()) {
            l lVar = null;
            try {
                byte[] bytes = b(bVar.c()).getBytes();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f98205a);
                sb2.append(z10 ? f98199e : f98198d);
                URL url = new URL(sb2.toString());
                f b10 = this.f98206b.b();
                k d10 = new k("POST", url).f(bytes).d(b10);
                d10.a("Content-Type", "application/pkcs10");
                d10.a("Content-Length", "" + bytes.length);
                d10.a(HttpHeaders.Names.CONTENT_TRANSFER_ENCODING, HttpHeaders.Values.BASE64);
                if (eVar != null) {
                    eVar.a(d10);
                }
                l a10 = b10.a(d10.b());
                p e10 = e(a10);
                if (a10 != null) {
                    a10.d();
                }
                return e10;
            } catch (Throwable th2) {
                if (lVar != null) {
                    lVar.d();
                }
                throw th2;
            }
        } else {
            throw new IllegalStateException("No trust anchors.");
        }
    }

    public p h(boolean z10, c cVar, f fVar, e eVar) throws IOException {
        if (this.f98206b.a()) {
            l lVar = null;
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f98205a);
                sb2.append(z10 ? f98199e : f98198d);
                URL url = new URL(sb2.toString());
                f b10 = this.f98206b.b();
                k e10 = new k("POST", url).d(b10).e(new a(cVar, fVar));
                if (eVar != null) {
                    eVar.a(e10);
                }
                l a10 = b10.a(e10.b());
                p e11 = e(a10);
                if (a10 != null) {
                    a10.d();
                }
                return e11;
            } catch (Throwable th2) {
                if (lVar != null) {
                    lVar.d();
                }
                throw th2;
            }
        } else {
            throw new IllegalStateException("No trust anchors.");
        }
    }
}
