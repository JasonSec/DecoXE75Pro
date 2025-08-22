package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import androidx.core.os.b0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

final class m implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    static final ThreadLocal<m> f13606e = new ThreadLocal<>();

    /* renamed from: f  reason: collision with root package name */
    static Comparator<c> f13607f = new a();

    /* renamed from: a  reason: collision with root package name */
    ArrayList<RecyclerView> f13608a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    long f13609b;

    /* renamed from: c  reason: collision with root package name */
    long f13610c;

    /* renamed from: d  reason: collision with root package name */
    private ArrayList<c> f13611d = new ArrayList<>();

    class a implements Comparator<c> {
        a() {
        }

        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f13619d;
            if ((recyclerView == null) != (cVar2.f13619d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z10 = cVar.f13616a;
            if (z10 != cVar2.f13616a) {
                return z10 ? -1 : 1;
            }
            int i10 = cVar2.f13617b - cVar.f13617b;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.f13618c - cVar2.f13618c;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }
    }

    @SuppressLint({"VisibleForTests"})
    static class b implements RecyclerView.LayoutManager.c {

        /* renamed from: a  reason: collision with root package name */
        int f13612a;

        /* renamed from: b  reason: collision with root package name */
        int f13613b;

        /* renamed from: c  reason: collision with root package name */
        int[] f13614c;

        /* renamed from: d  reason: collision with root package name */
        int f13615d;

        b() {
        }

        public void a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            } else if (i11 >= 0) {
                int i12 = this.f13615d * 2;
                int[] iArr = this.f13614c;
                if (iArr == null) {
                    int[] iArr2 = new int[4];
                    this.f13614c = iArr2;
                    Arrays.fill(iArr2, -1);
                } else if (i12 >= iArr.length) {
                    int[] iArr3 = new int[(i12 * 2)];
                    this.f13614c = iArr3;
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                }
                int[] iArr4 = this.f13614c;
                iArr4[i12] = i10;
                iArr4[i12 + 1] = i11;
                this.f13615d++;
            } else {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            int[] iArr = this.f13614c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f13615d = 0;
        }

        /* access modifiers changed from: package-private */
        public void c(RecyclerView recyclerView, boolean z10) {
            this.f13615d = 0;
            int[] iArr = this.f13614c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.mLayout;
            if (recyclerView.mAdapter != null && layoutManager != null && layoutManager.isItemPrefetchEnabled()) {
                if (z10) {
                    if (!recyclerView.mAdapterHelper.q()) {
                        layoutManager.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                    }
                } else if (!recyclerView.hasPendingAdapterUpdates()) {
                    layoutManager.collectAdjacentPrefetchPositions(this.f13612a, this.f13613b, recyclerView.mState, this);
                }
                int i10 = this.f13615d;
                if (i10 > layoutManager.mPrefetchMaxCountObserved) {
                    layoutManager.mPrefetchMaxCountObserved = i10;
                    layoutManager.mPrefetchMaxObservedInInitialPrefetch = z10;
                    recyclerView.mRecycler.L();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public boolean d(int i10) {
            if (this.f13614c != null) {
                int i11 = this.f13615d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f13614c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        public void e(int i10, int i11) {
            this.f13612a = i10;
            this.f13613b = i11;
        }
    }

    static class c {

        /* renamed from: a  reason: collision with root package name */
        public boolean f13616a;

        /* renamed from: b  reason: collision with root package name */
        public int f13617b;

        /* renamed from: c  reason: collision with root package name */
        public int f13618c;

        /* renamed from: d  reason: collision with root package name */
        public RecyclerView f13619d;

        /* renamed from: e  reason: collision with root package name */
        public int f13620e;

        c() {
        }

        public void a() {
            this.f13616a = false;
            this.f13617b = 0;
            this.f13618c = 0;
            this.f13619d = null;
            this.f13620e = 0;
        }
    }

    m() {
    }

    private void b() {
        c cVar;
        int size = this.f13608a.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = this.f13608a.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.c(recyclerView, false);
                i10 += recyclerView.mPrefetchRegistry.f13615d;
            }
        }
        this.f13611d.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = this.f13608a.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.mPrefetchRegistry;
                int abs = Math.abs(bVar.f13612a) + Math.abs(bVar.f13613b);
                for (int i14 = 0; i14 < bVar.f13615d * 2; i14 += 2) {
                    if (i12 >= this.f13611d.size()) {
                        cVar = new c();
                        this.f13611d.add(cVar);
                    } else {
                        cVar = this.f13611d.get(i12);
                    }
                    int[] iArr = bVar.f13614c;
                    int i15 = iArr[i14 + 1];
                    cVar.f13616a = i15 <= abs;
                    cVar.f13617b = abs;
                    cVar.f13618c = i15;
                    cVar.f13619d = recyclerView2;
                    cVar.f13620e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f13611d, f13607f);
    }

    private void c(c cVar, long j10) {
        RecyclerView.a0 i10 = i(cVar.f13619d, cVar.f13620e, cVar.f13616a ? Long.MAX_VALUE : j10);
        if (i10 != null && i10.f13135b != null && i10.x() && !i10.y()) {
            h(i10.f13135b.get(), j10);
        }
    }

    private void d(long j10) {
        int i10 = 0;
        while (i10 < this.f13611d.size()) {
            c cVar = this.f13611d.get(i10);
            if (cVar.f13619d != null) {
                c(cVar, j10);
                cVar.a();
                i10++;
            } else {
                return;
            }
        }
    }

    static boolean e(RecyclerView recyclerView, int i10) {
        int j10 = recyclerView.mChildHelper.j();
        for (int i11 = 0; i11 < j10; i11++) {
            RecyclerView.a0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.i(i11));
            if (childViewHolderInt.f13136c == i10 && !childViewHolderInt.y()) {
                return true;
            }
        }
        return false;
    }

    private void h(@Nullable RecyclerView recyclerView, long j10) {
        if (recyclerView != null) {
            if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.j() != 0) {
                recyclerView.removeAndRecycleViews();
            }
            b bVar = recyclerView.mPrefetchRegistry;
            bVar.c(recyclerView, true);
            if (bVar.f13615d != 0) {
                try {
                    b0.b("RV Nested Prefetch");
                    recyclerView.mState.k(recyclerView.mAdapter);
                    for (int i10 = 0; i10 < bVar.f13615d * 2; i10 += 2) {
                        i(recyclerView, bVar.f13614c[i10], j10);
                    }
                } finally {
                    b0.d();
                }
            }
        }
    }

    private RecyclerView.a0 i(RecyclerView recyclerView, int i10, long j10) {
        if (e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.s sVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.a0 J = sVar.J(i10, false, j10);
            if (J != null) {
                if (!J.x() || J.y()) {
                    sVar.a(J, false);
                } else {
                    sVar.C(J.f13134a);
                }
            }
            return J;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f13608a.add(recyclerView);
    }

    /* access modifiers changed from: package-private */
    public void f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f13609b == 0) {
            this.f13609b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.mPrefetchRegistry.e(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public void g(long j10) {
        b();
        d(j10);
    }

    public void j(RecyclerView recyclerView) {
        this.f13608a.remove(recyclerView);
    }

    public void run() {
        try {
            b0.b("RV Prefetch");
            if (!this.f13608a.isEmpty()) {
                int size = this.f13608a.size();
                long j10 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = this.f13608a.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j10 = Math.max(recyclerView.getDrawingTime(), j10);
                    }
                }
                if (j10 != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(j10) + this.f13610c);
                    this.f13609b = 0;
                    b0.d();
                }
            }
        } finally {
            this.f13609b = 0;
            b0.d();
        }
    }
}
