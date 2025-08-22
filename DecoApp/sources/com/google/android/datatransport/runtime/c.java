package com.google.android.datatransport.runtime;

import com.google.android.datatransport.d;
import com.google.android.datatransport.f;
import com.google.android.datatransport.runtime.q;

final class c extends q {

    /* renamed from: a  reason: collision with root package name */
    private final r f21118a;

    /* renamed from: b  reason: collision with root package name */
    private final String f21119b;

    /* renamed from: c  reason: collision with root package name */
    private final d<?> f21120c;

    /* renamed from: d  reason: collision with root package name */
    private final f<?, byte[]> f21121d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.android.datatransport.c f21122e;

    static final class b extends q.a {

        /* renamed from: a  reason: collision with root package name */
        private r f21123a;

        /* renamed from: b  reason: collision with root package name */
        private String f21124b;

        /* renamed from: c  reason: collision with root package name */
        private d<?> f21125c;

        /* renamed from: d  reason: collision with root package name */
        private f<?, byte[]> f21126d;

        /* renamed from: e  reason: collision with root package name */
        private com.google.android.datatransport.c f21127e;

        b() {
        }

        public q a() {
            String str = "";
            if (this.f21123a == null) {
                str = str + " transportContext";
            }
            if (this.f21124b == null) {
                str = str + " transportName";
            }
            if (this.f21125c == null) {
                str = str + " event";
            }
            if (this.f21126d == null) {
                str = str + " transformer";
            }
            if (this.f21127e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f21123a, this.f21124b, this.f21125c, this.f21126d, this.f21127e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        /* access modifiers changed from: package-private */
        public q.a b(com.google.android.datatransport.c cVar) {
            if (cVar != null) {
                this.f21127e = cVar;
                return this;
            }
            throw new NullPointerException("Null encoding");
        }

        /* access modifiers changed from: package-private */
        public q.a c(d<?> dVar) {
            if (dVar != null) {
                this.f21125c = dVar;
                return this;
            }
            throw new NullPointerException("Null event");
        }

        /* access modifiers changed from: package-private */
        public q.a e(f<?, byte[]> fVar) {
            if (fVar != null) {
                this.f21126d = fVar;
                return this;
            }
            throw new NullPointerException("Null transformer");
        }

        public q.a f(r rVar) {
            if (rVar != null) {
                this.f21123a = rVar;
                return this;
            }
            throw new NullPointerException("Null transportContext");
        }

        public q.a g(String str) {
            if (str != null) {
                this.f21124b = str;
                return this;
            }
            throw new NullPointerException("Null transportName");
        }
    }

    private c(r rVar, String str, d<?> dVar, f<?, byte[]> fVar, com.google.android.datatransport.c cVar) {
        this.f21118a = rVar;
        this.f21119b = str;
        this.f21120c = dVar;
        this.f21121d = fVar;
        this.f21122e = cVar;
    }

    public com.google.android.datatransport.c b() {
        return this.f21122e;
    }

    /* access modifiers changed from: package-private */
    public d<?> c() {
        return this.f21120c;
    }

    /* access modifiers changed from: package-private */
    public f<?, byte[]> e() {
        return this.f21121d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f21118a.equals(qVar.f()) && this.f21119b.equals(qVar.g()) && this.f21120c.equals(qVar.c()) && this.f21121d.equals(qVar.e()) && this.f21122e.equals(qVar.b());
    }

    public r f() {
        return this.f21118a;
    }

    public String g() {
        return this.f21119b;
    }

    public int hashCode() {
        return ((((((((this.f21118a.hashCode() ^ 1000003) * 1000003) ^ this.f21119b.hashCode()) * 1000003) ^ this.f21120c.hashCode()) * 1000003) ^ this.f21121d.hashCode()) * 1000003) ^ this.f21122e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f21118a + ", transportName=" + this.f21119b + ", event=" + this.f21120c + ", transformer=" + this.f21121d + ", encoding=" + this.f21122e + "}";
    }
}
