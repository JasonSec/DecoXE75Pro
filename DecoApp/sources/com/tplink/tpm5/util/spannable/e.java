package com.tplink.tpm5.util.spannable;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final Integer f79582a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f79583b;

    public static final class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public Integer f79584a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public Integer f79585b;

        public b() {
        }

        public b(e eVar) {
            this.f79584a = eVar.a();
            this.f79585b = eVar.b();
        }

        public e c() {
            return new e(this);
        }

        public b d(Integer num) {
            this.f79584a = num;
            return this;
        }

        public b e(Integer num) {
            this.f79585b = num;
            return this;
        }
    }

    private e(b bVar) {
        this.f79582a = bVar.f79584a;
        this.f79583b = bVar.f79585b;
    }

    public Integer a() {
        return this.f79582a;
    }

    public Integer b() {
        return this.f79583b;
    }
}
