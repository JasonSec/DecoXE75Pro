package okhttp3.internal.cache;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.internal.http.d;
import okhttp3.internal.http.e;
import okhttp3.u;

public final class c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final b0 f93509a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final d0 f93510b;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final long f93511a;

        /* renamed from: b  reason: collision with root package name */
        final b0 f93512b;

        /* renamed from: c  reason: collision with root package name */
        final d0 f93513c;

        /* renamed from: d  reason: collision with root package name */
        private Date f93514d;

        /* renamed from: e  reason: collision with root package name */
        private String f93515e;

        /* renamed from: f  reason: collision with root package name */
        private Date f93516f;

        /* renamed from: g  reason: collision with root package name */
        private String f93517g;

        /* renamed from: h  reason: collision with root package name */
        private Date f93518h;

        /* renamed from: i  reason: collision with root package name */
        private long f93519i;

        /* renamed from: j  reason: collision with root package name */
        private long f93520j;

        /* renamed from: k  reason: collision with root package name */
        private String f93521k;

        /* renamed from: l  reason: collision with root package name */
        private int f93522l = -1;

        public a(long j10, b0 b0Var, d0 d0Var) {
            this.f93511a = j10;
            this.f93512b = b0Var;
            this.f93513c = d0Var;
            if (d0Var != null) {
                this.f93519i = d0Var.N();
                this.f93520j = d0Var.I();
                u r10 = d0Var.r();
                int l10 = r10.l();
                for (int i10 = 0; i10 < l10; i10++) {
                    String g10 = r10.g(i10);
                    String n10 = r10.n(i10);
                    if ("Date".equalsIgnoreCase(g10)) {
                        this.f93514d = d.b(n10);
                        this.f93515e = n10;
                    } else if ("Expires".equalsIgnoreCase(g10)) {
                        this.f93518h = d.b(n10);
                    } else if ("Last-Modified".equalsIgnoreCase(g10)) {
                        this.f93516f = d.b(n10);
                        this.f93517g = n10;
                    } else if ("ETag".equalsIgnoreCase(g10)) {
                        this.f93521k = n10;
                    } else if ("Age".equalsIgnoreCase(g10)) {
                        this.f93522l = e.h(n10, -1);
                    }
                }
            }
        }

        private long a() {
            Date date = this.f93514d;
            long j10 = 0;
            if (date != null) {
                j10 = Math.max(0, this.f93520j - date.getTime());
            }
            int i10 = this.f93522l;
            if (i10 != -1) {
                j10 = Math.max(j10, TimeUnit.SECONDS.toMillis((long) i10));
            }
            long j11 = this.f93520j;
            return j10 + (j11 - this.f93519i) + (this.f93511a - j11);
        }

        private long b() {
            okhttp3.d c10 = this.f93513c.c();
            if (c10.e() != -1) {
                return TimeUnit.SECONDS.toMillis((long) c10.e());
            }
            if (this.f93518h != null) {
                Date date = this.f93514d;
                long time = this.f93518h.getTime() - (date != null ? date.getTime() : this.f93520j);
                if (time > 0) {
                    return time;
                }
                return 0;
            } else if (this.f93516f == null || this.f93513c.M().k().F() != null) {
                return 0;
            } else {
                Date date2 = this.f93514d;
                long time2 = (date2 != null ? date2.getTime() : this.f93519i) - this.f93516f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
                return 0;
            }
        }

        private c d() {
            String str;
            if (this.f93513c == null) {
                return new c(this.f93512b, (d0) null);
            }
            if (this.f93512b.f() && this.f93513c.j() == null) {
                return new c(this.f93512b, (d0) null);
            }
            if (!c.a(this.f93513c, this.f93512b)) {
                return new c(this.f93512b, (d0) null);
            }
            okhttp3.d b10 = this.f93512b.b();
            if (b10.i() || e(this.f93512b)) {
                return new c(this.f93512b, (d0) null);
            }
            okhttp3.d c10 = this.f93513c.c();
            long a10 = a();
            long b11 = b();
            if (b10.e() != -1) {
                b11 = Math.min(b11, TimeUnit.SECONDS.toMillis((long) b10.e()));
            }
            long j10 = 0;
            long millis = b10.g() != -1 ? TimeUnit.SECONDS.toMillis((long) b10.g()) : 0;
            if (!c10.h() && b10.f() != -1) {
                j10 = TimeUnit.SECONDS.toMillis((long) b10.f());
            }
            if (!c10.i()) {
                long j11 = millis + a10;
                if (j11 < j10 + b11) {
                    d0.a B = this.f93513c.B();
                    if (j11 >= b11) {
                        B.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (a10 > 86400000 && f()) {
                        B.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c((b0) null, B.c());
                }
            }
            String str2 = this.f93521k;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.f93516f != null) {
                    str2 = this.f93517g;
                } else if (this.f93514d == null) {
                    return new c(this.f93512b, (d0) null);
                } else {
                    str2 = this.f93515e;
                }
                str = "If-Modified-Since";
            }
            u.a i10 = this.f93512b.e().i();
            okhttp3.internal.a.f93480a.b(i10, str, str2);
            return new c(this.f93512b.h().i(i10.h()).b(), this.f93513c);
        }

        private static boolean e(b0 b0Var) {
            return (b0Var.c("If-Modified-Since") == null && b0Var.c("If-None-Match") == null) ? false : true;
        }

        private boolean f() {
            return this.f93513c.c().e() == -1 && this.f93518h == null;
        }

        public c c() {
            c d10 = d();
            return (d10.f93509a == null || !this.f93512b.b().l()) ? d10 : new c((b0) null, (d0) null);
        }
    }

    c(b0 b0Var, d0 d0Var) {
        this.f93509a = b0Var;
        this.f93510b = d0Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0056, code lost:
        if (r3.c().c() == false) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0059, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(okhttp3.d0 r3, okhttp3.b0 r4) {
        /*
            int r0 = r3.h()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L_0x005a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L_0x0031
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L_0x005a
            switch(r0) {
                case 300: goto L_0x005a;
                case 301: goto L_0x005a;
                case 302: goto L_0x0031;
                default: goto L_0x0030;
            }
        L_0x0030:
            goto L_0x0059
        L_0x0031:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.l(r0)
            if (r0 != 0) goto L_0x005a
            okhttp3.d r0 = r3.c()
            int r0 = r0.e()
            r1 = -1
            if (r0 != r1) goto L_0x005a
            okhttp3.d r0 = r3.c()
            boolean r0 = r0.d()
            if (r0 != 0) goto L_0x005a
            okhttp3.d r0 = r3.c()
            boolean r0 = r0.c()
            if (r0 == 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            return r2
        L_0x005a:
            okhttp3.d r3 = r3.c()
            boolean r3 = r3.j()
            if (r3 != 0) goto L_0x006f
            okhttp3.d r3 = r4.b()
            boolean r3 = r3.j()
            if (r3 != 0) goto L_0x006f
            r2 = 1
        L_0x006f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.c.a(okhttp3.d0, okhttp3.b0):boolean");
    }
}
