package androidx.paging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.u;

class k {

    static class a extends j.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f12950a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f12951b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ j f12952c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ j.f f12953d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f12954e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f12955f;

        a(j jVar, int i10, j jVar2, j.f fVar, int i11, int i12) {
            this.f12950a = jVar;
            this.f12951b = i10;
            this.f12952c = jVar2;
            this.f12953d = fVar;
            this.f12954e = i11;
            this.f12955f = i12;
        }

        public boolean a(int i10, int i11) {
            Object obj = this.f12950a.get(i10 + this.f12951b);
            j jVar = this.f12952c;
            Object obj2 = jVar.get(i11 + jVar.n());
            if (obj == obj2) {
                return true;
            }
            if (obj == null || obj2 == null) {
                return false;
            }
            return this.f12953d.a(obj, obj2);
        }

        public boolean b(int i10, int i11) {
            Object obj = this.f12950a.get(i10 + this.f12951b);
            j jVar = this.f12952c;
            Object obj2 = jVar.get(i11 + jVar.n());
            if (obj == obj2) {
                return true;
            }
            if (obj == null || obj2 == null) {
                return false;
            }
            return this.f12953d.b(obj, obj2);
        }

        @Nullable
        public Object c(int i10, int i11) {
            Object obj = this.f12950a.get(i10 + this.f12951b);
            j jVar = this.f12952c;
            Object obj2 = jVar.get(i11 + jVar.n());
            if (obj == null || obj2 == null) {
                return null;
            }
            return this.f12953d.c(obj, obj2);
        }

        public int d() {
            return this.f12955f;
        }

        public int e() {
            return this.f12954e;
        }
    }

    private static class b implements u {

        /* renamed from: a  reason: collision with root package name */
        private final int f12956a;

        /* renamed from: b  reason: collision with root package name */
        private final u f12957b;

        b(int i10, u uVar) {
            this.f12956a = i10;
            this.f12957b = uVar;
        }

        public void a(int i10, int i11) {
            this.f12957b.a(i10 + this.f12956a, i11);
        }

        public void b(int i10, int i11) {
            this.f12957b.b(i10 + this.f12956a, i11);
        }

        public void c(int i10, int i11, Object obj) {
            this.f12957b.c(i10 + this.f12956a, i11, obj);
        }

        public void d(int i10, int i11) {
            u uVar = this.f12957b;
            int i12 = this.f12956a;
            uVar.d(i10 + i12, i11 + i12);
        }
    }

    private k() {
    }

    static <T> j.e a(j<T> jVar, j<T> jVar2, j.f<T> fVar) {
        int f10 = jVar.f();
        int f11 = jVar2.f();
        return j.c(new a(jVar, f10, jVar2, fVar, (jVar.size() - f10) - jVar.i(), (jVar2.size() - f11) - jVar2.i()), true);
    }

    static <T> void b(u uVar, j<T> jVar, j<T> jVar2, j.e eVar) {
        int i10 = jVar.i();
        int i11 = jVar2.i();
        int f10 = jVar.f();
        int f11 = jVar2.f();
        if (i10 == 0 && i11 == 0 && f10 == 0 && f11 == 0) {
            eVar.d(uVar);
            return;
        }
        if (i10 > i11) {
            int i12 = i10 - i11;
            uVar.b(jVar.size() - i12, i12);
        } else if (i10 < i11) {
            uVar.a(jVar.size(), i11 - i10);
        }
        if (f10 > f11) {
            uVar.b(0, f10 - f11);
        } else if (f10 < f11) {
            uVar.a(0, f11 - f10);
        }
        if (f11 != 0) {
            eVar.d(new b(f11, uVar));
        } else {
            eVar.d(uVar);
        }
    }

    static int c(@NonNull j.e eVar, @NonNull j jVar, @NonNull j jVar2, int i10) {
        int f10 = jVar.f();
        int i11 = i10 - f10;
        int size = (jVar.size() - f10) - jVar.i();
        if (i11 >= 0 && i11 < size) {
            for (int i12 = 0; i12 < 30; i12++) {
                int i13 = ((i12 / 2) * (i12 % 2 == 1 ? -1 : 1)) + i11;
                if (i13 >= 0 && i13 < jVar.w()) {
                    try {
                        int c10 = eVar.c(i13);
                        if (c10 != -1) {
                            return c10 + jVar2.n();
                        }
                    } catch (IndexOutOfBoundsException unused) {
                    }
                }
            }
        }
        return Math.max(0, Math.min(i10, jVar2.size() - 1));
    }
}
