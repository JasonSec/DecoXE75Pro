package org.bouncycastle.mime.smime;

import io.netty.handler.codec.http.HttpHeaders;
import io.netty.util.internal.StringUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.b2;
import org.bouncycastle.cms.o0;
import org.bouncycastle.mime.e;
import org.bouncycastle.mime.m;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.s;

public class b extends m {

    /* renamed from: f  reason: collision with root package name */
    public static final Map f100474f;

    /* renamed from: g  reason: collision with root package name */
    public static final Map f100475g;

    /* renamed from: h  reason: collision with root package name */
    public static final Map f100476h;

    /* renamed from: b  reason: collision with root package name */
    private final o0 f100477b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final String f100478c;

    /* renamed from: d  reason: collision with root package name */
    private final OutputStream f100479d;

    /* renamed from: e  reason: collision with root package name */
    private final String f100480e;

    /* renamed from: org.bouncycastle.mime.smime.b$b  reason: collision with other inner class name */
    public static class C0672b {

        /* renamed from: f  reason: collision with root package name */
        private static final String[] f100481f = {"Content-Type"};

        /* renamed from: g  reason: collision with root package name */
        private static final String[] f100482g = {"multipart/signed; protocol=\"application/pkcs7-signature\""};

        /* renamed from: h  reason: collision with root package name */
        private static final String[] f100483h = {"Content-Type", "Content-Disposition", HttpHeaders.Names.CONTENT_TRANSFER_ENCODING, "Content-Description"};

        /* renamed from: i  reason: collision with root package name */
        private static final String[] f100484i = {"application/pkcs7-mime; name=\"smime.p7m\"; smime-type=enveloped-data", "attachment; filename=\"smime.p7m\"", HttpHeaders.Values.BASE64, "S/MIME Signed Message"};
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final o0 f100485a;

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, String> f100486b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f100487c;

        /* renamed from: d  reason: collision with root package name */
        private final Map f100488d;

        /* renamed from: e  reason: collision with root package name */
        String f100489e;

        public C0672b() {
            this(false);
        }

        public C0672b(boolean z10) {
            this.f100485a = new o0();
            this.f100486b = new LinkedHashMap();
            this.f100488d = b.f100476h;
            this.f100489e = HttpHeaders.Values.BASE64;
            this.f100487c = z10;
        }

        private void b(StringBuffer stringBuffer, String str) {
            stringBuffer.append(";\r\n\tboundary=\"");
            stringBuffer.append(str);
            stringBuffer.append("\"");
        }

        private void e(StringBuffer stringBuffer, List list) {
            Iterator it2 = list.iterator();
            TreeSet<String> treeSet = new TreeSet<>();
            while (it2.hasNext()) {
                String str = (String) this.f100488d.get(((org.bouncycastle.asn1.x509.b) it2.next()).J());
                if (str == null) {
                    str = "unknown";
                }
                treeSet.add(str);
            }
            int i10 = 0;
            for (String str2 : treeSet) {
                if (i10 == 0) {
                    stringBuffer.append(treeSet.size() != 1 ? "; micalg=\"" : "; micalg=");
                } else {
                    stringBuffer.append(StringUtil.COMMA);
                }
                stringBuffer.append(str2);
                i10++;
            }
            if (i10 != 0 && treeSet.size() != 1) {
                stringBuffer.append('\"');
            }
        }

        private String h() {
            SecureRandom secureRandom = new SecureRandom();
            return "==" + new BigInteger(180, secureRandom).setBit(179).toString(16) + "=";
        }

        public C0672b c(X509CertificateHolder x509CertificateHolder) throws CMSException {
            this.f100485a.e(x509CertificateHolder);
            return this;
        }

        public C0672b d(s sVar) throws CMSException {
            this.f100485a.f(sVar);
            return this;
        }

        public C0672b f(b2 b2Var) {
            this.f100485a.i(b2Var);
            return this;
        }

        public b g(OutputStream outputStream) {
            String str;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i10 = 0;
            if (!this.f100487c) {
                str = h();
                StringBuffer stringBuffer = new StringBuffer(f100482g[0]);
                e(stringBuffer, this.f100485a.o());
                b(stringBuffer, str);
                linkedHashMap.put(f100481f[0], stringBuffer.toString());
                int i11 = 1;
                while (true) {
                    String[] strArr = f100481f;
                    if (i11 >= strArr.length) {
                        break;
                    }
                    linkedHashMap.put(strArr[i11], f100482g[i11]);
                    i11++;
                }
            } else {
                while (true) {
                    String[] strArr2 = f100483h;
                    if (i10 == strArr2.length) {
                        break;
                    }
                    linkedHashMap.put(strArr2[i10], f100484i[i10]);
                    i10++;
                }
                str = null;
            }
            String str2 = str;
            for (Map.Entry next : this.f100486b.entrySet()) {
                linkedHashMap.put((String) next.getKey(), (String) next.getValue());
            }
            return new b(this, linkedHashMap, str2, g.b(outputStream));
        }

        public C0672b i(String str, String str2) {
            this.f100486b.put(str, str2);
            return this;
        }
    }

    private class c extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private final OutputStream f100490a;

        /* renamed from: b  reason: collision with root package name */
        private final OutputStream f100491b;

        /* renamed from: c  reason: collision with root package name */
        private final ByteArrayOutputStream f100492c;

        /* renamed from: d  reason: collision with root package name */
        private final OutputStream f100493d;

        c(OutputStream outputStream, OutputStream outputStream2, ByteArrayOutputStream byteArrayOutputStream, OutputStream outputStream3) {
            this.f100490a = outputStream;
            this.f100491b = outputStream2;
            this.f100492c = byteArrayOutputStream;
            this.f100493d = outputStream3;
        }

        public void close() throws IOException {
            if (b.this.f100478c != null) {
                this.f100490a.close();
                this.f100491b.write(Strings.i("\r\n--"));
                this.f100491b.write(Strings.i(b.this.f100478c));
                this.f100491b.write(Strings.i("\r\n"));
                this.f100491b.write(Strings.i("Content-Type: application/pkcs7-signature; name=\"smime.p7s\"\r\n"));
                this.f100491b.write(Strings.i("Content-Transfer-Encoding: base64\r\n"));
                this.f100491b.write(Strings.i("Content-Disposition: attachment; filename=\"smime.p7s\"\r\n"));
                this.f100491b.write(Strings.i("\r\n"));
                OutputStream outputStream = this.f100493d;
                if (outputStream != null) {
                    outputStream.close();
                }
                this.f100491b.write(this.f100492c.toByteArray());
                this.f100491b.write(Strings.i("\r\n--"));
                this.f100491b.write(Strings.i(b.this.f100478c));
                this.f100491b.write(Strings.i("--\r\n"));
            }
            OutputStream outputStream2 = this.f100491b;
            if (outputStream2 != null) {
                outputStream2.close();
            }
        }

        public void write(int i10) throws IOException {
            this.f100490a.write(i10);
        }

        public void write(byte[] bArr) throws IOException {
            this.f100490a.write(bArr);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f100490a.write(bArr, i10, i11);
        }
    }

    static {
        HashMap hashMap = new HashMap();
        y yVar = org.bouncycastle.cms.c.f21807e0;
        hashMap.put(yVar, "md5");
        y yVar2 = org.bouncycastle.cms.c.Z;
        hashMap.put(yVar2, "sha-1");
        y yVar3 = org.bouncycastle.cms.c.f21799a0;
        hashMap.put(yVar3, "sha-224");
        y yVar4 = org.bouncycastle.cms.c.f21801b0;
        hashMap.put(yVar4, "sha-256");
        y yVar5 = org.bouncycastle.cms.c.f21803c0;
        hashMap.put(yVar5, "sha-384");
        y yVar6 = org.bouncycastle.cms.c.f21805d0;
        hashMap.put(yVar6, "sha-512");
        y yVar7 = org.bouncycastle.cms.c.f21809f0;
        hashMap.put(yVar7, "gostr3411-94");
        y yVar8 = org.bouncycastle.cms.c.f21811g0;
        hashMap.put(yVar8, "gostr3411-2012-256");
        y yVar9 = org.bouncycastle.cms.c.f21813h0;
        hashMap.put(yVar9, "gostr3411-2012-512");
        Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
        f100475g = unmodifiableMap;
        HashMap hashMap2 = new HashMap();
        hashMap2.put(yVar, "md5");
        hashMap2.put(yVar2, "sha1");
        hashMap2.put(yVar3, "sha224");
        hashMap2.put(yVar4, "sha256");
        hashMap2.put(yVar5, "sha384");
        hashMap2.put(yVar6, "sha512");
        hashMap2.put(yVar7, "gostr3411-94");
        hashMap2.put(yVar8, "gostr3411-2012-256");
        hashMap2.put(yVar9, "gostr3411-2012-512");
        f100474f = Collections.unmodifiableMap(hashMap2);
        f100476h = unmodifiableMap;
    }

    private b(C0672b bVar, Map<String, String> map, String str, OutputStream outputStream) {
        super(new e(m.c(map), bVar.f100489e));
        this.f100477b = bVar.f100485a;
        this.f100480e = bVar.f100489e;
        this.f100478c = str;
        this.f100479d = outputStream;
    }

    public OutputStream a() throws IOException {
        this.f100461a.d(this.f100479d);
        this.f100479d.write(Strings.i("\r\n"));
        if (this.f100478c == null) {
            return null;
        }
        this.f100479d.write(Strings.i("This is an S/MIME signed message\r\n"));
        this.f100479d.write(Strings.i("\r\n--"));
        this.f100479d.write(Strings.i(this.f100478c));
        this.f100479d.write(Strings.i("\r\n"));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        org.bouncycastle.mime.encoding.b bVar = new org.bouncycastle.mime.encoding.b(byteArrayOutputStream);
        return new c(this.f100477b.r(bVar, false, g.c(this.f100479d)), this.f100479d, byteArrayOutputStream, bVar);
    }
}
