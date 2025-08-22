package androidx.recyclerview.widget;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private static final Comparator<d> f13512a = new a();

    class a implements Comparator<d> {
        a() {
        }

        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            return dVar.f13515a - dVar2.f13515a;
        }
    }

    public static abstract class b {
        public abstract boolean a(int i10, int i11);

        public abstract boolean b(int i10, int i11);

        @Nullable
        public Object c(int i10, int i11) {
            return null;
        }

        public abstract int d();

        public abstract int e();
    }

    static class c {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f13513a;

        /* renamed from: b  reason: collision with root package name */
        private final int f13514b;

        c(int i10) {
            int[] iArr = new int[i10];
            this.f13513a = iArr;
            this.f13514b = iArr.length / 2;
        }

        /* access modifiers changed from: package-private */
        public int[] a() {
            return this.f13513a;
        }

        public void b(int i10) {
            Arrays.fill(this.f13513a, i10);
        }

        /* access modifiers changed from: package-private */
        public int c(int i10) {
            return this.f13513a[i10 + this.f13514b];
        }

        /* access modifiers changed from: package-private */
        public void d(int i10, int i11) {
            this.f13513a[i10 + this.f13514b] = i11;
        }
    }

    static class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f13515a;

        /* renamed from: b  reason: collision with root package name */
        public final int f13516b;

        /* renamed from: c  reason: collision with root package name */
        public final int f13517c;

        d(int i10, int i11, int i12) {
            this.f13515a = i10;
            this.f13516b = i11;
            this.f13517c = i12;
        }

        /* access modifiers changed from: package-private */
        public int a() {
            return this.f13515a + this.f13517c;
        }

        /* access modifiers changed from: package-private */
        public int b() {
            return this.f13516b + this.f13517c;
        }
    }

    public static class e {

        /* renamed from: h  reason: collision with root package name */
        public static final int f13518h = -1;

        /* renamed from: i  reason: collision with root package name */
        private static final int f13519i = 1;

        /* renamed from: j  reason: collision with root package name */
        private static final int f13520j = 2;

        /* renamed from: k  reason: collision with root package name */
        private static final int f13521k = 4;

        /* renamed from: l  reason: collision with root package name */
        private static final int f13522l = 8;

        /* renamed from: m  reason: collision with root package name */
        private static final int f13523m = 12;

        /* renamed from: n  reason: collision with root package name */
        private static final int f13524n = 4;

        /* renamed from: o  reason: collision with root package name */
        private static final int f13525o = 15;

        /* renamed from: a  reason: collision with root package name */
        private final List<d> f13526a;

        /* renamed from: b  reason: collision with root package name */
        private final int[] f13527b;

        /* renamed from: c  reason: collision with root package name */
        private final int[] f13528c;

        /* renamed from: d  reason: collision with root package name */
        private final b f13529d;

        /* renamed from: e  reason: collision with root package name */
        private final int f13530e;

        /* renamed from: f  reason: collision with root package name */
        private final int f13531f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f13532g;

        e(b bVar, List<d> list, int[] iArr, int[] iArr2, boolean z10) {
            this.f13526a = list;
            this.f13527b = iArr;
            this.f13528c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f13529d = bVar;
            this.f13530e = bVar.e();
            this.f13531f = bVar.d();
            this.f13532g = z10;
            a();
            g();
        }

        private void a() {
            d dVar = this.f13526a.isEmpty() ? null : this.f13526a.get(0);
            if (!(dVar != null && dVar.f13515a == 0 && dVar.f13516b == 0)) {
                this.f13526a.add(0, new d(0, 0, 0));
            }
            this.f13526a.add(new d(this.f13530e, this.f13531f, 0));
        }

        private void f(int i10) {
            int size = this.f13526a.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                d dVar = this.f13526a.get(i12);
                while (i11 < dVar.f13516b) {
                    if (this.f13528c[i11] != 0 || !this.f13529d.b(i10, i11)) {
                        i11++;
                    } else {
                        int i13 = this.f13529d.a(i10, i11) ? 8 : 4;
                        this.f13527b[i10] = (i11 << 4) | i13;
                        this.f13528c[i11] = (i10 << 4) | i13;
                        return;
                    }
                }
                i11 = dVar.b();
            }
        }

        private void g() {
            for (d next : this.f13526a) {
                for (int i10 = 0; i10 < next.f13517c; i10++) {
                    int i11 = next.f13515a + i10;
                    int i12 = next.f13516b + i10;
                    int i13 = this.f13529d.a(i11, i12) ? 1 : 2;
                    this.f13527b[i11] = (i12 << 4) | i13;
                    this.f13528c[i12] = (i11 << 4) | i13;
                }
            }
            if (this.f13532g) {
                h();
            }
        }

        private void h() {
            int i10 = 0;
            for (d next : this.f13526a) {
                while (i10 < next.f13515a) {
                    if (this.f13527b[i10] == 0) {
                        f(i10);
                    }
                    i10++;
                }
                i10 = next.a();
            }
        }

        @Nullable
        private static g i(Collection<g> collection, int i10, boolean z10) {
            g gVar;
            Iterator<g> it2 = collection.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    gVar = null;
                    break;
                }
                gVar = it2.next();
                if (gVar.f13533a == i10 && gVar.f13535c == z10) {
                    it2.remove();
                    break;
                }
            }
            while (it2.hasNext()) {
                g next = it2.next();
                int i11 = next.f13534b;
                next.f13534b = z10 ? i11 - 1 : i11 + 1;
            }
            return gVar;
        }

        public int b(@IntRange(from = 0) int i10) {
            if (i10 < 0 || i10 >= this.f13531f) {
                throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i10 + ", new list size = " + this.f13531f);
            }
            int i11 = this.f13528c[i10];
            if ((i11 & 15) == 0) {
                return -1;
            }
            return i11 >> 4;
        }

        public int c(@IntRange(from = 0) int i10) {
            if (i10 < 0 || i10 >= this.f13530e) {
                throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i10 + ", old list size = " + this.f13530e);
            }
            int i11 = this.f13527b[i10];
            if ((i11 & 15) == 0) {
                return -1;
            }
            return i11 >> 4;
        }

        public void d(@NonNull u uVar) {
            int i10;
            f fVar = uVar instanceof f ? (f) uVar : new f(uVar);
            int i11 = this.f13530e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i12 = this.f13530e;
            int i13 = this.f13531f;
            for (int size = this.f13526a.size() - 1; size >= 0; size--) {
                d dVar = this.f13526a.get(size);
                int a10 = dVar.a();
                int b10 = dVar.b();
                while (true) {
                    if (i12 <= a10) {
                        break;
                    }
                    i12--;
                    int i14 = this.f13527b[i12];
                    if ((i14 & 12) != 0) {
                        int i15 = i14 >> 4;
                        g i16 = i(arrayDeque, i15, false);
                        if (i16 != null) {
                            int i17 = (i11 - i16.f13534b) - 1;
                            fVar.d(i12, i17);
                            if ((i14 & 4) != 0) {
                                fVar.c(i17, 1, this.f13529d.c(i12, i15));
                            }
                        } else {
                            arrayDeque.add(new g(i12, (i11 - i12) - 1, true));
                        }
                    } else {
                        fVar.b(i12, 1);
                        i11--;
                    }
                }
                while (i13 > b10) {
                    i13--;
                    int i18 = this.f13528c[i13];
                    if ((i18 & 12) != 0) {
                        int i19 = i18 >> 4;
                        g i20 = i(arrayDeque, i19, true);
                        if (i20 == null) {
                            arrayDeque.add(new g(i13, i11 - i12, false));
                        } else {
                            fVar.d((i11 - i20.f13534b) - 1, i12);
                            if ((i18 & 4) != 0) {
                                fVar.c(i12, 1, this.f13529d.c(i19, i13));
                            }
                        }
                    } else {
                        fVar.a(i12, 1);
                        i11++;
                    }
                }
                int i21 = dVar.f13515a;
                int i22 = dVar.f13516b;
                for (i10 = 0; i10 < dVar.f13517c; i10++) {
                    if ((this.f13527b[i21] & 15) == 2) {
                        fVar.c(i21, 1, this.f13529d.c(i21, i22));
                    }
                    i21++;
                    i22++;
                }
                i12 = dVar.f13515a;
                i13 = dVar.f13516b;
            }
            fVar.e();
        }

        public void e(@NonNull RecyclerView.Adapter adapter) {
            d(new b(adapter));
        }
    }

    public static abstract class f<T> {
        public abstract boolean a(@NonNull T t10, @NonNull T t11);

        public abstract boolean b(@NonNull T t10, @NonNull T t11);

        @Nullable
        public Object c(@NonNull T t10, @NonNull T t11) {
            return null;
        }
    }

    private static class g {

        /* renamed from: a  reason: collision with root package name */
        int f13533a;

        /* renamed from: b  reason: collision with root package name */
        int f13534b;

        /* renamed from: c  reason: collision with root package name */
        boolean f13535c;

        g(int i10, int i11, boolean z10) {
            this.f13533a = i10;
            this.f13534b = i11;
            this.f13535c = z10;
        }
    }

    static class h {

        /* renamed from: a  reason: collision with root package name */
        int f13536a;

        /* renamed from: b  reason: collision with root package name */
        int f13537b;

        /* renamed from: c  reason: collision with root package name */
        int f13538c;

        /* renamed from: d  reason: collision with root package name */
        int f13539d;

        public h() {
        }

        public h(int i10, int i11, int i12, int i13) {
            this.f13536a = i10;
            this.f13537b = i11;
            this.f13538c = i12;
            this.f13539d = i13;
        }

        /* access modifiers changed from: package-private */
        public int a() {
            return this.f13539d - this.f13538c;
        }

        /* access modifiers changed from: package-private */
        public int b() {
            return this.f13537b - this.f13536a;
        }
    }

    static class i {

        /* renamed from: a  reason: collision with root package name */
        public int f13540a;

        /* renamed from: b  reason: collision with root package name */
        public int f13541b;

        /* renamed from: c  reason: collision with root package name */
        public int f13542c;

        /* renamed from: d  reason: collision with root package name */
        public int f13543d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f13544e;

        i() {
        }

        /* access modifiers changed from: package-private */
        public int a() {
            return Math.min(this.f13542c - this.f13540a, this.f13543d - this.f13541b);
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            return this.f13543d - this.f13541b != this.f13542c - this.f13540a;
        }

        /* access modifiers changed from: package-private */
        public boolean c() {
            return this.f13543d - this.f13541b > this.f13542c - this.f13540a;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public d d() {
            if (b()) {
                return this.f13544e ? new d(this.f13540a, this.f13541b, a()) : c() ? new d(this.f13540a, this.f13541b + 1, a()) : new d(this.f13540a + 1, this.f13541b, a());
            }
            int i10 = this.f13540a;
            return new d(i10, this.f13541b, this.f13542c - i10);
        }
    }

    private j() {
    }

    @Nullable
    private static i a(h hVar, b bVar, c cVar, c cVar2, int i10) {
        int i11;
        int i12;
        int i13;
        boolean z10 = (hVar.b() - hVar.a()) % 2 == 0;
        int b10 = hVar.b() - hVar.a();
        int i14 = -i10;
        int i15 = i14;
        while (i15 <= i10) {
            if (i15 == i14 || (i15 != i10 && cVar2.c(i15 + 1) < cVar2.c(i15 - 1))) {
                i12 = cVar2.c(i15 + 1);
                i11 = i12;
            } else {
                i12 = cVar2.c(i15 - 1);
                i11 = i12 - 1;
            }
            int i16 = hVar.f13539d - ((hVar.f13537b - i11) - i15);
            int i17 = (i10 == 0 || i11 != i12) ? i16 : i16 + 1;
            while (i11 > hVar.f13536a && i16 > hVar.f13538c && bVar.b(i11 - 1, i16 - 1)) {
                i11--;
                i16--;
            }
            cVar2.d(i15, i11);
            if (!z10 || (i13 = b10 - i15) < i14 || i13 > i10 || cVar.c(i13) < i11) {
                i15 += 2;
            } else {
                i iVar = new i();
                iVar.f13540a = i11;
                iVar.f13541b = i16;
                iVar.f13542c = i12;
                iVar.f13543d = i17;
                iVar.f13544e = true;
                return iVar;
            }
        }
        return null;
    }

    @NonNull
    public static e b(@NonNull b bVar) {
        return c(bVar, true);
    }

    @NonNull
    public static e c(@NonNull b bVar, boolean z10) {
        int e10 = bVar.e();
        int d10 = bVar.d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new h(0, e10, 0, d10));
        int i10 = ((((e10 + d10) + 1) / 2) * 2) + 1;
        c cVar = new c(i10);
        c cVar2 = new c(i10);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            h hVar = (h) arrayList2.remove(arrayList2.size() - 1);
            i e11 = e(hVar, bVar, cVar, cVar2);
            if (e11 != null) {
                if (e11.a() > 0) {
                    arrayList.add(e11.d());
                }
                h hVar2 = arrayList3.isEmpty() ? new h() : (h) arrayList3.remove(arrayList3.size() - 1);
                hVar2.f13536a = hVar.f13536a;
                hVar2.f13538c = hVar.f13538c;
                hVar2.f13537b = e11.f13540a;
                hVar2.f13539d = e11.f13541b;
                arrayList2.add(hVar2);
                hVar.f13537b = hVar.f13537b;
                hVar.f13539d = hVar.f13539d;
                hVar.f13536a = e11.f13542c;
                hVar.f13538c = e11.f13543d;
                arrayList2.add(hVar);
            } else {
                arrayList3.add(hVar);
            }
        }
        Collections.sort(arrayList, f13512a);
        return new e(bVar, arrayList, cVar.a(), cVar2.a(), z10);
    }

    @Nullable
    private static i d(h hVar, b bVar, c cVar, c cVar2, int i10) {
        int i11;
        int i12;
        int i13;
        boolean z10 = true;
        if (Math.abs(hVar.b() - hVar.a()) % 2 != 1) {
            z10 = false;
        }
        int b10 = hVar.b() - hVar.a();
        int i14 = -i10;
        int i15 = i14;
        while (i15 <= i10) {
            if (i15 == i14 || (i15 != i10 && cVar.c(i15 + 1) > cVar.c(i15 - 1))) {
                i12 = cVar.c(i15 + 1);
                i11 = i12;
            } else {
                i12 = cVar.c(i15 - 1);
                i11 = i12 + 1;
            }
            int i16 = (hVar.f13538c + (i11 - hVar.f13536a)) - i15;
            int i17 = (i10 == 0 || i11 != i12) ? i16 : i16 - 1;
            while (i11 < hVar.f13537b && i16 < hVar.f13539d && bVar.b(i11, i16)) {
                i11++;
                i16++;
            }
            cVar.d(i15, i11);
            if (!z10 || (i13 = b10 - i15) < i14 + 1 || i13 > i10 - 1 || cVar2.c(i13) > i11) {
                i15 += 2;
            } else {
                i iVar = new i();
                iVar.f13540a = i12;
                iVar.f13541b = i17;
                iVar.f13542c = i11;
                iVar.f13543d = i16;
                iVar.f13544e = false;
                return iVar;
            }
        }
        return null;
    }

    @Nullable
    private static i e(h hVar, b bVar, c cVar, c cVar2) {
        if (hVar.b() >= 1 && hVar.a() >= 1) {
            int b10 = ((hVar.b() + hVar.a()) + 1) / 2;
            cVar.d(1, hVar.f13536a);
            cVar2.d(1, hVar.f13537b);
            for (int i10 = 0; i10 < b10; i10++) {
                i d10 = d(hVar, bVar, cVar, cVar2, i10);
                if (d10 != null) {
                    return d10;
                }
                i a10 = a(hVar, bVar, cVar, cVar2, i10);
                if (a10 != null) {
                    return a10;
                }
            }
        }
        return null;
    }
}
