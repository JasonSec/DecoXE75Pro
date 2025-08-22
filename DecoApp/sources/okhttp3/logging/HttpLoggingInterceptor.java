package okhttp3.logging;

import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.internal.platform.k;
import okhttp3.u;
import okhttp3.w;
import okio.c;

public final class HttpLoggingInterceptor implements w {

    /* renamed from: d  reason: collision with root package name */
    private static final Charset f94096d = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    private final a f94097a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Set<String> f94098b;

    /* renamed from: c  reason: collision with root package name */
    private volatile Level f94099c;

    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    public interface a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f94100a = new C0599a();

        /* renamed from: okhttp3.logging.HttpLoggingInterceptor$a$a  reason: collision with other inner class name */
        class C0599a implements a {
            C0599a() {
            }

            public void log(String str) {
                k.m().u(4, str, (Throwable) null);
            }
        }

        void log(String str);
    }

    public HttpLoggingInterceptor() {
        this(a.f94100a);
    }

    public HttpLoggingInterceptor(a aVar) {
        this.f94098b = Collections.emptySet();
        this.f94099c = Level.NONE;
        this.f94097a = aVar;
    }

    private static boolean a(u uVar) {
        String d10 = uVar.d("Content-Encoding");
        return d10 != null && !d10.equalsIgnoreCase("identity") && !d10.equalsIgnoreCase("gzip");
    }

    static boolean c(c cVar) {
        try {
            c cVar2 = new c();
            cVar.l(cVar2, 0, cVar.x1() < 64 ? cVar.x1() : 64);
            for (int i10 = 0; i10 < 16; i10++) {
                if (cVar2.v2()) {
                    return true;
                }
                int W2 = cVar2.W2();
                if (Character.isISOControl(W2) && !Character.isWhitespace(W2)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    private void d(u uVar, int i10) {
        String n10 = this.f94098b.contains(uVar.g(i10)) ? "██" : uVar.n(i10);
        a aVar = this.f94097a;
        aVar.log(uVar.g(i10) + kl.a.f87086c + n10);
    }

    public Level b() {
        return this.f94099c;
    }

    public void e(String str) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        treeSet.addAll(this.f94098b);
        treeSet.add(str);
        this.f94098b = treeSet;
    }

    public HttpLoggingInterceptor f(Level level) {
        if (level != null) {
            this.f94099c = level;
            return this;
        }
        throw new NullPointerException("level == null. Use Level.NONE instead.");
    }

    /* JADX WARNING: type inference failed for: r2v21, types: [java.lang.Long] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x02d6  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public okhttp3.d0 intercept(okhttp3.w.a r20) throws java.io.IOException {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            okhttp3.logging.HttpLoggingInterceptor$Level r2 = r1.f94099c
            okhttp3.b0 r3 = r20.m()
            okhttp3.logging.HttpLoggingInterceptor$Level r4 = okhttp3.logging.HttpLoggingInterceptor.Level.NONE
            if (r2 != r4) goto L_0x0013
            okhttp3.d0 r0 = r0.c(r3)
            return r0
        L_0x0013:
            okhttp3.logging.HttpLoggingInterceptor$Level r4 = okhttp3.logging.HttpLoggingInterceptor.Level.BODY
            r5 = 1
            if (r2 != r4) goto L_0x001a
            r4 = r5
            goto L_0x001b
        L_0x001a:
            r4 = 0
        L_0x001b:
            if (r4 != 0) goto L_0x0024
            okhttp3.logging.HttpLoggingInterceptor$Level r7 = okhttp3.logging.HttpLoggingInterceptor.Level.HEADERS
            if (r2 != r7) goto L_0x0022
            goto L_0x0024
        L_0x0022:
            r2 = 0
            goto L_0x0025
        L_0x0024:
            r2 = r5
        L_0x0025:
            okhttp3.c0 r7 = r3.a()
            if (r7 == 0) goto L_0x002c
            goto L_0x002d
        L_0x002c:
            r5 = 0
        L_0x002d:
            okhttp3.j r8 = r20.connection()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "--> "
            r9.append(r10)
            java.lang.String r10 = r3.g()
            r9.append(r10)
            r10 = 32
            r9.append(r10)
            okhttp3.v r11 = r3.k()
            r9.append(r11)
            java.lang.String r11 = ""
            if (r8 == 0) goto L_0x0068
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = " "
            r12.append(r13)
            okhttp3.Protocol r8 = r8.protocol()
            r12.append(r8)
            java.lang.String r8 = r12.toString()
            goto L_0x0069
        L_0x0068:
            r8 = r11
        L_0x0069:
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            java.lang.String r9 = "-byte body)"
            java.lang.String r12 = " ("
            if (r2 != 0) goto L_0x0091
            if (r5 == 0) goto L_0x0091
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r8)
            r13.append(r12)
            long r14 = r7.a()
            r13.append(r14)
            r13.append(r9)
            java.lang.String r8 = r13.toString()
        L_0x0091:
            okhttp3.logging.HttpLoggingInterceptor$a r13 = r1.f94097a
            r13.log(r8)
            java.lang.String r8 = "-byte body omitted)"
            r13 = -1
            if (r2 == 0) goto L_0x01b0
            if (r5 == 0) goto L_0x00e0
            okhttp3.x r15 = r7.b()
            if (r15 == 0) goto L_0x00be
            okhttp3.logging.HttpLoggingInterceptor$a r15 = r1.f94097a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r10 = "Content-Type: "
            r6.append(r10)
            okhttp3.x r10 = r7.b()
            r6.append(r10)
            java.lang.String r6 = r6.toString()
            r15.log(r6)
        L_0x00be:
            long r16 = r7.a()
            int r6 = (r16 > r13 ? 1 : (r16 == r13 ? 0 : -1))
            if (r6 == 0) goto L_0x00e0
            okhttp3.logging.HttpLoggingInterceptor$a r6 = r1.f94097a
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r15 = "Content-Length: "
            r10.append(r15)
            long r13 = r7.a()
            r10.append(r13)
            java.lang.String r10 = r10.toString()
            r6.log(r10)
        L_0x00e0:
            okhttp3.u r6 = r3.e()
            int r10 = r6.l()
            r13 = 0
        L_0x00e9:
            if (r13 >= r10) goto L_0x0105
            java.lang.String r14 = r6.g(r13)
            java.lang.String r15 = "Content-Type"
            boolean r15 = r15.equalsIgnoreCase(r14)
            if (r15 != 0) goto L_0x0102
            java.lang.String r15 = "Content-Length"
            boolean r14 = r15.equalsIgnoreCase(r14)
            if (r14 != 0) goto L_0x0102
            r1.d(r6, r13)
        L_0x0102:
            int r13 = r13 + 1
            goto L_0x00e9
        L_0x0105:
            java.lang.String r6 = "--> END "
            if (r4 == 0) goto L_0x0198
            if (r5 != 0) goto L_0x010d
            goto L_0x0198
        L_0x010d:
            okhttp3.u r5 = r3.e()
            boolean r5 = a(r5)
            if (r5 == 0) goto L_0x012c
            okhttp3.logging.HttpLoggingInterceptor$a r5 = r1.f94097a
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r6)
            java.lang.String r6 = r3.g()
            r7.append(r6)
            java.lang.String r6 = " (encoded body omitted)"
            goto L_0x01a6
        L_0x012c:
            okio.c r5 = new okio.c
            r5.<init>()
            r7.h(r5)
            java.nio.charset.Charset r10 = f94096d
            okhttp3.x r13 = r7.b()
            if (r13 == 0) goto L_0x0140
            java.nio.charset.Charset r10 = r13.b(r10)
        L_0x0140:
            okhttp3.logging.HttpLoggingInterceptor$a r13 = r1.f94097a
            r13.log(r11)
            boolean r13 = c(r5)
            if (r13 == 0) goto L_0x0173
            okhttp3.logging.HttpLoggingInterceptor$a r13 = r1.f94097a
            java.lang.String r5 = r5.R2(r10)
            r13.log(r5)
            okhttp3.logging.HttpLoggingInterceptor$a r5 = r1.f94097a
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r6)
            java.lang.String r6 = r3.g()
            r10.append(r6)
            r10.append(r12)
            long r6 = r7.a()
            r10.append(r6)
            r10.append(r9)
            goto L_0x0193
        L_0x0173:
            okhttp3.logging.HttpLoggingInterceptor$a r5 = r1.f94097a
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r6)
            java.lang.String r6 = r3.g()
            r10.append(r6)
            java.lang.String r6 = " (binary "
            r10.append(r6)
            long r6 = r7.a()
            r10.append(r6)
            r10.append(r8)
        L_0x0193:
            java.lang.String r6 = r10.toString()
            goto L_0x01ad
        L_0x0198:
            okhttp3.logging.HttpLoggingInterceptor$a r5 = r1.f94097a
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r6)
            java.lang.String r6 = r3.g()
        L_0x01a6:
            r7.append(r6)
            java.lang.String r6 = r7.toString()
        L_0x01ad:
            r5.log(r6)
        L_0x01b0:
            long r5 = java.lang.System.nanoTime()
            okhttp3.d0 r0 = r0.c(r3)     // Catch:{ Exception -> 0x0372 }
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r13 = java.lang.System.nanoTime()
            long r13 = r13 - r5
            long r5 = r3.toMillis(r13)
            okhttp3.e0 r3 = r0.a()
            long r13 = r3.h()
            r16 = -1
            int r7 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r7 == 0) goto L_0x01e3
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r13)
            java.lang.String r10 = "-byte"
            r7.append(r10)
            java.lang.String r7 = r7.toString()
            goto L_0x01e5
        L_0x01e3:
            java.lang.String r7 = "unknown-length"
        L_0x01e5:
            okhttp3.logging.HttpLoggingInterceptor$a r10 = r1.f94097a
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r16 = r9
            java.lang.String r9 = "<-- "
            r15.append(r9)
            int r9 = r0.h()
            r15.append(r9)
            java.lang.String r9 = r0.z()
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L_0x020a
            r9 = r11
            r17 = r13
            r13 = 32
            goto L_0x0221
        L_0x020a:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r17 = r13
            r13 = 32
            r9.append(r13)
            java.lang.String r14 = r0.z()
            r9.append(r14)
            java.lang.String r9 = r9.toString()
        L_0x0221:
            r15.append(r9)
            r15.append(r13)
            okhttp3.b0 r9 = r0.M()
            okhttp3.v r9 = r9.k()
            r15.append(r9)
            r15.append(r12)
            r15.append(r5)
            java.lang.String r5 = "ms"
            r15.append(r5)
            if (r2 != 0) goto L_0x0256
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = ", "
            r5.append(r6)
            r5.append(r7)
            java.lang.String r6 = " body"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            goto L_0x0257
        L_0x0256:
            r5 = r11
        L_0x0257:
            r15.append(r5)
            r5 = 41
            r15.append(r5)
            java.lang.String r5 = r15.toString()
            r10.log(r5)
            if (r2 == 0) goto L_0x0371
            okhttp3.u r2 = r0.r()
            int r5 = r2.l()
            r6 = 0
        L_0x0271:
            if (r6 >= r5) goto L_0x0279
            r1.d(r2, r6)
            int r6 = r6 + 1
            goto L_0x0271
        L_0x0279:
            if (r4 == 0) goto L_0x036a
            boolean r4 = okhttp3.internal.http.e.c(r0)
            if (r4 != 0) goto L_0x0283
            goto L_0x036a
        L_0x0283:
            okhttp3.u r4 = r0.r()
            boolean r4 = a(r4)
            if (r4 == 0) goto L_0x0293
            okhttp3.logging.HttpLoggingInterceptor$a r2 = r1.f94097a
            java.lang.String r3 = "<-- END HTTP (encoded body omitted)"
            goto L_0x036e
        L_0x0293:
            okio.e r4 = r3.x()
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r4.request(r5)
            okio.c r4 = r4.buffer()
            java.lang.String r5 = "Content-Encoding"
            java.lang.String r2 = r2.d(r5)
            java.lang.String r5 = "gzip"
            boolean r2 = r5.equalsIgnoreCase(r2)
            r5 = 0
            if (r2 == 0) goto L_0x02da
            long r6 = r4.x1()
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            okio.k r6 = new okio.k     // Catch:{ all -> 0x02d3 }
            okio.c r4 = r4.clone()     // Catch:{ all -> 0x02d3 }
            r6.<init>(r4)     // Catch:{ all -> 0x02d3 }
            okio.c r4 = new okio.c     // Catch:{ all -> 0x02d0 }
            r4.<init>()     // Catch:{ all -> 0x02d0 }
            r4.U0(r6)     // Catch:{ all -> 0x02d0 }
            r6.close()
            r5 = r2
            goto L_0x02da
        L_0x02d0:
            r0 = move-exception
            r5 = r6
            goto L_0x02d4
        L_0x02d3:
            r0 = move-exception
        L_0x02d4:
            if (r5 == 0) goto L_0x02d9
            r5.close()
        L_0x02d9:
            throw r0
        L_0x02da:
            java.nio.charset.Charset r2 = f94096d
            okhttp3.x r3 = r3.j()
            if (r3 == 0) goto L_0x02e6
            java.nio.charset.Charset r2 = r3.b(r2)
        L_0x02e6:
            boolean r3 = c(r4)
            if (r3 != 0) goto L_0x030f
            okhttp3.logging.HttpLoggingInterceptor$a r2 = r1.f94097a
            r2.log(r11)
            okhttp3.logging.HttpLoggingInterceptor$a r2 = r1.f94097a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "<-- END HTTP (binary "
            r3.append(r5)
            long r4 = r4.x1()
            r3.append(r4)
            r3.append(r8)
            java.lang.String r3 = r3.toString()
            r2.log(r3)
            return r0
        L_0x030f:
            r6 = 0
            int r3 = (r17 > r6 ? 1 : (r17 == r6 ? 0 : -1))
            if (r3 == 0) goto L_0x0327
            okhttp3.logging.HttpLoggingInterceptor$a r3 = r1.f94097a
            r3.log(r11)
            okhttp3.logging.HttpLoggingInterceptor$a r3 = r1.f94097a
            okio.c r6 = r4.clone()
            java.lang.String r2 = r6.R2(r2)
            r3.log(r2)
        L_0x0327:
            java.lang.String r2 = "<-- END HTTP ("
            okhttp3.logging.HttpLoggingInterceptor$a r3 = r1.f94097a
            if (r5 == 0) goto L_0x034e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r2)
            long r7 = r4.x1()
            r6.append(r7)
            java.lang.String r2 = "-byte, "
            r6.append(r2)
            r6.append(r5)
            java.lang.String r2 = "-gzipped-byte body)"
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            goto L_0x0366
        L_0x034e:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            long r6 = r4.x1()
            r5.append(r6)
            r2 = r16
            r5.append(r2)
            java.lang.String r2 = r5.toString()
        L_0x0366:
            r3.log(r2)
            goto L_0x0371
        L_0x036a:
            okhttp3.logging.HttpLoggingInterceptor$a r2 = r1.f94097a
            java.lang.String r3 = "<-- END HTTP"
        L_0x036e:
            r2.log(r3)
        L_0x0371:
            return r0
        L_0x0372:
            r0 = move-exception
            r2 = r0
            okhttp3.logging.HttpLoggingInterceptor$a r0 = r1.f94097a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "<-- HTTP FAILED: "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            r0.log(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.logging.HttpLoggingInterceptor.intercept(okhttp3.w$a):okhttp3.d0");
    }
}
