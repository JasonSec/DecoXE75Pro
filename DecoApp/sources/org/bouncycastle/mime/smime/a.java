package org.bouncycastle.mime.smime;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.io.OutputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.d;
import org.bouncycastle.cms.n1;
import org.bouncycastle.cms.w1;
import org.bouncycastle.cms.z;
import org.bouncycastle.mime.MimeIOException;
import org.bouncycastle.mime.e;
import org.bouncycastle.mime.m;
import org.bouncycastle.operator.d0;
import org.bouncycastle.util.Strings;

public class a extends m {

    /* renamed from: b  reason: collision with root package name */
    private final z f100462b;

    /* renamed from: c  reason: collision with root package name */
    private final d0 f100463c;

    /* renamed from: d  reason: collision with root package name */
    private final OutputStream f100464d;

    /* renamed from: e  reason: collision with root package name */
    private final String f100465e;

    public static class b {

        /* renamed from: d  reason: collision with root package name */
        private static final String[] f100466d = {"Content-Type", "Content-Disposition", HttpHeaders.Names.CONTENT_TRANSFER_ENCODING, "Content-Description"};

        /* renamed from: e  reason: collision with root package name */
        private static final String[] f100467e = {"application/pkcs7-mime; name=\"smime.p7m\"; smime-type=enveloped-data", "attachment; filename=\"smime.p7m\"", HttpHeaders.Values.BASE64, "S/MIME Encrypted Message"};
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final z f100468a = new z();
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final Map<String, String> f100469b = new LinkedHashMap();

        /* renamed from: c  reason: collision with root package name */
        String f100470c = HttpHeaders.Values.BASE64;

        public b() {
            int i10 = 0;
            while (true) {
                String[] strArr = f100466d;
                if (i10 != strArr.length) {
                    this.f100469b.put(strArr[i10], f100467e[i10]);
                    i10++;
                } else {
                    return;
                }
            }
        }

        public b c(w1 w1Var) {
            this.f100468a.a(w1Var);
            return this;
        }

        public a d(OutputStream outputStream, d0 d0Var) {
            return new a(this, d0Var, g.b(outputStream));
        }

        public b e(int i10) {
            this.f100468a.k(i10);
            return this;
        }

        public b f(n1 n1Var) {
            this.f100468a.b(n1Var);
            return this;
        }

        public b g(d dVar) {
            this.f100468a.c(dVar);
            return this;
        }

        public b h(String str, String str2) {
            this.f100469b.put(str, str2);
            return this;
        }
    }

    private class c extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        private final OutputStream f100471a;

        /* renamed from: b  reason: collision with root package name */
        private final OutputStream f100472b;

        c(OutputStream outputStream, OutputStream outputStream2) {
            this.f100471a = outputStream;
            this.f100472b = outputStream2;
        }

        public void close() throws IOException {
            this.f100471a.close();
            OutputStream outputStream = this.f100472b;
            if (outputStream != null) {
                outputStream.close();
            }
        }

        public void write(int i10) throws IOException {
            this.f100471a.write(i10);
        }

        public void write(byte[] bArr) throws IOException {
            this.f100471a.write(bArr);
        }

        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f100471a.write(bArr, i10, i11);
        }
    }

    private a(b bVar, d0 d0Var, OutputStream outputStream) {
        super(new e(m.c(bVar.f100469b), bVar.f100470c));
        this.f100462b = bVar.f100468a;
        this.f100465e = bVar.f100470c;
        this.f100463c = d0Var;
        this.f100464d = outputStream;
    }

    public OutputStream a() throws IOException {
        this.f100461a.d(this.f100464d);
        this.f100464d.write(Strings.i("\r\n"));
        try {
            OutputStream outputStream = this.f100464d;
            if (HttpHeaders.Values.BASE64.equals(this.f100465e)) {
                outputStream = new org.bouncycastle.mime.encoding.b(outputStream);
            }
            return new c(this.f100462b.g(g.c(outputStream), this.f100463c), outputStream);
        } catch (CMSException e10) {
            throw new MimeIOException(e10.getMessage(), e10);
        }
    }
}
