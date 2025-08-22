package androidx.camera.camera2.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.p1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RequiresApi(21)
public final class d extends p1<c> {

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<c> f2815a = new ArrayList();

        a(List<c> list) {
            for (c add : list) {
                this.f2815a.add(add);
            }
        }

        @NonNull
        public List<c> a() {
            return this.f2815a;
        }

        public void b() {
            for (c d10 : this.f2815a) {
                d10.d();
            }
        }

        @NonNull
        public List<j0> c() {
            ArrayList arrayList = new ArrayList();
            for (c e10 : this.f2815a) {
                j0 e11 = e10.e();
                if (e11 != null) {
                    arrayList.add(e11);
                }
            }
            return arrayList;
        }

        @NonNull
        public List<j0> d() {
            ArrayList arrayList = new ArrayList();
            for (c f10 : this.f2815a) {
                j0 f11 = f10.f();
                if (f11 != null) {
                    arrayList.add(f11);
                }
            }
            return arrayList;
        }

        @NonNull
        public List<j0> e() {
            ArrayList arrayList = new ArrayList();
            for (c g10 : this.f2815a) {
                j0 g11 = g10.g();
                if (g11 != null) {
                    arrayList.add(g11);
                }
            }
            return arrayList;
        }

        @NonNull
        public List<j0> f() {
            ArrayList arrayList = new ArrayList();
            for (c h10 : this.f2815a) {
                j0 h11 = h10.h();
                if (h11 != null) {
                    arrayList.add(h11);
                }
            }
            return arrayList;
        }
    }

    public d(@NonNull c... cVarArr) {
        a(Arrays.asList(cVarArr));
    }

    @NonNull
    public static d e() {
        return new d(new c[0]);
    }

    @NonNull
    /* renamed from: b */
    public p1<c> clone() {
        d e10 = e();
        e10.a(c());
        return e10;
    }

    @NonNull
    public a d() {
        return new a(c());
    }
}
