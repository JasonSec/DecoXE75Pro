package com.tplink.cloud.https;

import com.google.gson.Gson;
import com.google.gson.d;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import okhttp3.logging.HttpLoggingInterceptor;
import okhttp3.u;
import okhttp3.w;
import okio.c;

public class p implements w {

    /* renamed from: c  reason: collision with root package name */
    private static final Charset f45959c = StandardCharsets.UTF_8;

    /* renamed from: a  reason: collision with root package name */
    private final Gson f45960a;

    /* renamed from: b  reason: collision with root package name */
    private final HttpLoggingInterceptor.a f45961b;

    public p() {
        this(HttpLoggingInterceptor.a.f94100a);
    }

    public p(HttpLoggingInterceptor.a aVar) {
        this.f45960a = new d().x().d();
        this.f45961b = aVar;
    }

    private static boolean a(u uVar) {
        String d10 = uVar.d("Content-Encoding");
        return d10 != null && !d10.equalsIgnoreCase("identity") && !d10.equalsIgnoreCase("gzip");
    }

    static boolean b(c cVar) {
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

    /* JADX WARNING: type inference failed for: r10v6, types: [java.lang.Long] */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x02be, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x02bf, code lost:
        r4 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x02c1, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x02d4, code lost:
        r4.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x02f8  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x030a  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x01e2  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x01f4  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x02be A[ExcHandler: all (th java.lang.Throwable), Splitter:B:73:0x02ad] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x02d4  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x02da  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public okhttp3.d0 intercept(okhttp3.w.a r23) throws java.io.IOException {
        /*
            r22 = this;
            r1 = r22
            okhttp3.b0 r0 = r23.m()
            int r2 = r0.hashCode()
            okhttp3.c0 r3 = r0.a()
            if (r3 == 0) goto L_0x0012
            r5 = 1
            goto L_0x0013
        L_0x0012:
            r5 = 0
        L_0x0013:
            okhttp3.j r6 = r23.connection()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Request@["
            r8.append(r9)
            r8.append(r2)
            java.lang.String r9 = "] ====>\n"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            java.lang.String r8 = "RequestHeaders {\n"
            r7.append(r8)
            java.lang.String r8 = "  method="
            r7.append(r8)
            java.lang.String r8 = r0.g()
            r7.append(r8)
            java.lang.String r8 = ",\n"
            r7.append(r8)
            java.lang.String r9 = "  url="
            r7.append(r9)
            okhttp3.v r10 = r0.k()
            r7.append(r10)
            r7.append(r8)
            java.lang.String r10 = "  protocol="
            r7.append(r10)
            if (r6 == 0) goto L_0x0063
            okhttp3.Protocol r6 = r6.protocol()
            goto L_0x0065
        L_0x0063:
            java.lang.String r6 = ""
        L_0x0065:
            r7.append(r6)
            java.lang.String r6 = "\n\n"
            r7.append(r6)
            r11 = -1
            java.lang.String r6 = "\n"
            if (r5 == 0) goto L_0x009f
            okhttp3.x r13 = r3.b()
            if (r13 == 0) goto L_0x0088
            java.lang.String r13 = "  Content-Type: "
            r7.append(r13)
            okhttp3.x r13 = r3.b()
            r7.append(r13)
            r7.append(r6)
        L_0x0088:
            long r13 = r3.a()
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 == 0) goto L_0x009f
            java.lang.String r13 = "  Content-Length: "
            r7.append(r13)
            long r13 = r3.a()
            r7.append(r13)
            r7.append(r6)
        L_0x009f:
            okhttp3.u r13 = r0.e()
            int r14 = r13.l()
            r15 = 0
        L_0x00a8:
            java.lang.String r4 = ": "
            java.lang.String r11 = "  "
            if (r15 >= r14) goto L_0x00de
            java.lang.String r12 = r13.g(r15)
            r16 = r14
            java.lang.String r14 = "Content-Type"
            boolean r14 = r14.equalsIgnoreCase(r12)
            if (r14 != 0) goto L_0x00d7
            java.lang.String r14 = "Content-Length"
            boolean r14 = r14.equalsIgnoreCase(r12)
            if (r14 != 0) goto L_0x00d7
            r7.append(r11)
            r7.append(r12)
            r7.append(r4)
            java.lang.String r4 = r13.n(r15)
            r7.append(r4)
            r7.append(r6)
        L_0x00d7:
            int r15 = r15 + 1
            r14 = r16
            r11 = -1
            goto L_0x00a8
        L_0x00de:
            java.lang.String r12 = "}\n"
            r7.append(r12)
            java.lang.Class<com.google.gson.i> r14 = com.google.gson.i.class
            java.lang.String r15 = "-byte body omitted)\n"
            r16 = r13
            java.lang.String r13 = "(binary "
            r17 = r4
            java.lang.String r4 = "(encoded body omitted)"
            if (r5 != 0) goto L_0x00fb
            java.lang.String r3 = "(Null RequestBody)"
            r7.append(r3)
        L_0x00f6:
            r18 = r4
            r19 = r11
            goto L_0x0161
        L_0x00fb:
            okhttp3.u r5 = r0.e()
            boolean r5 = a(r5)
            if (r5 == 0) goto L_0x0109
            r7.append(r4)
            goto L_0x00f6
        L_0x0109:
            okio.c r5 = new okio.c
            r5.<init>()
            r3.h(r5)
            r18 = r4
            java.nio.charset.Charset r4 = f45959c
            r19 = r11
            okhttp3.x r11 = r3.b()
            if (r11 == 0) goto L_0x0124
            java.nio.charset.Charset r11 = r11.b(r4)
            if (r11 == 0) goto L_0x0124
            r4 = r11
        L_0x0124:
            java.lang.String r11 = "RequestBody ========>\n"
            r7.append(r11)
            boolean r11 = b(r5)
            if (r11 == 0) goto L_0x014f
            java.lang.String r3 = r5.R2(r4)
            com.google.gson.Gson r4 = r1.f45960a     // Catch:{ Exception -> 0x0148 }
            java.lang.Object r4 = r4.n(r3, r14)     // Catch:{ Exception -> 0x0148 }
            com.google.gson.i r4 = (com.google.gson.i) r4     // Catch:{ Exception -> 0x0148 }
            com.google.gson.Gson r5 = r1.f45960a     // Catch:{ Exception -> 0x0148 }
            java.lang.String r4 = r5.y(r4)     // Catch:{ Exception -> 0x0148 }
            r7.append(r4)     // Catch:{ Exception -> 0x0148 }
            r7.append(r6)     // Catch:{ Exception -> 0x0148 }
            goto L_0x015c
        L_0x0148:
            r7.append(r3)
            r7.append(r6)
            goto L_0x015c
        L_0x014f:
            r7.append(r13)
            long r3 = r3.a()
            r7.append(r3)
            r7.append(r15)
        L_0x015c:
            java.lang.String r3 = "<================ END\n"
            r7.append(r3)
        L_0x0161:
            okhttp3.logging.HttpLoggingInterceptor$a r3 = r1.f45961b
            java.lang.String r4 = r7.toString()
            r3.log(r4)
            long r3 = java.lang.System.nanoTime()
            r5 = r23
            okhttp3.d0 r5 = r5.c(r0)     // Catch:{ Exception -> 0x0355 }
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r20 = java.lang.System.nanoTime()
            long r3 = r20 - r3
            long r3 = r0.toMillis(r3)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r11 = "Response of Request@["
            r0.append(r11)
            r0.append(r2)
            java.lang.String r2 = "]\n"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            java.lang.String r0 = "ResponseHeaders {\n"
            r7.append(r0)
            r7.append(r10)
            okhttp3.Protocol r0 = r5.F()
            r7.append(r0)
            r7.append(r8)
            java.lang.String r0 = "  code="
            r7.append(r0)
            int r0 = r5.h()
            r7.append(r0)
            r7.append(r8)
            java.lang.String r0 = "  message="
            r7.append(r0)
            java.lang.String r0 = r5.z()
            r7.append(r0)
            r7.append(r8)
            r7.append(r9)
            okhttp3.b0 r0 = r5.M()
            okhttp3.v r0 = r0.k()
            r7.append(r0)
            r7.append(r6)
            okhttp3.e0 r2 = r5.a()
            if (r2 != 0) goto L_0x01f4
            r7.append(r12)
            java.lang.String r0 = "Null ResponseBody.\n"
        L_0x01e7:
            r7.append(r0)
        L_0x01ea:
            okhttp3.logging.HttpLoggingInterceptor$a r0 = r1.f45961b
            java.lang.String r2 = r7.toString()
            r0.log(r2)
            return r5
        L_0x01f4:
            long r8 = r2.h()
            r10 = -1
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 == 0) goto L_0x0210
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r10 = "-byte"
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            goto L_0x0212
        L_0x0210:
            java.lang.String r0 = "unknown-length"
        L_0x0212:
            java.lang.String r10 = "  (cost: "
            r7.append(r10)
            r7.append(r3)
            java.lang.String r3 = "ms"
            r7.append(r3)
            java.lang.String r3 = ", "
            r7.append(r3)
            r7.append(r0)
            java.lang.String r0 = " body)\n\n"
            r7.append(r0)
            okhttp3.u r0 = r5.r()
            int r3 = r0.l()
            r4 = 0
        L_0x0235:
            if (r4 >= r3) goto L_0x0259
            java.lang.String r10 = r0.g(r4)
            r11 = r19
            r7.append(r11)
            r7.append(r10)
            r10 = r17
            r7.append(r10)
            r23 = r3
            java.lang.String r3 = r0.n(r4)
            r7.append(r3)
            r7.append(r6)
            int r4 = r4 + 1
            r3 = r23
            goto L_0x0235
        L_0x0259:
            r7.append(r12)
            boolean r0 = okhttp3.internal.http.e.c(r5)
            java.lang.String r3 = "========> END\n"
            if (r0 != 0) goto L_0x0268
        L_0x0264:
            r7.append(r3)
            goto L_0x01ea
        L_0x0268:
            okhttp3.u r0 = r5.r()
            boolean r0 = a(r0)
            if (r0 == 0) goto L_0x027b
            r0 = r18
            r7.append(r0)
            r7.append(r6)
            goto L_0x0264
        L_0x027b:
            okio.e r0 = r2.x()
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r0.request(r3)
            okio.c r3 = r0.buffer()
            java.lang.String r0 = "Content-Encoding"
            r4 = r16
            java.lang.String r0 = r4.d(r0)
            java.lang.String r4 = "gzip"
            boolean r0 = r4.equalsIgnoreCase(r0)
            r4 = 0
            if (r0 == 0) goto L_0x02de
            long r10 = r3.x1()
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            okio.k r11 = new okio.k     // Catch:{ Exception -> 0x02c6 }
            okio.c r0 = r3.clone()     // Catch:{ Exception -> 0x02c6 }
            r11.<init>(r0)     // Catch:{ Exception -> 0x02c6 }
            okio.c r4 = new okio.c     // Catch:{ Exception -> 0x02c1, all -> 0x02be }
            r4.<init>()     // Catch:{ Exception -> 0x02c1, all -> 0x02be }
            r4.U0(r11)     // Catch:{ Exception -> 0x02bb, all -> 0x02be }
            r11.close()
            r3 = r4
        L_0x02b9:
            r4 = r10
            goto L_0x02de
        L_0x02bb:
            r0 = move-exception
            r3 = r4
            goto L_0x02c2
        L_0x02be:
            r0 = move-exception
            r4 = r11
            goto L_0x02d8
        L_0x02c1:
            r0 = move-exception
        L_0x02c2:
            r4 = r11
            goto L_0x02c7
        L_0x02c4:
            r0 = move-exception
            goto L_0x02d8
        L_0x02c6:
            r0 = move-exception
        L_0x02c7:
            java.lang.String r11 = "Parse gzip body failed. Exception: "
            r7.append(r11)     // Catch:{ all -> 0x02c4 }
            r7.append(r0)     // Catch:{ all -> 0x02c4 }
            r7.append(r6)     // Catch:{ all -> 0x02c4 }
            if (r4 == 0) goto L_0x02b9
            r4.close()
            goto L_0x02b9
        L_0x02d8:
            if (r4 == 0) goto L_0x02dd
            r4.close()
        L_0x02dd:
            throw r0
        L_0x02de:
            java.nio.charset.Charset r0 = f45959c
            okhttp3.x r2 = r2.j()
            if (r2 == 0) goto L_0x02ed
            java.nio.charset.Charset r2 = r2.b(r0)
            if (r2 == 0) goto L_0x02ed
            r0 = r2
        L_0x02ed:
            java.lang.String r2 = "ResponseBody ========>\n"
            r7.append(r2)
            boolean r2 = b(r3)
            if (r2 != 0) goto L_0x030a
            r7.append(r13)
            long r2 = r3.x1()
            r7.append(r2)
            r7.append(r15)
            r7.append(r12)
            goto L_0x01ea
        L_0x030a:
            r10 = 0
            int r2 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r2 == 0) goto L_0x0333
            okio.c r2 = r3.clone()
            java.lang.String r0 = r2.R2(r0)
            com.google.gson.Gson r2 = r1.f45960a     // Catch:{ Exception -> 0x032d }
            java.lang.Object r2 = r2.n(r0, r14)     // Catch:{ Exception -> 0x032d }
            com.google.gson.i r2 = (com.google.gson.i) r2     // Catch:{ Exception -> 0x032d }
            com.google.gson.Gson r8 = r1.f45960a     // Catch:{ Exception -> 0x032d }
            java.lang.String r2 = r8.y(r2)     // Catch:{ Exception -> 0x032d }
            r7.append(r2)     // Catch:{ Exception -> 0x032d }
            r7.append(r6)     // Catch:{ Exception -> 0x032d }
            goto L_0x0333
        L_0x032d:
            r7.append(r0)
            r7.append(r6)
        L_0x0333:
            java.lang.String r0 = "("
            r7.append(r0)
            long r2 = r3.x1()
            r7.append(r2)
            if (r4 == 0) goto L_0x034c
            java.lang.String r0 = "-byte, "
            r7.append(r0)
            r7.append(r4)
            java.lang.String r0 = "-gzipped-byte body)\n"
            goto L_0x034e
        L_0x034c:
            java.lang.String r0 = "-byte body)\n"
        L_0x034e:
            r7.append(r0)
            java.lang.String r0 = "<================= END\n\n"
            goto L_0x01e7
        L_0x0355:
            r0 = move-exception
            r2 = r0
            okhttp3.logging.HttpLoggingInterceptor$a r0 = r1.f45961b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "<-- HTTP FAILED: "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            r0.log(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.cloud.https.p.intercept(okhttp3.w$a):okhttp3.d0");
    }
}
