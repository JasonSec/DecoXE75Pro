package okhttp3.internal.http2;

import androidx.webkit.ProxyConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.ByteString;
import okio.c;
import okio.e;
import okio.o;
import okio.y;
import pe.h;

final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final int f93730a = 15;

    /* renamed from: b  reason: collision with root package name */
    private static final int f93731b = 31;

    /* renamed from: c  reason: collision with root package name */
    private static final int f93732c = 63;

    /* renamed from: d  reason: collision with root package name */
    private static final int f93733d = 127;

    /* renamed from: e  reason: collision with root package name */
    static final a[] f93734e;

    /* renamed from: f  reason: collision with root package name */
    static final Map<ByteString, Integer> f93735f = b();

    static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<a> f93736a;

        /* renamed from: b  reason: collision with root package name */
        private final e f93737b;

        /* renamed from: c  reason: collision with root package name */
        private final int f93738c;

        /* renamed from: d  reason: collision with root package name */
        private int f93739d;

        /* renamed from: e  reason: collision with root package name */
        a[] f93740e;

        /* renamed from: f  reason: collision with root package name */
        int f93741f;

        /* renamed from: g  reason: collision with root package name */
        int f93742g;

        /* renamed from: h  reason: collision with root package name */
        int f93743h;

        a(int i10, int i11, y yVar) {
            this.f93736a = new ArrayList();
            a[] aVarArr = new a[8];
            this.f93740e = aVarArr;
            this.f93741f = aVarArr.length - 1;
            this.f93742g = 0;
            this.f93743h = 0;
            this.f93738c = i10;
            this.f93739d = i11;
            this.f93737b = o.d(yVar);
        }

        a(int i10, y yVar) {
            this(i10, i10, yVar);
        }

        private void a() {
            int i10 = this.f93739d;
            int i11 = this.f93743h;
            if (i10 >= i11) {
                return;
            }
            if (i10 == 0) {
                b();
            } else {
                d(i11 - i10);
            }
        }

        private void b() {
            Arrays.fill(this.f93740e, (Object) null);
            this.f93741f = this.f93740e.length - 1;
            this.f93742g = 0;
            this.f93743h = 0;
        }

        private int c(int i10) {
            return this.f93741f + 1 + i10;
        }

        private int d(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f93740e.length;
                while (true) {
                    length--;
                    i11 = this.f93741f;
                    if (length < i11 || i10 <= 0) {
                        a[] aVarArr = this.f93740e;
                        System.arraycopy(aVarArr, i11 + 1, aVarArr, i11 + 1 + i12, this.f93742g);
                        this.f93741f += i12;
                    } else {
                        int i13 = this.f93740e[length].f93729c;
                        i10 -= i13;
                        this.f93743h -= i13;
                        this.f93742g--;
                        i12++;
                    }
                }
                a[] aVarArr2 = this.f93740e;
                System.arraycopy(aVarArr2, i11 + 1, aVarArr2, i11 + 1 + i12, this.f93742g);
                this.f93741f += i12;
            }
            return i12;
        }

        private ByteString f(int i10) throws IOException {
            a aVar;
            if (h(i10)) {
                aVar = b.f93734e[i10];
            } else {
                int c10 = c(i10 - b.f93734e.length);
                if (c10 >= 0) {
                    a[] aVarArr = this.f93740e;
                    if (c10 < aVarArr.length) {
                        aVar = aVarArr[c10];
                    }
                }
                throw new IOException("Header index too large " + (i10 + 1));
            }
            return aVar.f93727a;
        }

        private void g(int i10, a aVar) {
            this.f93736a.add(aVar);
            int i11 = aVar.f93729c;
            if (i10 != -1) {
                i11 -= this.f93740e[c(i10)].f93729c;
            }
            int i12 = this.f93739d;
            if (i11 > i12) {
                b();
                return;
            }
            int d10 = d((this.f93743h + i11) - i12);
            if (i10 == -1) {
                int i13 = this.f93742g + 1;
                a[] aVarArr = this.f93740e;
                if (i13 > aVarArr.length) {
                    a[] aVarArr2 = new a[(aVarArr.length * 2)];
                    System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                    this.f93741f = this.f93740e.length - 1;
                    this.f93740e = aVarArr2;
                }
                int i14 = this.f93741f;
                this.f93741f = i14 - 1;
                this.f93740e[i14] = aVar;
                this.f93742g++;
            } else {
                this.f93740e[i10 + c(i10) + d10] = aVar;
            }
            this.f93743h += i11;
        }

        private boolean h(int i10) {
            return i10 >= 0 && i10 <= b.f93734e.length - 1;
        }

        private int j() throws IOException {
            return this.f93737b.readByte() & 255;
        }

        private void m(int i10) throws IOException {
            if (h(i10)) {
                this.f93736a.add(b.f93734e[i10]);
                return;
            }
            int c10 = c(i10 - b.f93734e.length);
            if (c10 >= 0) {
                a[] aVarArr = this.f93740e;
                if (c10 < aVarArr.length) {
                    this.f93736a.add(aVarArr[c10]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        private void o(int i10) throws IOException {
            g(-1, new a(f(i10), k()));
        }

        private void p() throws IOException {
            g(-1, new a(b.a(k()), k()));
        }

        private void q(int i10) throws IOException {
            this.f93736a.add(new a(f(i10), k()));
        }

        private void r() throws IOException {
            this.f93736a.add(new a(b.a(k()), k()));
        }

        public List<a> e() {
            ArrayList arrayList = new ArrayList(this.f93736a);
            this.f93736a.clear();
            return arrayList;
        }

        /* access modifiers changed from: package-private */
        public int i() {
            return this.f93739d;
        }

        /* access modifiers changed from: package-private */
        public ByteString k() throws IOException {
            int j10 = j();
            boolean z10 = (j10 & 128) == 128;
            int n10 = n(j10, 127);
            return z10 ? ByteString.of(i.f().c(this.f93737b.m1((long) n10))) : this.f93737b.a2((long) n10);
        }

        /* access modifiers changed from: package-private */
        public void l() throws IOException {
            while (!this.f93737b.v2()) {
                byte readByte = this.f93737b.readByte() & 255;
                if (readByte == 128) {
                    throw new IOException("index == 0");
                } else if ((readByte & 128) == 128) {
                    m(n(readByte, 127) - 1);
                } else if (readByte == 64) {
                    p();
                } else if ((readByte & h.J) == 64) {
                    o(n(readByte, 63) - 1);
                } else if ((readByte & 32) == 32) {
                    int n10 = n(readByte, 31);
                    this.f93739d = n10;
                    if (n10 < 0 || n10 > this.f93738c) {
                        throw new IOException("Invalid dynamic table size update " + this.f93739d);
                    }
                    a();
                } else if (readByte == 16 || readByte == 0) {
                    r();
                } else {
                    q(n(readByte, 15) - 1);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public int n(int i10, int i11) throws IOException {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                int j10 = j();
                if ((j10 & 128) == 0) {
                    return i11 + (j10 << i13);
                }
                i11 += (j10 & 127) << i13;
                i13 += 7;
            }
        }
    }

    /* renamed from: okhttp3.internal.http2.b$b  reason: collision with other inner class name */
    static final class C0595b {

        /* renamed from: k  reason: collision with root package name */
        private static final int f93744k = 4096;

        /* renamed from: l  reason: collision with root package name */
        private static final int f93745l = 16384;

        /* renamed from: a  reason: collision with root package name */
        private final c f93746a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f93747b;

        /* renamed from: c  reason: collision with root package name */
        private int f93748c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f93749d;

        /* renamed from: e  reason: collision with root package name */
        int f93750e;

        /* renamed from: f  reason: collision with root package name */
        int f93751f;

        /* renamed from: g  reason: collision with root package name */
        a[] f93752g;

        /* renamed from: h  reason: collision with root package name */
        int f93753h;

        /* renamed from: i  reason: collision with root package name */
        int f93754i;

        /* renamed from: j  reason: collision with root package name */
        int f93755j;

        C0595b(int i10, boolean z10, c cVar) {
            this.f93748c = Integer.MAX_VALUE;
            a[] aVarArr = new a[8];
            this.f93752g = aVarArr;
            this.f93753h = aVarArr.length - 1;
            this.f93754i = 0;
            this.f93755j = 0;
            this.f93750e = i10;
            this.f93751f = i10;
            this.f93747b = z10;
            this.f93746a = cVar;
        }

        C0595b(c cVar) {
            this(4096, true, cVar);
        }

        private void a() {
            int i10 = this.f93751f;
            int i11 = this.f93755j;
            if (i10 >= i11) {
                return;
            }
            if (i10 == 0) {
                b();
            } else {
                c(i11 - i10);
            }
        }

        private void b() {
            Arrays.fill(this.f93752g, (Object) null);
            this.f93753h = this.f93752g.length - 1;
            this.f93754i = 0;
            this.f93755j = 0;
        }

        private int c(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f93752g.length;
                while (true) {
                    length--;
                    i11 = this.f93753h;
                    if (length < i11 || i10 <= 0) {
                        a[] aVarArr = this.f93752g;
                        System.arraycopy(aVarArr, i11 + 1, aVarArr, i11 + 1 + i12, this.f93754i);
                        a[] aVarArr2 = this.f93752g;
                        int i13 = this.f93753h;
                        Arrays.fill(aVarArr2, i13 + 1, i13 + 1 + i12, (Object) null);
                        this.f93753h += i12;
                    } else {
                        int i14 = this.f93752g[length].f93729c;
                        i10 -= i14;
                        this.f93755j -= i14;
                        this.f93754i--;
                        i12++;
                    }
                }
                a[] aVarArr3 = this.f93752g;
                System.arraycopy(aVarArr3, i11 + 1, aVarArr3, i11 + 1 + i12, this.f93754i);
                a[] aVarArr22 = this.f93752g;
                int i132 = this.f93753h;
                Arrays.fill(aVarArr22, i132 + 1, i132 + 1 + i12, (Object) null);
                this.f93753h += i12;
            }
            return i12;
        }

        private void d(a aVar) {
            int i10 = aVar.f93729c;
            int i11 = this.f93751f;
            if (i10 > i11) {
                b();
                return;
            }
            c((this.f93755j + i10) - i11);
            int i12 = this.f93754i + 1;
            a[] aVarArr = this.f93752g;
            if (i12 > aVarArr.length) {
                a[] aVarArr2 = new a[(aVarArr.length * 2)];
                System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                this.f93753h = this.f93752g.length - 1;
                this.f93752g = aVarArr2;
            }
            int i13 = this.f93753h;
            this.f93753h = i13 - 1;
            this.f93752g[i13] = aVar;
            this.f93754i++;
            this.f93755j += i10;
        }

        /* access modifiers changed from: package-private */
        public void e(int i10) {
            this.f93750e = i10;
            int min = Math.min(i10, 16384);
            int i11 = this.f93751f;
            if (i11 != min) {
                if (min < i11) {
                    this.f93748c = Math.min(this.f93748c, min);
                }
                this.f93749d = true;
                this.f93751f = min;
                a();
            }
        }

        /* access modifiers changed from: package-private */
        public void f(ByteString byteString) throws IOException {
            int i10;
            int i11;
            if (!this.f93747b || i.f().e(byteString) >= byteString.size()) {
                i11 = byteString.size();
                i10 = 0;
            } else {
                c cVar = new c();
                i.f().d(byteString, cVar);
                byteString = cVar.a3();
                i11 = byteString.size();
                i10 = 128;
            }
            h(i11, 127, i10);
            this.f93746a.D3(byteString);
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x0070  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00a7  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x00af  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void g(java.util.List<okhttp3.internal.http2.a> r14) throws java.io.IOException {
            /*
                r13 = this;
                boolean r0 = r13.f93749d
                r1 = 0
                if (r0 == 0) goto L_0x001e
                int r0 = r13.f93748c
                int r2 = r13.f93751f
                r3 = 32
                r4 = 31
                if (r0 >= r2) goto L_0x0012
                r13.h(r0, r4, r3)
            L_0x0012:
                r13.f93749d = r1
                r0 = 2147483647(0x7fffffff, float:NaN)
                r13.f93748c = r0
                int r0 = r13.f93751f
                r13.h(r0, r4, r3)
            L_0x001e:
                int r0 = r14.size()
                r2 = r1
            L_0x0023:
                if (r2 >= r0) goto L_0x00e5
                java.lang.Object r3 = r14.get(r2)
                okhttp3.internal.http2.a r3 = (okhttp3.internal.http2.a) r3
                okio.ByteString r4 = r3.f93727a
                okio.ByteString r4 = r4.toAsciiLowercase()
                okio.ByteString r5 = r3.f93728b
                java.util.Map<okio.ByteString, java.lang.Integer> r6 = okhttp3.internal.http2.b.f93735f
                java.lang.Object r6 = r6.get(r4)
                java.lang.Integer r6 = (java.lang.Integer) r6
                r7 = -1
                r8 = 1
                if (r6 == 0) goto L_0x006c
                int r6 = r6.intValue()
                int r6 = r6 + r8
                if (r6 <= r8) goto L_0x0069
                r9 = 8
                if (r6 >= r9) goto L_0x0069
                okhttp3.internal.http2.a[] r9 = okhttp3.internal.http2.b.f93734e
                int r10 = r6 + -1
                r10 = r9[r10]
                okio.ByteString r10 = r10.f93728b
                boolean r10 = okhttp3.internal.c.r(r10, r5)
                if (r10 == 0) goto L_0x0059
                goto L_0x006d
            L_0x0059:
                r9 = r9[r6]
                okio.ByteString r9 = r9.f93728b
                boolean r9 = okhttp3.internal.c.r(r9, r5)
                if (r9 == 0) goto L_0x0069
                int r9 = r6 + 1
                r12 = r9
                r9 = r6
                r6 = r12
                goto L_0x006e
            L_0x0069:
                r9 = r6
                r6 = r7
                goto L_0x006e
            L_0x006c:
                r6 = r7
            L_0x006d:
                r9 = r6
            L_0x006e:
                if (r6 != r7) goto L_0x00a5
                int r10 = r13.f93753h
                int r10 = r10 + r8
                okhttp3.internal.http2.a[] r8 = r13.f93752g
                int r8 = r8.length
            L_0x0076:
                if (r10 >= r8) goto L_0x00a5
                okhttp3.internal.http2.a[] r11 = r13.f93752g
                r11 = r11[r10]
                okio.ByteString r11 = r11.f93727a
                boolean r11 = okhttp3.internal.c.r(r11, r4)
                if (r11 == 0) goto L_0x00a2
                okhttp3.internal.http2.a[] r11 = r13.f93752g
                r11 = r11[r10]
                okio.ByteString r11 = r11.f93728b
                boolean r11 = okhttp3.internal.c.r(r11, r5)
                if (r11 == 0) goto L_0x0098
                int r6 = r13.f93753h
                int r10 = r10 - r6
                okhttp3.internal.http2.a[] r6 = okhttp3.internal.http2.b.f93734e
                int r6 = r6.length
                int r6 = r6 + r10
                goto L_0x00a5
            L_0x0098:
                if (r9 != r7) goto L_0x00a2
                int r9 = r13.f93753h
                int r9 = r10 - r9
                okhttp3.internal.http2.a[] r11 = okhttp3.internal.http2.b.f93734e
                int r11 = r11.length
                int r9 = r9 + r11
            L_0x00a2:
                int r10 = r10 + 1
                goto L_0x0076
            L_0x00a5:
                if (r6 == r7) goto L_0x00af
                r3 = 127(0x7f, float:1.78E-43)
                r4 = 128(0x80, float:1.794E-43)
                r13.h(r6, r3, r4)
                goto L_0x00e1
            L_0x00af:
                r6 = 64
                if (r9 != r7) goto L_0x00c2
                okio.c r7 = r13.f93746a
                r7.writeByte(r6)
                r13.f(r4)
            L_0x00bb:
                r13.f(r5)
                r13.d(r3)
                goto L_0x00e1
            L_0x00c2:
                okio.ByteString r7 = okhttp3.internal.http2.a.f93716d
                boolean r7 = r4.startsWith((okio.ByteString) r7)
                if (r7 == 0) goto L_0x00db
                okio.ByteString r7 = okhttp3.internal.http2.a.f93726n
                boolean r4 = r7.equals(r4)
                if (r4 != 0) goto L_0x00db
                r3 = 15
                r13.h(r9, r3, r1)
                r13.f(r5)
                goto L_0x00e1
            L_0x00db:
                r4 = 63
                r13.h(r9, r4, r6)
                goto L_0x00bb
            L_0x00e1:
                int r2 = r2 + 1
                goto L_0x0023
            L_0x00e5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.b.C0595b.g(java.util.List):void");
        }

        /* access modifiers changed from: package-private */
        public void h(int i10, int i11, int i12) {
            int i13;
            c cVar;
            if (i10 < i11) {
                cVar = this.f93746a;
                i13 = i10 | i12;
            } else {
                this.f93746a.writeByte(i12 | i11);
                i13 = i10 - i11;
                while (i13 >= 128) {
                    this.f93746a.writeByte(128 | (i13 & 127));
                    i13 >>>= 7;
                }
                cVar = this.f93746a;
            }
            cVar.writeByte(i13);
        }
    }

    static {
        ByteString byteString = a.f93723k;
        ByteString byteString2 = a.f93724l;
        ByteString byteString3 = a.f93725m;
        ByteString byteString4 = a.f93722j;
        f93734e = new a[]{new a(a.f93726n, ""), new a(byteString, "GET"), new a(byteString, "POST"), new a(byteString2, (String) com.tplink.tpm5.component.more.wan.b.K), new a(byteString2, "/index.html"), new a(byteString3, (String) ProxyConfig.f15134c), new a(byteString3, "https"), new a(byteString4, "200"), new a(byteString4, "204"), new a(byteString4, "206"), new a(byteString4, "304"), new a(byteString4, "400"), new a(byteString4, "404"), new a(byteString4, "500"), new a("accept-charset", ""), new a("accept-encoding", "gzip, deflate"), new a("accept-language", ""), new a("accept-ranges", ""), new a("accept", ""), new a("access-control-allow-origin", ""), new a("age", ""), new a("allow", ""), new a("authorization", ""), new a("cache-control", ""), new a("content-disposition", ""), new a("content-encoding", ""), new a("content-language", ""), new a("content-length", ""), new a("content-location", ""), new a("content-range", ""), new a("content-type", ""), new a("cookie", ""), new a("date", ""), new a("etag", ""), new a("expect", ""), new a("expires", ""), new a("from", ""), new a("host", ""), new a("if-match", ""), new a("if-modified-since", ""), new a("if-none-match", ""), new a("if-range", ""), new a("if-unmodified-since", ""), new a("last-modified", ""), new a("link", ""), new a("location", ""), new a("max-forwards", ""), new a("proxy-authenticate", ""), new a("proxy-authorization", ""), new a("range", ""), new a("referer", ""), new a("refresh", ""), new a("retry-after", ""), new a("server", ""), new a("set-cookie", ""), new a("strict-transport-security", ""), new a("transfer-encoding", ""), new a("user-agent", ""), new a("vary", ""), new a("via", ""), new a("www-authenticate", "")};
    }

    private b() {
    }

    static ByteString a(ByteString byteString) throws IOException {
        int size = byteString.size();
        int i10 = 0;
        while (i10 < size) {
            byte b10 = byteString.getByte(i10);
            if (b10 < 65 || b10 > 90) {
                i10++;
            } else {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.utf8());
            }
        }
        return byteString;
    }

    private static Map<ByteString, Integer> b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f93734e.length);
        int i10 = 0;
        while (true) {
            a[] aVarArr = f93734e;
            if (i10 >= aVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(aVarArr[i10].f93727a)) {
                linkedHashMap.put(aVarArr[i10].f93727a, Integer.valueOf(i10));
            }
            i10++;
        }
    }
}
