package okhttp3;

import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import jcifs.internal.smb1.c;
import okhttp3.u;
import okio.ByteString;
import okio.d;

public final class y extends c0 {

    /* renamed from: f  reason: collision with root package name */
    public static final x f94188f = x.c("multipart/mixed");

    /* renamed from: g  reason: collision with root package name */
    public static final x f94189g = x.c("multipart/alternative");

    /* renamed from: h  reason: collision with root package name */
    public static final x f94190h = x.c("multipart/digest");

    /* renamed from: i  reason: collision with root package name */
    public static final x f94191i = x.c("multipart/parallel");

    /* renamed from: j  reason: collision with root package name */
    public static final x f94192j = x.c("multipart/form-data");

    /* renamed from: k  reason: collision with root package name */
    private static final byte[] f94193k = {HttpConstants.COLON, 32};

    /* renamed from: l  reason: collision with root package name */
    private static final byte[] f94194l = {13, 10};

    /* renamed from: m  reason: collision with root package name */
    private static final byte[] f94195m = {c.f91087f1, c.f91087f1};

    /* renamed from: a  reason: collision with root package name */
    private final ByteString f94196a;

    /* renamed from: b  reason: collision with root package name */
    private final x f94197b;

    /* renamed from: c  reason: collision with root package name */
    private final x f94198c;

    /* renamed from: d  reason: collision with root package name */
    private final List<b> f94199d;

    /* renamed from: e  reason: collision with root package name */
    private long f94200e = -1;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final ByteString f94201a;

        /* renamed from: b  reason: collision with root package name */
        private x f94202b;

        /* renamed from: c  reason: collision with root package name */
        private final List<b> f94203c;

        public a() {
            this(UUID.randomUUID().toString());
        }

        public a(String str) {
            this.f94202b = y.f94188f;
            this.f94203c = new ArrayList();
            this.f94201a = ByteString.encodeUtf8(str);
        }

        public a a(String str, String str2) {
            return d(b.d(str, str2));
        }

        public a b(String str, @Nullable String str2, c0 c0Var) {
            return d(b.e(str, str2, c0Var));
        }

        public a c(@Nullable u uVar, c0 c0Var) {
            return d(b.b(uVar, c0Var));
        }

        public a d(b bVar) {
            if (bVar != null) {
                this.f94203c.add(bVar);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        public a e(c0 c0Var) {
            return d(b.c(c0Var));
        }

        public y f() {
            if (!this.f94203c.isEmpty()) {
                return new y(this.f94201a, this.f94202b, this.f94203c);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }

        public a g(x xVar) {
            if (xVar == null) {
                throw new NullPointerException("type == null");
            } else if (xVar.f().equals("multipart")) {
                this.f94202b = xVar;
                return this;
            } else {
                throw new IllegalArgumentException("multipart != " + xVar);
            }
        }
    }

    public static final class b {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        final u f94204a;

        /* renamed from: b  reason: collision with root package name */
        final c0 f94205b;

        private b(@Nullable u uVar, c0 c0Var) {
            this.f94204a = uVar;
            this.f94205b = c0Var;
        }

        public static b b(@Nullable u uVar, c0 c0Var) {
            if (c0Var == null) {
                throw new NullPointerException("body == null");
            } else if (uVar != null && uVar.d("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            } else if (uVar == null || uVar.d("Content-Length") == null) {
                return new b(uVar, c0Var);
            } else {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
        }

        public static b c(c0 c0Var) {
            return b((u) null, c0Var);
        }

        public static b d(String str, String str2) {
            return e(str, (String) null, c0.d((x) null, str2));
        }

        public static b e(String str, @Nullable String str2, c0 c0Var) {
            if (str != null) {
                StringBuilder sb2 = new StringBuilder("form-data; name=");
                y.i(sb2, str);
                if (str2 != null) {
                    sb2.append("; filename=");
                    y.i(sb2, str2);
                }
                return b(new u.a().g("Content-Disposition", sb2.toString()).h(), c0Var);
            }
            throw new NullPointerException("name == null");
        }

        public c0 a() {
            return this.f94205b;
        }

        @Nullable
        public u f() {
            return this.f94204a;
        }
    }

    y(ByteString byteString, x xVar, List<b> list) {
        this.f94196a = byteString;
        this.f94197b = xVar;
        this.f94198c = x.c(xVar + "; boundary=" + byteString.utf8());
        this.f94199d = okhttp3.internal.c.u(list);
    }

    static StringBuilder i(StringBuilder sb2, String str) {
        String str2;
        sb2.append('\"');
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt == 10) {
                str2 = "%0A";
            } else if (charAt == 13) {
                str2 = "%0D";
            } else if (charAt != '\"') {
                sb2.append(charAt);
            } else {
                str2 = "%22";
            }
            sb2.append(str2);
        }
        sb2.append('\"');
        return sb2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: okio.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: okio.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: okio.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: okio.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: okio.c} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private long o(@javax.annotation.Nullable okio.d r13, boolean r14) throws java.io.IOException {
        /*
            r12 = this;
            if (r14 == 0) goto L_0x0009
            okio.c r13 = new okio.c
            r13.<init>()
            r0 = r13
            goto L_0x000a
        L_0x0009:
            r0 = 0
        L_0x000a:
            java.util.List<okhttp3.y$b> r1 = r12.f94199d
            int r1 = r1.size()
            r2 = 0
            r3 = 0
            r5 = r2
        L_0x0014:
            if (r5 >= r1) goto L_0x00a4
            java.util.List<okhttp3.y$b> r6 = r12.f94199d
            java.lang.Object r6 = r6.get(r5)
            okhttp3.y$b r6 = (okhttp3.y.b) r6
            okhttp3.u r7 = r6.f94204a
            okhttp3.c0 r6 = r6.f94205b
            byte[] r8 = f94195m
            r13.write(r8)
            okio.ByteString r8 = r12.f94196a
            r13.D3(r8)
            byte[] r8 = f94194l
            r13.write(r8)
            if (r7 == 0) goto L_0x0058
            int r8 = r7.l()
            r9 = r2
        L_0x0038:
            if (r9 >= r8) goto L_0x0058
            java.lang.String r10 = r7.g(r9)
            okio.d r10 = r13.M0(r10)
            byte[] r11 = f94193k
            okio.d r10 = r10.write(r11)
            java.lang.String r11 = r7.n(r9)
            okio.d r10 = r10.M0(r11)
            byte[] r11 = f94194l
            r10.write(r11)
            int r9 = r9 + 1
            goto L_0x0038
        L_0x0058:
            okhttp3.x r7 = r6.b()
            if (r7 == 0) goto L_0x0071
            java.lang.String r8 = "Content-Type: "
            okio.d r8 = r13.M0(r8)
            java.lang.String r7 = r7.toString()
            okio.d r7 = r8.M0(r7)
            byte[] r8 = f94194l
            r7.write(r8)
        L_0x0071:
            long r7 = r6.a()
            r9 = -1
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 == 0) goto L_0x008b
            java.lang.String r9 = "Content-Length: "
            okio.d r9 = r13.M0(r9)
            okio.d r9 = r9.K1(r7)
            byte[] r10 = f94194l
            r9.write(r10)
            goto L_0x0091
        L_0x008b:
            if (r14 == 0) goto L_0x0091
            r0.a()
            return r9
        L_0x0091:
            byte[] r9 = f94194l
            r13.write(r9)
            if (r14 == 0) goto L_0x009a
            long r3 = r3 + r7
            goto L_0x009d
        L_0x009a:
            r6.h(r13)
        L_0x009d:
            r13.write(r9)
            int r5 = r5 + 1
            goto L_0x0014
        L_0x00a4:
            byte[] r1 = f94195m
            r13.write(r1)
            okio.ByteString r2 = r12.f94196a
            r13.D3(r2)
            r13.write(r1)
            byte[] r1 = f94194l
            r13.write(r1)
            if (r14 == 0) goto L_0x00c0
            long r13 = r0.x1()
            long r3 = r3 + r13
            r0.a()
        L_0x00c0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.y.o(okio.d, boolean):long");
    }

    public long a() throws IOException {
        long j10 = this.f94200e;
        if (j10 != -1) {
            return j10;
        }
        long o10 = o((d) null, true);
        this.f94200e = o10;
        return o10;
    }

    public x b() {
        return this.f94198c;
    }

    public void h(d dVar) throws IOException {
        o(dVar, false);
    }

    public String j() {
        return this.f94196a.utf8();
    }

    public b k(int i10) {
        return this.f94199d.get(i10);
    }

    public List<b> l() {
        return this.f94199d;
    }

    public int m() {
        return this.f94199d.size();
    }

    public x n() {
        return this.f94197b;
    }
}
