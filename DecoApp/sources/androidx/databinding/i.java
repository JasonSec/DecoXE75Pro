package androidx.databinding;

import androidx.annotation.NonNull;
import androidx.core.util.q;
import androidx.databinding.c;
import androidx.databinding.m;

public class i extends c<m.a, m, b> {

    /* renamed from: g  reason: collision with root package name */
    private static final q.c<b> f10326g = new q.c<>(10);

    /* renamed from: h  reason: collision with root package name */
    private static final int f10327h = 0;

    /* renamed from: i  reason: collision with root package name */
    private static final int f10328i = 1;

    /* renamed from: j  reason: collision with root package name */
    private static final int f10329j = 2;

    /* renamed from: k  reason: collision with root package name */
    private static final int f10330k = 3;

    /* renamed from: l  reason: collision with root package name */
    private static final int f10331l = 4;

    /* renamed from: m  reason: collision with root package name */
    private static final c.a<m.a, m, b> f10332m = new a();

    class a extends c.a<m.a, m, b> {
        a() {
        }

        /* renamed from: b */
        public void a(m.a aVar, m mVar, int i10, b bVar) {
            if (i10 == 1) {
                aVar.f(mVar, bVar.f10333a, bVar.f10334b);
            } else if (i10 == 2) {
                aVar.g(mVar, bVar.f10333a, bVar.f10334b);
            } else if (i10 == 3) {
                aVar.h(mVar, bVar.f10333a, bVar.f10335c, bVar.f10334b);
            } else if (i10 != 4) {
                aVar.a(mVar);
            } else {
                aVar.i(mVar, bVar.f10333a, bVar.f10334b);
            }
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f10333a;

        /* renamed from: b  reason: collision with root package name */
        public int f10334b;

        /* renamed from: c  reason: collision with root package name */
        public int f10335c;

        b() {
        }
    }

    public i() {
        super(f10332m);
    }

    private static b r(int i10, int i11, int i12) {
        b acquire = f10326g.acquire();
        if (acquire == null) {
            acquire = new b();
        }
        acquire.f10333a = i10;
        acquire.f10335c = i11;
        acquire.f10334b = i12;
        return acquire;
    }

    /* renamed from: s */
    public synchronized void i(@NonNull m mVar, int i10, b bVar) {
        super.i(mVar, i10, bVar);
        if (bVar != null) {
            f10326g.a(bVar);
        }
    }

    public void t(@NonNull m mVar) {
        i(mVar, 0, (b) null);
    }

    public void u(@NonNull m mVar, int i10, int i11) {
        i(mVar, 1, r(i10, 0, i11));
    }

    public void v(@NonNull m mVar, int i10, int i11) {
        i(mVar, 2, r(i10, 0, i11));
    }

    public void w(@NonNull m mVar, int i10, int i11, int i12) {
        i(mVar, 3, r(i10, i11, i12));
    }

    public void x(@NonNull m mVar, int i10, int i11) {
        i(mVar, 4, r(i10, 0, i11));
    }
}
