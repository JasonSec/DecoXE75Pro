package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.openssl.i;
import org.bouncycastle.util.encoders.c;

class b {

    /* renamed from: a  reason: collision with root package name */
    private final C0638b[] f99100a;

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.x509.b$b  reason: collision with other inner class name */
    private class C0638b {

        /* renamed from: a  reason: collision with root package name */
        private final String f99101a;

        /* renamed from: b  reason: collision with root package name */
        private final String f99102b;

        private C0638b(String str) {
            this.f99101a = "-----BEGIN " + str + "-----";
            this.f99102b = "-----END " + str + "-----";
        }

        public boolean a(String str) {
            return str.startsWith(this.f99102b);
        }

        public boolean b(String str) {
            return str.startsWith(this.f99101a);
        }
    }

    b(String str) {
        this.f99100a = new C0638b[]{new C0638b(str), new C0638b("X509 " + str), new C0638b(i.f100904j)};
    }

    private C0638b a(String str) {
        C0638b bVar;
        int i10 = 0;
        while (true) {
            C0638b[] bVarArr = this.f99100a;
            if (i10 == bVarArr.length) {
                return null;
            }
            bVar = bVarArr[i10];
            if (bVar.b(str) || bVar.a(str)) {
                return bVar;
            }
            i10++;
        }
        return bVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String b(java.io.InputStream r6) throws java.io.IOException {
        /*
            r5 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
        L_0x0005:
            int r1 = r6.read()
            r2 = 10
            r3 = 13
            if (r1 == r3) goto L_0x0018
            if (r1 == r2) goto L_0x0018
            if (r1 < 0) goto L_0x0018
            char r1 = (char) r1
            r0.append(r1)
            goto L_0x0005
        L_0x0018:
            if (r1 < 0) goto L_0x0020
            int r4 = r0.length()
            if (r4 == 0) goto L_0x0005
        L_0x0020:
            if (r1 >= 0) goto L_0x002f
            int r6 = r0.length()
            if (r6 != 0) goto L_0x002a
            r6 = 0
            return r6
        L_0x002a:
            java.lang.String r6 = r0.toString()
            return r6
        L_0x002f:
            if (r1 != r3) goto L_0x0043
            r1 = 1
            r6.mark(r1)
            int r3 = r6.read()
            if (r3 != r2) goto L_0x003e
            r6.mark(r1)
        L_0x003e:
            if (r3 <= 0) goto L_0x0043
            r6.reset()
        L_0x0043:
            java.lang.String r6 = r0.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.b.b(java.io.InputStream):java.lang.String");
    }

    /* access modifiers changed from: package-private */
    public f0 c(InputStream inputStream, boolean z10) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        C0638b bVar = null;
        while (bVar == null) {
            String b10 = b(inputStream);
            if (b10 == null) {
                break;
            }
            bVar = a(b10);
            if (bVar != null && !bVar.b(b10)) {
                throw new IOException("malformed PEM data: found footer where header was expected");
            }
        }
        if (bVar != null) {
            C0638b bVar2 = null;
            while (bVar2 == null) {
                String b11 = b(inputStream);
                if (b11 == null) {
                    break;
                }
                bVar2 = a(b11);
                if (bVar2 == null) {
                    stringBuffer.append(b11);
                } else if (!bVar.a(b11)) {
                    throw new IOException("malformed PEM data: header/footer mismatch");
                }
            }
            if (bVar2 == null) {
                throw new IOException("malformed PEM data: no footer found");
            } else if (stringBuffer.length() == 0) {
                return null;
            } else {
                try {
                    return f0.a0(c.c(stringBuffer.toString()));
                } catch (Exception unused) {
                    throw new IOException("malformed PEM data encountered");
                }
            }
        } else if (!z10) {
            return null;
        } else {
            throw new IOException("malformed PEM data: no header found");
        }
    }
}
