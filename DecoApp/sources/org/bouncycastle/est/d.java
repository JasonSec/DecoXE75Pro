package org.bouncycastle.est;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

class d extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    protected final InputStream f98108a;

    /* renamed from: b  reason: collision with root package name */
    protected final byte[] f98109b = new byte[1024];

    /* renamed from: c  reason: collision with root package name */
    protected final byte[] f98110c = new byte[768];

    /* renamed from: d  reason: collision with root package name */
    protected final OutputStream f98111d;

    /* renamed from: e  reason: collision with root package name */
    protected final Long f98112e;

    /* renamed from: f  reason: collision with root package name */
    protected int f98113f;

    /* renamed from: g  reason: collision with root package name */
    protected int f98114g;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f98115h;

    /* renamed from: i  reason: collision with root package name */
    protected long f98116i;

    class a extends OutputStream {
        a() {
        }

        public void write(int i10) throws IOException {
            d dVar = d.this;
            byte[] bArr = dVar.f98110c;
            int i11 = dVar.f98114g;
            dVar.f98114g = i11 + 1;
            bArr[i11] = (byte) i10;
        }
    }

    public d(InputStream inputStream, Long l10) {
        this.f98108a = inputStream;
        this.f98111d = new a();
        this.f98112e = l10;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0054 A[SYNTHETIC, Splitter:B:21:0x0054] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x007a A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int a() throws java.io.IOException {
        /*
            r11 = this;
            long r0 = r11.f98116i
            java.lang.Long r2 = r11.f98112e
            long r2 = r2.longValue()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = -1
            if (r0 < 0) goto L_0x000e
            return r1
        L_0x000e:
            r0 = 0
            r2 = r0
        L_0x0010:
            java.io.InputStream r3 = r11.f98108a
            int r3 = r3.read()
            r4 = 33
            r5 = 10
            r6 = 1
            if (r3 >= r4) goto L_0x002d
            r4 = 13
            if (r3 == r4) goto L_0x002d
            if (r3 != r5) goto L_0x0025
            goto L_0x002d
        L_0x0025:
            if (r3 < 0) goto L_0x003d
            long r8 = r11.f98116i
            long r8 = r8 + r6
            r11.f98116i = r8
            goto L_0x003d
        L_0x002d:
            byte[] r4 = r11.f98109b
            int r8 = r4.length
            if (r2 >= r8) goto L_0x007a
            int r8 = r2 + 1
            byte r9 = (byte) r3
            r4[r2] = r9
            long r9 = r11.f98116i
            long r9 = r9 + r6
            r11.f98116i = r9
            r2 = r8
        L_0x003d:
            if (r3 <= r1) goto L_0x0052
            byte[] r4 = r11.f98109b
            int r4 = r4.length
            if (r2 >= r4) goto L_0x0052
            if (r3 == r5) goto L_0x0052
            long r4 = r11.f98116i
            java.lang.Long r6 = r11.f98112e
            long r6 = r6.longValue()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L_0x0010
        L_0x0052:
            if (r2 <= 0) goto L_0x0074
            byte[] r1 = r11.f98109b     // Catch:{ Exception -> 0x005c }
            java.io.OutputStream r3 = r11.f98111d     // Catch:{ Exception -> 0x005c }
            org.bouncycastle.util.encoders.c.b(r1, r0, r2, r3)     // Catch:{ Exception -> 0x005c }
            goto L_0x0077
        L_0x005c:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Decode Base64 Content-Transfer-Encoding: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0074:
            if (r3 != r1) goto L_0x0077
            return r1
        L_0x0077:
            int r0 = r11.f98114g
            return r0
        L_0x007a:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Content Transfer Encoding, base64 line length > 1024"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.est.d.a():int");
    }

    public void close() throws IOException {
        this.f98108a.close();
    }

    public int read() throws IOException {
        if (this.f98113f == this.f98114g) {
            this.f98113f = 0;
            this.f98114g = 0;
            int a10 = a();
            if (a10 == -1) {
                return a10;
            }
        }
        byte[] bArr = this.f98110c;
        int i10 = this.f98113f;
        this.f98113f = i10 + 1;
        return bArr[i10] & 255;
    }
}
