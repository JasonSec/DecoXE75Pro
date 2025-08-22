package org.bouncycastle.est;

import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceSettingInputFragment;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import org.bouncycastle.est.HttpUtil;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.p;

public class l {

    /* renamed from: l  reason: collision with root package name */
    private static final Long f98179l = 0L;

    /* renamed from: a  reason: collision with root package name */
    private final j f98180a;

    /* renamed from: b  reason: collision with root package name */
    private final HttpUtil.Headers f98181b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f98182c;

    /* renamed from: d  reason: collision with root package name */
    private final s f98183d;

    /* renamed from: e  reason: collision with root package name */
    private String f98184e;

    /* renamed from: f  reason: collision with root package name */
    private int f98185f;

    /* renamed from: g  reason: collision with root package name */
    private String f98186g;

    /* renamed from: h  reason: collision with root package name */
    private InputStream f98187h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public Long f98188i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public long f98189j = 0;

    /* renamed from: k  reason: collision with root package name */
    private Long f98190k;

    class a extends InputStream {
        a() {
        }

        public int read() throws IOException {
            return -1;
        }
    }

    class b extends InputStream {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InputStream f98192a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Long f98193b;

        b(InputStream inputStream, Long l10) {
            this.f98192a = inputStream;
            this.f98193b = l10;
        }

        public void close() throws IOException {
            if (l.this.f98188i != null && l.this.f98188i.longValue() - 1 > l.this.f98189j) {
                throw new IOException("Stream closed before limit fully read, Read: " + l.this.f98189j + " ContentLength: " + l.this.f98188i);
            } else if (this.f98192a.available() <= 0) {
                this.f98192a.close();
            } else {
                throw new IOException("Stream closed with extra content in pipe that exceeds content length.");
            }
        }

        public int read() throws IOException {
            int read = this.f98192a.read();
            if (read > -1) {
                l.b(l.this);
                if (this.f98193b != null && l.this.f98189j >= this.f98193b.longValue()) {
                    throw new IOException("Absolute Read Limit exceeded: " + this.f98193b);
                }
            }
            return read;
        }
    }

    private class c extends InputStream {

        /* renamed from: a  reason: collision with root package name */
        private final InputStream f98195a;

        private c(InputStream inputStream) {
            this.f98195a = inputStream;
        }

        /* synthetic */ c(l lVar, InputStream inputStream, a aVar) {
            this(inputStream);
        }

        public int available() throws IOException {
            return this.f98195a.available();
        }

        public void close() throws IOException {
            this.f98195a.close();
        }

        public int read() throws IOException {
            return this.f98195a.read();
        }
    }

    public l(j jVar, s sVar) throws IOException {
        this.f98180a = jVar;
        this.f98183d = sVar;
        if (sVar instanceof r) {
            this.f98190k = ((r) sVar).b();
        }
        Set<String> b10 = p.b("org.bouncycastle.debug.est");
        this.f98187h = (b10.contains(VoiceSettingInputFragment.f69184y2) || b10.contains("all")) ? new c(this, sVar.getInputStream(), (a) null) : sVar.getInputStream();
        this.f98181b = new HttpUtil.Headers();
        this.f98182c = new byte[1024];
        n();
    }

    static /* synthetic */ long b(l lVar) {
        long j10 = lVar.f98189j;
        lVar.f98189j = 1 + j10;
        return j10;
    }

    private void n() throws IOException {
        this.f98184e = o(' ');
        this.f98185f = Integer.parseInt(o(' '));
        this.f98186g = o(10);
        while (true) {
            String o10 = o(10);
            if (o10.length() <= 0) {
                break;
            }
            int indexOf = o10.indexOf(58);
            if (indexOf > -1) {
                this.f98181b.e(Strings.k(o10.substring(0, indexOf).trim()), o10.substring(indexOf + 1).trim());
            }
        }
        Long e10 = e();
        this.f98188i = e10;
        int i10 = this.f98185f;
        if (i10 == 204 || i10 == 202) {
            if (e10 == null) {
                this.f98188i = 0L;
            } else if (i10 == 204 && e10.longValue() > 0) {
                throw new IOException("Got HTTP status 204 but Content-length > 0.");
            }
        }
        Long l10 = this.f98188i;
        if (l10 != null) {
            if (l10.equals(f98179l)) {
                this.f98187h = new a();
            }
            if (this.f98188i.longValue() < 0) {
                throw new IOException("Server returned negative content length: " + this.f98190k);
            } else if (this.f98190k == null || this.f98188i.longValue() < this.f98190k.longValue()) {
                this.f98187h = p(this.f98187h, this.f98190k);
                if (HttpHeaders.Values.BASE64.equalsIgnoreCase(f("content-transfer-encoding"))) {
                    this.f98187h = new d(this.f98187h, e());
                }
            } else {
                throw new IOException("Content length longer than absolute read limit: " + this.f98190k + " Content-Length: " + this.f98188i);
            }
        } else {
            throw new IOException("No Content-length header.");
        }
    }

    public void d() throws IOException {
        InputStream inputStream = this.f98187h;
        if (inputStream != null) {
            inputStream.close();
        }
        this.f98183d.close();
    }

    public Long e() {
        String h10 = this.f98181b.h("Content-Length");
        if (h10 == null) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(h10));
        } catch (RuntimeException e10) {
            throw new RuntimeException("Content Length: '" + h10 + "' invalid. " + e10.getMessage());
        }
    }

    public String f(String str) {
        return this.f98181b.h(str);
    }

    public HttpUtil.Headers g() {
        return this.f98181b;
    }

    public String h() {
        return this.f98184e;
    }

    public InputStream i() {
        return this.f98187h;
    }

    public j j() {
        return this.f98180a;
    }

    public s k() {
        return this.f98183d;
    }

    public int l() {
        return this.f98185f;
    }

    public String m() {
        return this.f98186g;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x001c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String o(char r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = r0
        L_0x0002:
            java.io.InputStream r2 = r6.f98187h
            int r2 = r2.read()
            byte[] r3 = r6.f98182c
            int r4 = r1 + 1
            byte r5 = (byte) r2
            r3[r1] = r5
            int r1 = r3.length
            if (r4 >= r1) goto L_0x002c
            r1 = -1
            if (r2 == r7) goto L_0x001a
            if (r2 > r1) goto L_0x0018
            goto L_0x001a
        L_0x0018:
            r1 = r4
            goto L_0x0002
        L_0x001a:
            if (r2 == r1) goto L_0x0026
            java.lang.String r7 = new java.lang.String
            r7.<init>(r3, r0, r4)
            java.lang.String r7 = r7.trim()
            return r7
        L_0x0026:
            java.io.EOFException r7 = new java.io.EOFException
            r7.<init>()
            throw r7
        L_0x002c:
            java.io.IOException r7 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Server sent line > "
            r0.append(r1)
            byte[] r1 = r6.f98182c
            int r1 = r1.length
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.est.l.o(char):java.lang.String");
    }

    /* access modifiers changed from: protected */
    public InputStream p(InputStream inputStream, Long l10) {
        return new b(inputStream, l10);
    }
}
