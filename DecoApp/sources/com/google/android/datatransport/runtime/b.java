package com.google.android.datatransport.runtime;

import androidx.annotation.Nullable;
import com.google.android.datatransport.runtime.j;
import java.util.Map;

final class b extends j {

    /* renamed from: a  reason: collision with root package name */
    private final String f21080a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f21081b;

    /* renamed from: c  reason: collision with root package name */
    private final i f21082c;

    /* renamed from: d  reason: collision with root package name */
    private final long f21083d;

    /* renamed from: e  reason: collision with root package name */
    private final long f21084e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, String> f21085f;

    /* renamed from: com.google.android.datatransport.runtime.b$b  reason: collision with other inner class name */
    static final class C0239b extends j.a {

        /* renamed from: a  reason: collision with root package name */
        private String f21086a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f21087b;

        /* renamed from: c  reason: collision with root package name */
        private i f21088c;

        /* renamed from: d  reason: collision with root package name */
        private Long f21089d;

        /* renamed from: e  reason: collision with root package name */
        private Long f21090e;

        /* renamed from: f  reason: collision with root package name */
        private Map<String, String> f21091f;

        C0239b() {
        }

        public j d() {
            String str = "";
            if (this.f21086a == null) {
                str = str + " transportName";
            }
            if (this.f21088c == null) {
                str = str + " encodedPayload";
            }
            if (this.f21089d == null) {
                str = str + " eventMillis";
            }
            if (this.f21090e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f21091f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new b(this.f21086a, this.f21087b, this.f21088c, this.f21089d.longValue(), this.f21090e.longValue(), this.f21091f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        /* access modifiers changed from: protected */
        public Map<String, String> e() {
            Map<String, String> map = this.f21091f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        /* access modifiers changed from: protected */
        public j.a f(Map<String, String> map) {
            if (map != null) {
                this.f21091f = map;
                return this;
            }
            throw new NullPointerException("Null autoMetadata");
        }

        public j.a g(Integer num) {
            this.f21087b = num;
            return this;
        }

        public j.a h(i iVar) {
            if (iVar != null) {
                this.f21088c = iVar;
                return this;
            }
            throw new NullPointerException("Null encodedPayload");
        }

        public j.a i(long j10) {
            this.f21089d = Long.valueOf(j10);
            return this;
        }

        public j.a j(String str) {
            if (str != null) {
                this.f21086a = str;
                return this;
            }
            throw new NullPointerException("Null transportName");
        }

        public j.a k(long j10) {
            this.f21090e = Long.valueOf(j10);
            return this;
        }
    }

    private b(String str, @Nullable Integer num, i iVar, long j10, long j11, Map<String, String> map) {
        this.f21080a = str;
        this.f21081b = num;
        this.f21082c = iVar;
        this.f21083d = j10;
        this.f21084e = j11;
        this.f21085f = map;
    }

    /* access modifiers changed from: protected */
    public Map<String, String> c() {
        return this.f21085f;
    }

    @Nullable
    public Integer d() {
        return this.f21081b;
    }

    public i e() {
        return this.f21082c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0017, code lost:
        r1 = r7.f21081b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 1
            if (r8 != r7) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r8 instanceof com.google.android.datatransport.runtime.j
            r2 = 0
            if (r1 == 0) goto L_0x005b
            com.google.android.datatransport.runtime.j r8 = (com.google.android.datatransport.runtime.j) r8
            java.lang.String r1 = r7.f21080a
            java.lang.String r3 = r8.l()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0059
            java.lang.Integer r1 = r7.f21081b
            if (r1 != 0) goto L_0x0022
            java.lang.Integer r1 = r8.d()
            if (r1 != 0) goto L_0x0059
            goto L_0x002c
        L_0x0022:
            java.lang.Integer r3 = r8.d()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0059
        L_0x002c:
            com.google.android.datatransport.runtime.i r1 = r7.f21082c
            com.google.android.datatransport.runtime.i r3 = r8.e()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0059
            long r3 = r7.f21083d
            long r5 = r8.f()
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x0059
            long r3 = r7.f21084e
            long r5 = r8.m()
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x0059
            java.util.Map<java.lang.String, java.lang.String> r1 = r7.f21085f
            java.util.Map r8 = r8.c()
            boolean r8 = r1.equals(r8)
            if (r8 == 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r0 = r2
        L_0x005a:
            return r0
        L_0x005b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.datatransport.runtime.b.equals(java.lang.Object):boolean");
    }

    public long f() {
        return this.f21083d;
    }

    public int hashCode() {
        int hashCode = (this.f21080a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f21081b;
        int hashCode2 = num == null ? 0 : num.hashCode();
        long j10 = this.f21083d;
        long j11 = this.f21084e;
        return ((((((((hashCode ^ hashCode2) * 1000003) ^ this.f21082c.hashCode()) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f21085f.hashCode();
    }

    public String l() {
        return this.f21080a;
    }

    public long m() {
        return this.f21084e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f21080a + ", code=" + this.f21081b + ", encodedPayload=" + this.f21082c + ", eventMillis=" + this.f21083d + ", uptimeMillis=" + this.f21084e + ", autoMetadata=" + this.f21085f + "}";
    }
}
