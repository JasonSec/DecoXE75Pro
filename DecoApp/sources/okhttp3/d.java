package okhttp3;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import org.xbill.DNS.TTL;

public final class d {

    /* renamed from: n  reason: collision with root package name */
    public static final d f93340n = new a().f().a();

    /* renamed from: o  reason: collision with root package name */
    public static final d f93341o = new a().i().d(Integer.MAX_VALUE, TimeUnit.SECONDS).a();

    /* renamed from: a  reason: collision with root package name */
    private final boolean f93342a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f93343b;

    /* renamed from: c  reason: collision with root package name */
    private final int f93344c;

    /* renamed from: d  reason: collision with root package name */
    private final int f93345d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f93346e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f93347f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f93348g;

    /* renamed from: h  reason: collision with root package name */
    private final int f93349h;

    /* renamed from: i  reason: collision with root package name */
    private final int f93350i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f93351j;

    /* renamed from: k  reason: collision with root package name */
    private final boolean f93352k;

    /* renamed from: l  reason: collision with root package name */
    private final boolean f93353l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    String f93354m;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f93355a;

        /* renamed from: b  reason: collision with root package name */
        boolean f93356b;

        /* renamed from: c  reason: collision with root package name */
        int f93357c = -1;

        /* renamed from: d  reason: collision with root package name */
        int f93358d = -1;

        /* renamed from: e  reason: collision with root package name */
        int f93359e = -1;

        /* renamed from: f  reason: collision with root package name */
        boolean f93360f;

        /* renamed from: g  reason: collision with root package name */
        boolean f93361g;

        /* renamed from: h  reason: collision with root package name */
        boolean f93362h;

        public d a() {
            return new d(this);
        }

        public a b() {
            this.f93362h = true;
            return this;
        }

        public a c(int i10, TimeUnit timeUnit) {
            if (i10 >= 0) {
                long seconds = timeUnit.toSeconds((long) i10);
                this.f93357c = seconds > TTL.MAX_VALUE ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxAge < 0: " + i10);
        }

        public a d(int i10, TimeUnit timeUnit) {
            if (i10 >= 0) {
                long seconds = timeUnit.toSeconds((long) i10);
                this.f93358d = seconds > TTL.MAX_VALUE ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i10);
        }

        public a e(int i10, TimeUnit timeUnit) {
            if (i10 >= 0) {
                long seconds = timeUnit.toSeconds((long) i10);
                this.f93359e = seconds > TTL.MAX_VALUE ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("minFresh < 0: " + i10);
        }

        public a f() {
            this.f93355a = true;
            return this;
        }

        public a g() {
            this.f93356b = true;
            return this;
        }

        public a h() {
            this.f93361g = true;
            return this;
        }

        public a i() {
            this.f93360f = true;
            return this;
        }
    }

    d(a aVar) {
        this.f93342a = aVar.f93355a;
        this.f93343b = aVar.f93356b;
        this.f93344c = aVar.f93357c;
        this.f93345d = -1;
        this.f93346e = false;
        this.f93347f = false;
        this.f93348g = false;
        this.f93349h = aVar.f93358d;
        this.f93350i = aVar.f93359e;
        this.f93351j = aVar.f93360f;
        this.f93352k = aVar.f93361g;
        this.f93353l = aVar.f93362h;
    }

    private d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, @Nullable String str) {
        this.f93342a = z10;
        this.f93343b = z11;
        this.f93344c = i10;
        this.f93345d = i11;
        this.f93346e = z12;
        this.f93347f = z13;
        this.f93348g = z14;
        this.f93349h = i12;
        this.f93350i = i13;
        this.f93351j = z15;
        this.f93352k = z16;
        this.f93353l = z17;
        this.f93354m = str;
    }

    private String a() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f93342a) {
            sb2.append("no-cache, ");
        }
        if (this.f93343b) {
            sb2.append("no-store, ");
        }
        if (this.f93344c != -1) {
            sb2.append("max-age=");
            sb2.append(this.f93344c);
            sb2.append(", ");
        }
        if (this.f93345d != -1) {
            sb2.append("s-maxage=");
            sb2.append(this.f93345d);
            sb2.append(", ");
        }
        if (this.f93346e) {
            sb2.append("private, ");
        }
        if (this.f93347f) {
            sb2.append("public, ");
        }
        if (this.f93348g) {
            sb2.append("must-revalidate, ");
        }
        if (this.f93349h != -1) {
            sb2.append("max-stale=");
            sb2.append(this.f93349h);
            sb2.append(", ");
        }
        if (this.f93350i != -1) {
            sb2.append("min-fresh=");
            sb2.append(this.f93350i);
            sb2.append(", ");
        }
        if (this.f93351j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f93352k) {
            sb2.append("no-transform, ");
        }
        if (this.f93353l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        return sb2.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0041  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static okhttp3.d m(okhttp3.u r22) {
        /*
            r0 = r22
            int r1 = r22.l()
            r6 = 0
            r7 = 1
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = -1
            r12 = -1
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = -1
            r17 = -1
            r18 = 0
            r19 = 0
            r20 = 0
        L_0x001a:
            if (r6 >= r1) goto L_0x013f
            java.lang.String r2 = r0.g(r6)
            java.lang.String r5 = r0.n(r6)
            java.lang.String r3 = "Cache-Control"
            boolean r3 = r2.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x0031
            if (r8 == 0) goto L_0x002f
            goto L_0x0039
        L_0x002f:
            r8 = r5
            goto L_0x003a
        L_0x0031:
            java.lang.String r3 = "Pragma"
            boolean r2 = r2.equalsIgnoreCase(r3)
            if (r2 == 0) goto L_0x0138
        L_0x0039:
            r7 = 0
        L_0x003a:
            r2 = 0
        L_0x003b:
            int r3 = r5.length()
            if (r2 >= r3) goto L_0x0138
            java.lang.String r3 = "=,;"
            int r3 = okhttp3.internal.http.e.n(r5, r2, r3)
            java.lang.String r2 = r5.substring(r2, r3)
            java.lang.String r2 = r2.trim()
            int r4 = r5.length()
            if (r3 == r4) goto L_0x0099
            char r4 = r5.charAt(r3)
            r0 = 44
            if (r4 == r0) goto L_0x0099
            char r0 = r5.charAt(r3)
            r4 = 59
            if (r0 != r4) goto L_0x0066
            goto L_0x0099
        L_0x0066:
            int r3 = r3 + 1
            int r0 = okhttp3.internal.http.e.o(r5, r3)
            int r3 = r5.length()
            if (r0 >= r3) goto L_0x0089
            char r3 = r5.charAt(r0)
            r4 = 34
            if (r3 != r4) goto L_0x0089
            int r0 = r0 + 1
            java.lang.String r3 = "\""
            int r3 = okhttp3.internal.http.e.n(r5, r0, r3)
            java.lang.String r0 = r5.substring(r0, r3)
            r4 = 1
            int r3 = r3 + r4
            goto L_0x009d
        L_0x0089:
            r4 = 1
            java.lang.String r3 = ",;"
            int r3 = okhttp3.internal.http.e.n(r5, r0, r3)
            java.lang.String r0 = r5.substring(r0, r3)
            java.lang.String r0 = r0.trim()
            goto L_0x009d
        L_0x0099:
            r4 = 1
            int r3 = r3 + 1
            r0 = 0
        L_0x009d:
            java.lang.String r4 = "no-cache"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00a9
            r4 = -1
            r9 = 1
            goto L_0x0133
        L_0x00a9:
            java.lang.String r4 = "no-store"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00b5
            r4 = -1
            r10 = 1
            goto L_0x0133
        L_0x00b5:
            java.lang.String r4 = "max-age"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00c4
            r4 = -1
            int r11 = okhttp3.internal.http.e.h(r0, r4)
            goto L_0x0133
        L_0x00c4:
            java.lang.String r4 = "s-maxage"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00d2
            r4 = -1
            int r12 = okhttp3.internal.http.e.h(r0, r4)
            goto L_0x0133
        L_0x00d2:
            java.lang.String r4 = "private"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00dd
            r4 = -1
            r13 = 1
            goto L_0x0133
        L_0x00dd:
            java.lang.String r4 = "public"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00e8
            r4 = -1
            r14 = 1
            goto L_0x0133
        L_0x00e8:
            java.lang.String r4 = "must-revalidate"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x00f3
            r4 = -1
            r15 = 1
            goto L_0x0133
        L_0x00f3:
            java.lang.String r4 = "max-stale"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x0104
            r2 = 2147483647(0x7fffffff, float:NaN)
            int r16 = okhttp3.internal.http.e.h(r0, r2)
            r4 = -1
            goto L_0x0133
        L_0x0104:
            java.lang.String r4 = "min-fresh"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 == 0) goto L_0x0112
            r4 = -1
            int r17 = okhttp3.internal.http.e.h(r0, r4)
            goto L_0x0133
        L_0x0112:
            r4 = -1
            java.lang.String r0 = "only-if-cached"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L_0x011e
            r18 = 1
            goto L_0x0133
        L_0x011e:
            java.lang.String r0 = "no-transform"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L_0x0129
            r19 = 1
            goto L_0x0133
        L_0x0129:
            java.lang.String r0 = "immutable"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L_0x0133
            r20 = 1
        L_0x0133:
            r0 = r22
            r2 = r3
            goto L_0x003b
        L_0x0138:
            r4 = -1
            int r6 = r6 + 1
            r0 = r22
            goto L_0x001a
        L_0x013f:
            if (r7 != 0) goto L_0x0144
            r21 = 0
            goto L_0x0146
        L_0x0144:
            r21 = r8
        L_0x0146:
            okhttp3.d r0 = new okhttp3.d
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.d.m(okhttp3.u):okhttp3.d");
    }

    public boolean b() {
        return this.f93353l;
    }

    public boolean c() {
        return this.f93346e;
    }

    public boolean d() {
        return this.f93347f;
    }

    public int e() {
        return this.f93344c;
    }

    public int f() {
        return this.f93349h;
    }

    public int g() {
        return this.f93350i;
    }

    public boolean h() {
        return this.f93348g;
    }

    public boolean i() {
        return this.f93342a;
    }

    public boolean j() {
        return this.f93343b;
    }

    public boolean k() {
        return this.f93352k;
    }

    public boolean l() {
        return this.f93351j;
    }

    public int n() {
        return this.f93345d;
    }

    public String toString() {
        String str = this.f93354m;
        if (str != null) {
            return str;
        }
        String a10 = a();
        this.f93354m = a10;
        return a10;
    }
}
