package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.i0;

public class e<T> {

    /* renamed from: s  reason: collision with root package name */
    static final String f13369s = "AsyncListUtil";

    /* renamed from: t  reason: collision with root package name */
    static final boolean f13370t = false;

    /* renamed from: a  reason: collision with root package name */
    final Class<T> f13371a;

    /* renamed from: b  reason: collision with root package name */
    final int f13372b;

    /* renamed from: c  reason: collision with root package name */
    final c<T> f13373c;

    /* renamed from: d  reason: collision with root package name */
    final d f13374d;

    /* renamed from: e  reason: collision with root package name */
    final i0<T> f13375e;

    /* renamed from: f  reason: collision with root package name */
    final h0.b<T> f13376f;

    /* renamed from: g  reason: collision with root package name */
    final h0.a<T> f13377g;

    /* renamed from: h  reason: collision with root package name */
    final int[] f13378h = new int[2];

    /* renamed from: i  reason: collision with root package name */
    final int[] f13379i = new int[2];

    /* renamed from: j  reason: collision with root package name */
    final int[] f13380j = new int[2];

    /* renamed from: k  reason: collision with root package name */
    boolean f13381k;

    /* renamed from: l  reason: collision with root package name */
    private int f13382l = 0;

    /* renamed from: m  reason: collision with root package name */
    int f13383m = 0;

    /* renamed from: n  reason: collision with root package name */
    int f13384n = 0;

    /* renamed from: o  reason: collision with root package name */
    int f13385o = 0;

    /* renamed from: p  reason: collision with root package name */
    final SparseIntArray f13386p = new SparseIntArray();

    /* renamed from: q  reason: collision with root package name */
    private final h0.b<T> f13387q;

    /* renamed from: r  reason: collision with root package name */
    private final h0.a<T> f13388r;

    class a implements h0.b<T> {
        a() {
        }

        private boolean d(int i10) {
            return i10 == e.this.f13385o;
        }

        private void e() {
            for (int i10 = 0; i10 < e.this.f13375e.f(); i10++) {
                e eVar = e.this;
                eVar.f13377g.d(eVar.f13375e.c(i10));
            }
            e.this.f13375e.b();
        }

        public void a(int i10, int i11) {
            if (d(i10)) {
                i0.a<T> e10 = e.this.f13375e.e(i11);
                if (e10 == null) {
                    Log.e(e.f13369s, "tile not found @" + i11);
                    return;
                }
                e.this.f13377g.d(e10);
            }
        }

        public void b(int i10, i0.a<T> aVar) {
            if (!d(i10)) {
                e.this.f13377g.d(aVar);
                return;
            }
            i0.a<T> a10 = e.this.f13375e.a(aVar);
            if (a10 != null) {
                Log.e(e.f13369s, "duplicate tile @" + a10.f13509b);
                e.this.f13377g.d(a10);
            }
            int i11 = aVar.f13509b + aVar.f13510c;
            int i12 = 0;
            while (i12 < e.this.f13386p.size()) {
                int keyAt = e.this.f13386p.keyAt(i12);
                if (aVar.f13509b > keyAt || keyAt >= i11) {
                    i12++;
                } else {
                    e.this.f13386p.removeAt(i12);
                    e.this.f13374d.d(keyAt);
                }
            }
        }

        public void c(int i10, int i11) {
            if (d(i10)) {
                e eVar = e.this;
                eVar.f13383m = i11;
                eVar.f13374d.c();
                e eVar2 = e.this;
                eVar2.f13384n = eVar2.f13385o;
                e();
                e eVar3 = e.this;
                eVar3.f13381k = false;
                eVar3.g();
            }
        }
    }

    class b implements h0.a<T> {

        /* renamed from: a  reason: collision with root package name */
        private i0.a<T> f13390a;

        /* renamed from: b  reason: collision with root package name */
        final SparseBooleanArray f13391b = new SparseBooleanArray();

        /* renamed from: c  reason: collision with root package name */
        private int f13392c;

        /* renamed from: d  reason: collision with root package name */
        private int f13393d;

        /* renamed from: e  reason: collision with root package name */
        private int f13394e;

        /* renamed from: f  reason: collision with root package name */
        private int f13395f;

        b() {
        }

        private i0.a<T> e() {
            i0.a<T> aVar = this.f13390a;
            if (aVar != null) {
                this.f13390a = aVar.f13511d;
                return aVar;
            }
            e eVar = e.this;
            return new i0.a<>(eVar.f13371a, eVar.f13372b);
        }

        private void f(i0.a<T> aVar) {
            this.f13391b.put(aVar.f13509b, true);
            e.this.f13376f.b(this.f13392c, aVar);
        }

        private void g(int i10) {
            int b10 = e.this.f13373c.b();
            while (this.f13391b.size() >= b10) {
                int keyAt = this.f13391b.keyAt(0);
                SparseBooleanArray sparseBooleanArray = this.f13391b;
                int keyAt2 = sparseBooleanArray.keyAt(sparseBooleanArray.size() - 1);
                int i11 = this.f13394e - keyAt;
                int i12 = keyAt2 - this.f13395f;
                if (i11 > 0 && (i11 >= i12 || i10 == 2)) {
                    k(keyAt);
                } else if (i12 <= 0) {
                    return;
                } else {
                    if (i11 < i12 || i10 == 1) {
                        k(keyAt2);
                    } else {
                        return;
                    }
                }
            }
        }

        private int h(int i10) {
            return i10 - (i10 % e.this.f13372b);
        }

        private boolean i(int i10) {
            return this.f13391b.get(i10);
        }

        private void j(String str, Object... objArr) {
            Log.d(e.f13369s, "[BKGR] " + String.format(str, objArr));
        }

        private void k(int i10) {
            this.f13391b.delete(i10);
            e.this.f13376f.a(this.f13392c, i10);
        }

        private void l(int i10, int i11, int i12, boolean z10) {
            int i13 = i10;
            while (i13 <= i11) {
                e.this.f13377g.b(z10 ? (i11 + i10) - i13 : i13, i12);
                i13 += e.this.f13372b;
            }
        }

        public void a(int i10, int i11, int i12, int i13, int i14) {
            if (i10 <= i11) {
                int h10 = h(i10);
                int h11 = h(i11);
                this.f13394e = h(i12);
                int h12 = h(i13);
                this.f13395f = h12;
                if (i14 == 1) {
                    l(this.f13394e, h11, i14, true);
                    l(h11 + e.this.f13372b, this.f13395f, i14, false);
                    return;
                }
                l(h10, h12, i14, false);
                l(this.f13394e, h10 - e.this.f13372b, i14, true);
            }
        }

        public void b(int i10, int i11) {
            if (!i(i10)) {
                i0.a e10 = e();
                e10.f13509b = i10;
                int min = Math.min(e.this.f13372b, this.f13393d - i10);
                e10.f13510c = min;
                e.this.f13373c.a(e10.f13508a, e10.f13509b, min);
                g(i11);
                f(e10);
            }
        }

        public void c(int i10) {
            this.f13392c = i10;
            this.f13391b.clear();
            int d10 = e.this.f13373c.d();
            this.f13393d = d10;
            e.this.f13376f.c(this.f13392c, d10);
        }

        public void d(i0.a<T> aVar) {
            e.this.f13373c.c(aVar.f13508a, aVar.f13510c);
            aVar.f13511d = this.f13390a;
            this.f13390a = aVar;
        }
    }

    public static abstract class c<T> {
        @WorkerThread
        public abstract void a(@NonNull T[] tArr, int i10, int i11);

        @WorkerThread
        public int b() {
            return 10;
        }

        @WorkerThread
        public void c(@NonNull T[] tArr, int i10) {
        }

        @WorkerThread
        public abstract int d();
    }

    public static abstract class d {

        /* renamed from: a  reason: collision with root package name */
        public static final int f13397a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f13398b = 1;

        /* renamed from: c  reason: collision with root package name */
        public static final int f13399c = 2;

        @UiThread
        public void a(@NonNull int[] iArr, @NonNull int[] iArr2, int i10) {
            int i11 = iArr[1];
            int i12 = iArr[0];
            int i13 = (i11 - i12) + 1;
            int i14 = i13 / 2;
            iArr2[0] = i12 - (i10 == 1 ? i13 : i14);
            if (i10 != 2) {
                i13 = i14;
            }
            iArr2[1] = i11 + i13;
        }

        @UiThread
        public abstract void b(@NonNull int[] iArr);

        @UiThread
        public abstract void c();

        @UiThread
        public abstract void d(int i10);
    }

    public e(@NonNull Class<T> cls, int i10, @NonNull c<T> cVar, @NonNull d dVar) {
        a aVar = new a();
        this.f13387q = aVar;
        b bVar = new b();
        this.f13388r = bVar;
        this.f13371a = cls;
        this.f13372b = i10;
        this.f13373c = cVar;
        this.f13374d = dVar;
        this.f13375e = new i0<>(i10);
        v vVar = new v();
        this.f13376f = vVar.b(aVar);
        this.f13377g = vVar.a(bVar);
        f();
    }

    private boolean c() {
        return this.f13385o != this.f13384n;
    }

    @Nullable
    public T a(int i10) {
        if (i10 < 0 || i10 >= this.f13383m) {
            throw new IndexOutOfBoundsException(i10 + " is not within 0 and " + this.f13383m);
        }
        T d10 = this.f13375e.d(i10);
        if (d10 == null && !c()) {
            this.f13386p.put(i10, 0);
        }
        return d10;
    }

    public int b() {
        return this.f13383m;
    }

    /* access modifiers changed from: package-private */
    public void d(String str, Object... objArr) {
        Log.d(f13369s, "[MAIN] " + String.format(str, objArr));
    }

    public void e() {
        if (!c()) {
            g();
            this.f13381k = true;
        }
    }

    public void f() {
        this.f13386p.clear();
        h0.a<T> aVar = this.f13377g;
        int i10 = this.f13385o + 1;
        this.f13385o = i10;
        aVar.c(i10);
    }

    /* access modifiers changed from: package-private */
    public void g() {
        int i10;
        this.f13374d.b(this.f13378h);
        int[] iArr = this.f13378h;
        int i11 = iArr[0];
        int i12 = iArr[1];
        if (i11 <= i12 && i11 >= 0 && i12 < this.f13383m) {
            if (this.f13381k) {
                int[] iArr2 = this.f13379i;
                if (i11 <= iArr2[1] && (i10 = iArr2[0]) <= i12) {
                    if (i11 < i10) {
                        this.f13382l = 1;
                    } else if (i11 > i10) {
                        this.f13382l = 2;
                    }
                    int[] iArr3 = this.f13379i;
                    iArr3[0] = i11;
                    iArr3[1] = i12;
                    this.f13374d.a(iArr, this.f13380j, this.f13382l);
                    int[] iArr4 = this.f13380j;
                    iArr4[0] = Math.min(this.f13378h[0], Math.max(iArr4[0], 0));
                    int[] iArr5 = this.f13380j;
                    iArr5[1] = Math.max(this.f13378h[1], Math.min(iArr5[1], this.f13383m - 1));
                    h0.a<T> aVar = this.f13377g;
                    int[] iArr6 = this.f13378h;
                    int i13 = iArr6[0];
                    int i14 = iArr6[1];
                    int[] iArr7 = this.f13380j;
                    aVar.a(i13, i14, iArr7[0], iArr7[1], this.f13382l);
                }
            }
            this.f13382l = 0;
            int[] iArr32 = this.f13379i;
            iArr32[0] = i11;
            iArr32[1] = i12;
            this.f13374d.a(iArr, this.f13380j, this.f13382l);
            int[] iArr42 = this.f13380j;
            iArr42[0] = Math.min(this.f13378h[0], Math.max(iArr42[0], 0));
            int[] iArr52 = this.f13380j;
            iArr52[1] = Math.max(this.f13378h[1], Math.min(iArr52[1], this.f13383m - 1));
            h0.a<T> aVar2 = this.f13377g;
            int[] iArr62 = this.f13378h;
            int i132 = iArr62[0];
            int i142 = iArr62[1];
            int[] iArr72 = this.f13380j;
            aVar2.a(i132, i142, iArr72[0], iArr72[1], this.f13382l);
        }
    }
}
