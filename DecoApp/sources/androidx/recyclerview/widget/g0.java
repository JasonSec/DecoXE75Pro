package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.collection.h;

interface g0 {

    public static class a implements g0 {

        /* renamed from: a  reason: collision with root package name */
        long f13436a = 0;

        /* renamed from: androidx.recyclerview.widget.g0$a$a  reason: collision with other inner class name */
        class C0127a implements d {

            /* renamed from: a  reason: collision with root package name */
            private final h<Long> f13437a = new h<>();

            C0127a() {
            }

            public long a(long j10) {
                Long i10 = this.f13437a.i(j10);
                if (i10 == null) {
                    i10 = Long.valueOf(a.this.b());
                    this.f13437a.p(j10, i10);
                }
                return i10.longValue();
            }
        }

        @NonNull
        public d a() {
            return new C0127a();
        }

        /* access modifiers changed from: package-private */
        public long b() {
            long j10 = this.f13436a;
            this.f13436a = 1 + j10;
            return j10;
        }
    }

    public static class b implements g0 {

        /* renamed from: a  reason: collision with root package name */
        private final d f13439a = new a();

        class a implements d {
            a() {
            }

            public long a(long j10) {
                return -1;
            }
        }

        @NonNull
        public d a() {
            return this.f13439a;
        }
    }

    public static class c implements g0 {

        /* renamed from: a  reason: collision with root package name */
        private final d f13441a = new a();

        class a implements d {
            a() {
            }

            public long a(long j10) {
                return j10;
            }
        }

        @NonNull
        public d a() {
            return this.f13441a;
        }
    }

    public interface d {
        long a(long j10);
    }

    @NonNull
    d a();
}
