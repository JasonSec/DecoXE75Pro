package androidx.recyclerview.widget;

import androidx.core.util.q;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.x;
import com.tplink.tpm5.component.more.voip.telephonebook.view.ContactFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class a implements x.a {

    /* renamed from: i  reason: collision with root package name */
    static final int f13312i = 0;

    /* renamed from: j  reason: collision with root package name */
    static final int f13313j = 1;

    /* renamed from: k  reason: collision with root package name */
    private static final boolean f13314k = false;

    /* renamed from: l  reason: collision with root package name */
    private static final String f13315l = "AHT";

    /* renamed from: a  reason: collision with root package name */
    private q.a<b> f13316a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<b> f13317b;

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<b> f13318c;

    /* renamed from: d  reason: collision with root package name */
    final C0125a f13319d;

    /* renamed from: e  reason: collision with root package name */
    Runnable f13320e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f13321f;

    /* renamed from: g  reason: collision with root package name */
    final x f13322g;

    /* renamed from: h  reason: collision with root package name */
    private int f13323h;

    /* renamed from: androidx.recyclerview.widget.a$a  reason: collision with other inner class name */
    interface C0125a {
        void a(int i10, int i11);

        void b(b bVar);

        void c(b bVar);

        void d(int i10, int i11);

        void e(int i10, int i11, Object obj);

        RecyclerView.a0 f(int i10);

        void g(int i10, int i11);

        void h(int i10, int i11);
    }

    static final class b {

        /* renamed from: e  reason: collision with root package name */
        static final int f13324e = 1;

        /* renamed from: f  reason: collision with root package name */
        static final int f13325f = 2;

        /* renamed from: g  reason: collision with root package name */
        static final int f13326g = 4;

        /* renamed from: h  reason: collision with root package name */
        static final int f13327h = 8;

        /* renamed from: i  reason: collision with root package name */
        static final int f13328i = 30;

        /* renamed from: a  reason: collision with root package name */
        int f13329a;

        /* renamed from: b  reason: collision with root package name */
        int f13330b;

        /* renamed from: c  reason: collision with root package name */
        Object f13331c;

        /* renamed from: d  reason: collision with root package name */
        int f13332d;

        b(int i10, int i11, int i12, Object obj) {
            this.f13329a = i10;
            this.f13330b = i11;
            this.f13332d = i12;
            this.f13331c = obj;
        }

        /* access modifiers changed from: package-private */
        public String a() {
            int i10 = this.f13329a;
            return i10 != 1 ? i10 != 2 ? i10 != 4 ? i10 != 8 ? "??" : "mv" : "up" : "rm" : ContactFragment.f68926y2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f13329a;
            if (i10 != bVar.f13329a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f13332d - this.f13330b) == 1 && this.f13332d == bVar.f13330b && this.f13330b == bVar.f13332d) {
                return true;
            }
            if (this.f13332d != bVar.f13332d || this.f13330b != bVar.f13330b) {
                return false;
            }
            Object obj2 = this.f13331c;
            Object obj3 = bVar.f13331c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f13329a * 31) + this.f13330b) * 31) + this.f13332d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f13330b + "c:" + this.f13332d + ",p:" + this.f13331c + "]";
        }
    }

    a(C0125a aVar) {
        this(aVar, false);
    }

    a(C0125a aVar, boolean z10) {
        this.f13316a = new q.b(30);
        this.f13317b = new ArrayList<>();
        this.f13318c = new ArrayList<>();
        this.f13323h = 0;
        this.f13319d = aVar;
        this.f13321f = z10;
        this.f13322g = new x(this);
    }

    private int A(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        for (int size = this.f13318c.size() - 1; size >= 0; size--) {
            b bVar = this.f13318c.get(size);
            int i18 = bVar.f13329a;
            if (i18 == 8) {
                int i19 = bVar.f13330b;
                int i20 = bVar.f13332d;
                if (i19 < i20) {
                    i14 = i19;
                    i13 = i20;
                } else {
                    i13 = i19;
                    i14 = i20;
                }
                if (i10 < i14 || i10 > i13) {
                    if (i10 < i19) {
                        if (i11 == 1) {
                            bVar.f13330b = i19 + 1;
                            i15 = i20 + 1;
                        } else if (i11 == 2) {
                            bVar.f13330b = i19 - 1;
                            i15 = i20 - 1;
                        }
                        bVar.f13332d = i15;
                    }
                } else if (i14 == i19) {
                    if (i11 == 1) {
                        i17 = i20 + 1;
                    } else {
                        if (i11 == 2) {
                            i17 = i20 - 1;
                        }
                        i10++;
                    }
                    bVar.f13332d = i17;
                    i10++;
                } else {
                    if (i11 == 1) {
                        i16 = i19 + 1;
                    } else {
                        if (i11 == 2) {
                            i16 = i19 - 1;
                        }
                        i10--;
                    }
                    bVar.f13330b = i16;
                    i10--;
                }
            } else {
                int i21 = bVar.f13330b;
                if (i21 > i10) {
                    if (i11 == 1) {
                        i12 = i21 + 1;
                    } else if (i11 == 2) {
                        i12 = i21 - 1;
                    }
                    bVar.f13330b = i12;
                } else if (i18 == 1) {
                    i10 -= bVar.f13332d;
                } else if (i18 == 2) {
                    i10 += bVar.f13332d;
                }
            }
        }
        for (int size2 = this.f13318c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f13318c.get(size2);
            if (bVar2.f13329a == 8) {
                int i22 = bVar2.f13332d;
                if (i22 != bVar2.f13330b && i22 >= 0) {
                }
            } else if (bVar2.f13332d > 0) {
            }
            this.f13318c.remove(size2);
            b(bVar2);
        }
        return i10;
    }

    private void d(b bVar) {
        w(bVar);
    }

    private void e(b bVar) {
        w(bVar);
    }

    private void g(b bVar) {
        char c10;
        boolean z10;
        boolean z11;
        int i10 = bVar.f13330b;
        int i11 = bVar.f13332d + i10;
        char c11 = 65535;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f13319d.f(i12) != null || i(i12)) {
                if (c11 == 0) {
                    l(a(2, i10, i13, (Object) null));
                    z11 = true;
                } else {
                    z11 = false;
                }
                c10 = 1;
            } else {
                if (c11 == 1) {
                    w(a(2, i10, i13, (Object) null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                c10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            c11 = c10;
        }
        if (i13 != bVar.f13332d) {
            b(bVar);
            bVar = a(2, i10, i13, (Object) null);
        }
        if (c11 == 0) {
            l(bVar);
        } else {
            w(bVar);
        }
    }

    private void h(b bVar) {
        int i10 = bVar.f13330b;
        int i11 = bVar.f13332d + i10;
        int i12 = 0;
        boolean z10 = true;
        int i13 = i10;
        while (i10 < i11) {
            if (this.f13319d.f(i10) != null || i(i10)) {
                if (!z10) {
                    l(a(4, i13, i12, bVar.f13331c));
                    i13 = i10;
                    i12 = 0;
                }
                z10 = true;
            } else {
                if (z10) {
                    w(a(4, i13, i12, bVar.f13331c));
                    i13 = i10;
                    i12 = 0;
                }
                z10 = false;
            }
            i12++;
            i10++;
        }
        if (i12 != bVar.f13332d) {
            Object obj = bVar.f13331c;
            b(bVar);
            bVar = a(4, i13, i12, obj);
        }
        if (!z10) {
            l(bVar);
        } else {
            w(bVar);
        }
    }

    private boolean i(int i10) {
        int size = this.f13318c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f13318c.get(i11);
            int i12 = bVar.f13329a;
            if (i12 == 8) {
                if (o(bVar.f13332d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f13330b;
                int i14 = bVar.f13332d + i13;
                while (i13 < i14) {
                    if (o(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
                continue;
            } else {
                continue;
            }
        }
        return false;
    }

    private void l(b bVar) {
        int i10;
        int i11 = bVar.f13329a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int A = A(bVar.f13330b, i11);
        int i12 = bVar.f13330b;
        int i13 = bVar.f13329a;
        if (i13 == 2) {
            i10 = 0;
        } else if (i13 == 4) {
            i10 = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + bVar);
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f13332d; i15++) {
            int A2 = A(bVar.f13330b + (i10 * i15), bVar.f13329a);
            int i16 = bVar.f13329a;
            if (i16 == 2 ? A2 == A : i16 == 4 && A2 == A + 1) {
                i14++;
            } else {
                b a10 = a(i16, A, i14, bVar.f13331c);
                m(a10, i12);
                b(a10);
                if (bVar.f13329a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                A = A2;
            }
        }
        Object obj = bVar.f13331c;
        b(bVar);
        if (i14 > 0) {
            b a11 = a(bVar.f13329a, A, i14, obj);
            m(a11, i12);
            b(a11);
        }
    }

    private void w(b bVar) {
        this.f13318c.add(bVar);
        int i10 = bVar.f13329a;
        if (i10 == 1) {
            this.f13319d.g(bVar.f13330b, bVar.f13332d);
        } else if (i10 == 2) {
            this.f13319d.d(bVar.f13330b, bVar.f13332d);
        } else if (i10 == 4) {
            this.f13319d.e(bVar.f13330b, bVar.f13332d, bVar.f13331c);
        } else if (i10 == 8) {
            this.f13319d.a(bVar.f13330b, bVar.f13332d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    public b a(int i10, int i11, int i12, Object obj) {
        b acquire = this.f13316a.acquire();
        if (acquire == null) {
            return new b(i10, i11, i12, obj);
        }
        acquire.f13329a = i10;
        acquire.f13330b = i11;
        acquire.f13332d = i12;
        acquire.f13331c = obj;
        return acquire;
    }

    public void b(b bVar) {
        if (!this.f13321f) {
            bVar.f13331c = null;
            this.f13316a.a(bVar);
        }
    }

    /* access modifiers changed from: package-private */
    public a c(b... bVarArr) {
        Collections.addAll(this.f13317b, bVarArr);
        return this;
    }

    public int f(int i10) {
        int size = this.f13317b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f13317b.get(i11);
            int i12 = bVar.f13329a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f13330b;
                    if (i13 <= i10) {
                        int i14 = bVar.f13332d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f13330b;
                    if (i15 == i10) {
                        i10 = bVar.f13332d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f13332d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f13330b <= i10) {
                i10 += bVar.f13332d;
            }
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public void j() {
        int size = this.f13318c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f13319d.c(this.f13318c.get(i10));
        }
        y(this.f13318c);
        this.f13323h = 0;
    }

    /* access modifiers changed from: package-private */
    public void k() {
        j();
        int size = this.f13317b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f13317b.get(i10);
            int i11 = bVar.f13329a;
            if (i11 == 1) {
                this.f13319d.c(bVar);
                this.f13319d.g(bVar.f13330b, bVar.f13332d);
            } else if (i11 == 2) {
                this.f13319d.c(bVar);
                this.f13319d.h(bVar.f13330b, bVar.f13332d);
            } else if (i11 == 4) {
                this.f13319d.c(bVar);
                this.f13319d.e(bVar.f13330b, bVar.f13332d, bVar.f13331c);
            } else if (i11 == 8) {
                this.f13319d.c(bVar);
                this.f13319d.a(bVar.f13330b, bVar.f13332d);
            }
            Runnable runnable = this.f13320e;
            if (runnable != null) {
                runnable.run();
            }
        }
        y(this.f13317b);
        this.f13323h = 0;
    }

    /* access modifiers changed from: package-private */
    public void m(b bVar, int i10) {
        this.f13319d.b(bVar);
        int i11 = bVar.f13329a;
        if (i11 == 2) {
            this.f13319d.h(i10, bVar.f13332d);
        } else if (i11 == 4) {
            this.f13319d.e(i10, bVar.f13332d, bVar.f13331c);
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    /* access modifiers changed from: package-private */
    public int n(int i10) {
        return o(i10, 0);
    }

    /* access modifiers changed from: package-private */
    public int o(int i10, int i11) {
        int size = this.f13318c.size();
        while (i11 < size) {
            b bVar = this.f13318c.get(i11);
            int i12 = bVar.f13329a;
            if (i12 == 8) {
                int i13 = bVar.f13330b;
                if (i13 == i10) {
                    i10 = bVar.f13332d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f13332d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f13330b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f13332d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f13332d;
                }
            }
            i11++;
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public boolean p(int i10) {
        return (i10 & this.f13323h) != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean q() {
        return this.f13317b.size() > 0;
    }

    /* access modifiers changed from: package-private */
    public boolean r() {
        return !this.f13318c.isEmpty() && !this.f13317b.isEmpty();
    }

    /* access modifiers changed from: package-private */
    public boolean s(int i10, int i11, Object obj) {
        if (i11 < 1) {
            return false;
        }
        this.f13317b.add(a(4, i10, i11, obj));
        this.f13323h |= 4;
        return this.f13317b.size() == 1;
    }

    /* access modifiers changed from: package-private */
    public boolean t(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f13317b.add(a(1, i10, i11, (Object) null));
        this.f13323h |= 1;
        return this.f13317b.size() == 1;
    }

    /* access modifiers changed from: package-private */
    public boolean u(int i10, int i11, int i12) {
        if (i10 == i11) {
            return false;
        }
        if (i12 == 1) {
            this.f13317b.add(a(8, i10, i11, (Object) null));
            this.f13323h |= 8;
            return this.f13317b.size() == 1;
        }
        throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
    }

    /* access modifiers changed from: package-private */
    public boolean v(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f13317b.add(a(2, i10, i11, (Object) null));
        this.f13323h |= 2;
        return this.f13317b.size() == 1;
    }

    /* access modifiers changed from: package-private */
    public void x() {
        this.f13322g.b(this.f13317b);
        int size = this.f13317b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f13317b.get(i10);
            int i11 = bVar.f13329a;
            if (i11 == 1) {
                d(bVar);
            } else if (i11 == 2) {
                g(bVar);
            } else if (i11 == 4) {
                h(bVar);
            } else if (i11 == 8) {
                e(bVar);
            }
            Runnable runnable = this.f13320e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f13317b.clear();
    }

    /* access modifiers changed from: package-private */
    public void y(List<b> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            b(list.get(i10));
        }
        list.clear();
    }

    /* access modifiers changed from: package-private */
    public void z() {
        y(this.f13317b);
        y(this.f13318c);
        this.f13323h = 0;
    }
}
