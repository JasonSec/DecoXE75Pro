package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: j  reason: collision with root package name */
    private static final boolean f13052j = false;

    /* renamed from: k  reason: collision with root package name */
    private static final String f13053k = "GridLayoutManager";

    /* renamed from: l  reason: collision with root package name */
    public static final int f13054l = -1;

    /* renamed from: a  reason: collision with root package name */
    boolean f13055a = false;

    /* renamed from: b  reason: collision with root package name */
    int f13056b = -1;

    /* renamed from: c  reason: collision with root package name */
    int[] f13057c;

    /* renamed from: d  reason: collision with root package name */
    View[] f13058d;

    /* renamed from: e  reason: collision with root package name */
    final SparseIntArray f13059e = new SparseIntArray();

    /* renamed from: f  reason: collision with root package name */
    final SparseIntArray f13060f = new SparseIntArray();

    /* renamed from: g  reason: collision with root package name */
    c f13061g = new a();

    /* renamed from: h  reason: collision with root package name */
    final Rect f13062h = new Rect();

    /* renamed from: i  reason: collision with root package name */
    private boolean f13063i;

    public static final class a extends c {
        public int e(int i10, int i11) {
            return i10 % i11;
        }

        public int f(int i10) {
            return 1;
        }
    }

    public static class b extends RecyclerView.m {

        /* renamed from: g  reason: collision with root package name */
        public static final int f13064g = -1;

        /* renamed from: e  reason: collision with root package name */
        int f13065e = -1;

        /* renamed from: f  reason: collision with root package name */
        int f13066f = 0;

        public b(int i10, int i11) {
            super(i10, i11);
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public b(RecyclerView.m mVar) {
            super(mVar);
        }

        public int p() {
            return this.f13065e;
        }

        public int s() {
            return this.f13066f;
        }
    }

    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final SparseIntArray f13067a = new SparseIntArray();

        /* renamed from: b  reason: collision with root package name */
        final SparseIntArray f13068b = new SparseIntArray();

        /* renamed from: c  reason: collision with root package name */
        private boolean f13069c = false;

        /* renamed from: d  reason: collision with root package name */
        private boolean f13070d = false;

        static int a(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        /* access modifiers changed from: package-private */
        public int b(int i10, int i11) {
            if (!this.f13070d) {
                return d(i10, i11);
            }
            int i12 = this.f13068b.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int d10 = d(i10, i11);
            this.f13068b.put(i10, d10);
            return d10;
        }

        /* access modifiers changed from: package-private */
        public int c(int i10, int i11) {
            if (!this.f13069c) {
                return e(i10, i11);
            }
            int i12 = this.f13067a.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int e10 = e(i10, i11);
            this.f13067a.put(i10, e10);
            return e10;
        }

        public int d(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int a10;
            if (!this.f13070d || (a10 = a(this.f13068b, i10)) == -1) {
                i14 = 0;
                i13 = 0;
                i12 = 0;
            } else {
                i14 = this.f13068b.get(a10);
                i13 = a10 + 1;
                i12 = c(a10, i11) + f(a10);
                if (i12 == i11) {
                    i14++;
                    i12 = 0;
                }
            }
            int f10 = f(i10);
            while (i13 < i10) {
                int f11 = f(i13);
                int i15 = i12 + f11;
                if (i15 == i11) {
                    i14++;
                    i15 = 0;
                } else if (i15 > i11) {
                    i14++;
                    i15 = f11;
                }
                i13++;
            }
            return i12 + f10 > i11 ? i14 + 1 : i14;
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int e(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.f(r6)
                r1 = 0
                if (r0 != r7) goto L_0x0008
                return r1
            L_0x0008:
                boolean r2 = r5.f13069c
                if (r2 == 0) goto L_0x0020
                android.util.SparseIntArray r2 = r5.f13067a
                int r2 = a(r2, r6)
                if (r2 < 0) goto L_0x0020
                android.util.SparseIntArray r3 = r5.f13067a
                int r3 = r3.get(r2)
                int r4 = r5.f(r2)
                int r3 = r3 + r4
                goto L_0x0030
            L_0x0020:
                r2 = r1
                r3 = r2
            L_0x0022:
                if (r2 >= r6) goto L_0x0033
                int r4 = r5.f(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L_0x002d
                r3 = r1
                goto L_0x0030
            L_0x002d:
                if (r3 <= r7) goto L_0x0030
                r3 = r4
            L_0x0030:
                int r2 = r2 + 1
                goto L_0x0022
            L_0x0033:
                int r0 = r0 + r3
                if (r0 > r7) goto L_0x0037
                return r3
            L_0x0037:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.c.e(int, int):int");
        }

        public abstract int f(int i10);

        public void g() {
            this.f13068b.clear();
        }

        public void h() {
            this.f13067a.clear();
        }

        public boolean i() {
            return this.f13070d;
        }

        public boolean j() {
            return this.f13069c;
        }

        public void k(boolean z10) {
            if (!z10) {
                this.f13068b.clear();
            }
            this.f13070d = z10;
        }

        public void l(boolean z10) {
            if (!z10) {
                this.f13068b.clear();
            }
            this.f13069c = z10;
        }
    }

    public GridLayoutManager(Context context, int i10) {
        super(context);
        E(i10);
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        E(i10);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        E(RecyclerView.LayoutManager.getProperties(context, attributeSet, i10, i11).spanCount);
    }

    private void A(float f10, int i10) {
        n(Math.max(Math.round(f10 * ((float) this.f13056b)), i10));
    }

    private void C(View view, int i10, boolean z10) {
        int i11;
        int i12;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f13160b;
        int i13 = rect.top + rect.bottom + bVar.topMargin + bVar.bottomMargin;
        int i14 = rect.left + rect.right + bVar.leftMargin + bVar.rightMargin;
        int u10 = u(bVar.f13065e, bVar.f13066f);
        if (this.mOrientation == 1) {
            i11 = RecyclerView.LayoutManager.getChildMeasureSpec(u10, i10, i14, bVar.width, false);
            i12 = RecyclerView.LayoutManager.getChildMeasureSpec(this.mOrientationHelper.o(), getHeightMode(), i13, bVar.height, true);
        } else {
            int childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec(u10, i10, i13, bVar.height, false);
            int childMeasureSpec2 = RecyclerView.LayoutManager.getChildMeasureSpec(this.mOrientationHelper.o(), getWidthMode(), i14, bVar.width, true);
            i12 = childMeasureSpec;
            i11 = childMeasureSpec2;
        }
        D(view, i11, i12, z10);
    }

    private void D(View view, int i10, int i11, boolean z10) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        if (z10 ? shouldReMeasureChild(view, i10, i11, mVar) : shouldMeasureChild(view, i10, i11, mVar)) {
            view.measure(i10, i11);
        }
    }

    private void H() {
        int i10;
        int i11;
        if (getOrientation() == 1) {
            i11 = getWidth() - getPaddingRight();
            i10 = getPaddingLeft();
        } else {
            i11 = getHeight() - getPaddingBottom();
            i10 = getPaddingTop();
        }
        n(i11 - i10);
    }

    private void l(RecyclerView.s sVar, RecyclerView.x xVar, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (z10) {
            i13 = 1;
            i11 = i10;
            i12 = 0;
        } else {
            i12 = i10 - 1;
            i11 = -1;
            i13 = -1;
        }
        while (i12 != i11) {
            View view = this.f13058d[i12];
            b bVar = (b) view.getLayoutParams();
            int y10 = y(sVar, xVar, getPosition(view));
            bVar.f13066f = y10;
            bVar.f13065e = i14;
            i14 += y10;
            i12 += i13;
        }
    }

    private void m() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            b bVar = (b) getChildAt(i10).getLayoutParams();
            int f10 = bVar.f();
            this.f13059e.put(f10, bVar.s());
            this.f13060f.put(f10, bVar.p());
        }
    }

    private void n(int i10) {
        this.f13057c = o(this.f13057c, this.f13056b, i10);
    }

    static int[] o(int[] iArr, int i10, int i11) {
        int i12;
        if (!(iArr != null && iArr.length == i10 + 1 && iArr[iArr.length - 1] == i11)) {
            iArr = new int[(i10 + 1)];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 <= 0 || i10 - i13 >= i15) {
                i12 = i14;
            } else {
                i12 = i14 + 1;
                i13 -= i10;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    private void p() {
        this.f13059e.clear();
        this.f13060f.clear();
    }

    private int q(RecyclerView.x xVar) {
        if (!(getChildCount() == 0 || xVar.d() == 0)) {
            ensureLayoutState();
            boolean isSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
            View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled, true);
            View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled, true);
            if (!(findFirstVisibleChildClosestToStart == null || findFirstVisibleChildClosestToEnd == null)) {
                int b10 = this.f13061g.b(getPosition(findFirstVisibleChildClosestToStart), this.f13056b);
                int b11 = this.f13061g.b(getPosition(findFirstVisibleChildClosestToEnd), this.f13056b);
                int min = Math.min(b10, b11);
                int max = this.mShouldReverseLayout ? Math.max(0, ((this.f13061g.b(xVar.d() - 1, this.f13056b) + 1) - Math.max(b10, b11)) - 1) : Math.max(0, min);
                if (!isSmoothScrollbarEnabled) {
                    return max;
                }
                return Math.round((((float) max) * (((float) Math.abs(this.mOrientationHelper.d(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.g(findFirstVisibleChildClosestToStart))) / ((float) ((this.f13061g.b(getPosition(findFirstVisibleChildClosestToEnd), this.f13056b) - this.f13061g.b(getPosition(findFirstVisibleChildClosestToStart), this.f13056b)) + 1)))) + ((float) (this.mOrientationHelper.n() - this.mOrientationHelper.g(findFirstVisibleChildClosestToStart))));
            }
        }
        return 0;
    }

    private int r(RecyclerView.x xVar) {
        if (!(getChildCount() == 0 || xVar.d() == 0)) {
            ensureLayoutState();
            View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
            View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
            if (!(findFirstVisibleChildClosestToStart == null || findFirstVisibleChildClosestToEnd == null)) {
                if (!isSmoothScrollbarEnabled()) {
                    return this.f13061g.b(xVar.d() - 1, this.f13056b) + 1;
                }
                int d10 = this.mOrientationHelper.d(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.g(findFirstVisibleChildClosestToStart);
                int b10 = this.f13061g.b(getPosition(findFirstVisibleChildClosestToStart), this.f13056b);
                return (int) ((((float) d10) / ((float) ((this.f13061g.b(getPosition(findFirstVisibleChildClosestToEnd), this.f13056b) - b10) + 1))) * ((float) (this.f13061g.b(xVar.d() - 1, this.f13056b) + 1)));
            }
        }
        return 0;
    }

    private void s(RecyclerView.s sVar, RecyclerView.x xVar, LinearLayoutManager.a aVar, int i10) {
        boolean z10 = i10 == 1;
        int x10 = x(sVar, xVar, aVar.f13075b);
        if (z10) {
            while (x10 > 0) {
                int i11 = aVar.f13075b;
                if (i11 > 0) {
                    int i12 = i11 - 1;
                    aVar.f13075b = i12;
                    x10 = x(sVar, xVar, i12);
                } else {
                    return;
                }
            }
            return;
        }
        int d10 = xVar.d() - 1;
        int i13 = aVar.f13075b;
        while (i13 < d10) {
            int i14 = i13 + 1;
            int x11 = x(sVar, xVar, i14);
            if (x11 <= x10) {
                break;
            }
            i13 = i14;
            x10 = x11;
        }
        aVar.f13075b = i13;
    }

    private void t() {
        View[] viewArr = this.f13058d;
        if (viewArr == null || viewArr.length != this.f13056b) {
            this.f13058d = new View[this.f13056b];
        }
    }

    private int w(RecyclerView.s sVar, RecyclerView.x xVar, int i10) {
        if (!xVar.j()) {
            return this.f13061g.b(i10, this.f13056b);
        }
        int g10 = sVar.g(i10);
        if (g10 != -1) {
            return this.f13061g.b(g10, this.f13056b);
        }
        Log.w(f13053k, "Cannot find span size for pre layout position. " + i10);
        return 0;
    }

    private int x(RecyclerView.s sVar, RecyclerView.x xVar, int i10) {
        if (!xVar.j()) {
            return this.f13061g.c(i10, this.f13056b);
        }
        int i11 = this.f13060f.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int g10 = sVar.g(i10);
        if (g10 != -1) {
            return this.f13061g.c(g10, this.f13056b);
        }
        Log.w(f13053k, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 0;
    }

    private int y(RecyclerView.s sVar, RecyclerView.x xVar, int i10) {
        if (!xVar.j()) {
            return this.f13061g.f(i10);
        }
        int i11 = this.f13059e.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int g10 = sVar.g(i10);
        if (g10 != -1) {
            return this.f13061g.f(g10);
        }
        Log.w(f13053k, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 1;
    }

    public boolean B() {
        return this.f13063i;
    }

    public void E(int i10) {
        if (i10 != this.f13056b) {
            this.f13055a = true;
            if (i10 >= 1) {
                this.f13056b = i10;
                this.f13061g.h();
                requestLayout();
                return;
            }
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i10);
        }
    }

    public void F(c cVar) {
        this.f13061g = cVar;
    }

    public void G(boolean z10) {
        this.f13063i = z10;
    }

    public boolean checkLayoutParams(RecyclerView.m mVar) {
        return mVar instanceof b;
    }

    /* access modifiers changed from: package-private */
    public void collectPrefetchPositionsForLayoutState(RecyclerView.x xVar, LinearLayoutManager.c cVar, RecyclerView.LayoutManager.c cVar2) {
        int i10 = this.f13056b;
        for (int i11 = 0; i11 < this.f13056b && cVar.c(xVar) && i10 > 0; i11++) {
            int i12 = cVar.f13093d;
            cVar2.a(i12, Math.max(0, cVar.f13096g));
            i10 -= this.f13061g.f(i12);
            cVar.f13093d += cVar.f13094e;
        }
    }

    public int computeHorizontalScrollOffset(RecyclerView.x xVar) {
        return this.f13063i ? q(xVar) : super.computeHorizontalScrollOffset(xVar);
    }

    public int computeHorizontalScrollRange(RecyclerView.x xVar) {
        return this.f13063i ? r(xVar) : super.computeHorizontalScrollRange(xVar);
    }

    public int computeVerticalScrollOffset(RecyclerView.x xVar) {
        return this.f13063i ? q(xVar) : super.computeVerticalScrollOffset(xVar);
    }

    public int computeVerticalScrollRange(RecyclerView.x xVar) {
        return this.f13063i ? r(xVar) : super.computeVerticalScrollRange(xVar);
    }

    /* access modifiers changed from: package-private */
    public View findReferenceChild(RecyclerView.s sVar, RecyclerView.x xVar, boolean z10, boolean z11) {
        int i10;
        int i11;
        int childCount = getChildCount();
        int i12 = 1;
        if (z11) {
            i11 = getChildCount() - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = childCount;
            i11 = 0;
        }
        int d10 = xVar.d();
        ensureLayoutState();
        int n10 = this.mOrientationHelper.n();
        int i13 = this.mOrientationHelper.i();
        View view = null;
        View view2 = null;
        while (i11 != i10) {
            View childAt = getChildAt(i11);
            int position = getPosition(childAt);
            if (position >= 0 && position < d10 && x(sVar, xVar, position) == 0) {
                if (((RecyclerView.m) childAt.getLayoutParams()).m()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.mOrientationHelper.g(childAt) < i13 && this.mOrientationHelper.d(childAt) >= n10) {
                    return childAt;
                } else {
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i11 += i12;
        }
        return view != null ? view : view2;
    }

    public RecyclerView.m generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    public RecyclerView.m generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    public RecyclerView.m generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    public int getColumnCountForAccessibility(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.mOrientation == 1) {
            return this.f13056b;
        }
        if (xVar.d() < 1) {
            return 0;
        }
        return w(sVar, xVar, xVar.d() - 1) + 1;
    }

    public int getRowCountForAccessibility(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (this.mOrientation == 0) {
            return this.f13056b;
        }
        if (xVar.d() < 1) {
            return 0;
        }
        return w(sVar, xVar, xVar.d() - 1) + 1;
    }

    /* access modifiers changed from: package-private */
    public void layoutChunk(RecyclerView.s sVar, RecyclerView.x xVar, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        View e10;
        RecyclerView.s sVar2 = sVar;
        RecyclerView.x xVar2 = xVar;
        LinearLayoutManager.c cVar2 = cVar;
        LinearLayoutManager.b bVar2 = bVar;
        int m10 = this.mOrientationHelper.m();
        boolean z10 = m10 != 1073741824;
        int i23 = getChildCount() > 0 ? this.f13057c[this.f13056b] : 0;
        if (z10) {
            H();
        }
        boolean z11 = cVar2.f13094e == 1;
        int i24 = this.f13056b;
        if (!z11) {
            i24 = x(sVar2, xVar2, cVar2.f13093d) + y(sVar2, xVar2, cVar2.f13093d);
        }
        int i25 = 0;
        while (i25 < this.f13056b && cVar2.c(xVar2) && i24 > 0) {
            int i26 = cVar2.f13093d;
            int y10 = y(sVar2, xVar2, i26);
            if (y10 <= this.f13056b) {
                i24 -= y10;
                if (i24 < 0 || (e10 = cVar2.e(sVar2)) == null) {
                    break;
                }
                this.f13058d[i25] = e10;
                i25++;
            } else {
                throw new IllegalArgumentException("Item at position " + i26 + " requires " + y10 + " spans but GridLayoutManager has only " + this.f13056b + " spans.");
            }
        }
        if (i25 == 0) {
            bVar2.f13080b = true;
            return;
        }
        l(sVar2, xVar2, i25, z11);
        float f10 = 0.0f;
        int i27 = 0;
        for (int i28 = 0; i28 < i25; i28++) {
            View view = this.f13058d[i28];
            if (cVar2.f13101l == null) {
                if (z11) {
                    addView(view);
                } else {
                    addView(view, 0);
                }
            } else if (z11) {
                addDisappearingView(view);
            } else {
                addDisappearingView(view, 0);
            }
            calculateItemDecorationsForChild(view, this.f13062h);
            C(view, m10, false);
            int e11 = this.mOrientationHelper.e(view);
            if (e11 > i27) {
                i27 = e11;
            }
            float f11 = (((float) this.mOrientationHelper.f(view)) * 1.0f) / ((float) ((b) view.getLayoutParams()).f13066f);
            if (f11 > f10) {
                f10 = f11;
            }
        }
        if (z10) {
            A(f10, i23);
            i27 = 0;
            for (int i29 = 0; i29 < i25; i29++) {
                View view2 = this.f13058d[i29];
                C(view2, 1073741824, true);
                int e12 = this.mOrientationHelper.e(view2);
                if (e12 > i27) {
                    i27 = e12;
                }
            }
        }
        for (int i30 = 0; i30 < i25; i30++) {
            View view3 = this.f13058d[i30];
            if (this.mOrientationHelper.e(view3) != i27) {
                b bVar3 = (b) view3.getLayoutParams();
                Rect rect = bVar3.f13160b;
                int i31 = rect.top + rect.bottom + bVar3.topMargin + bVar3.bottomMargin;
                int i32 = rect.left + rect.right + bVar3.leftMargin + bVar3.rightMargin;
                int u10 = u(bVar3.f13065e, bVar3.f13066f);
                if (this.mOrientation == 1) {
                    i22 = RecyclerView.LayoutManager.getChildMeasureSpec(u10, 1073741824, i32, bVar3.width, false);
                    i21 = View.MeasureSpec.makeMeasureSpec(i27 - i31, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i27 - i32, 1073741824);
                    i21 = RecyclerView.LayoutManager.getChildMeasureSpec(u10, 1073741824, i31, bVar3.height, false);
                    i22 = makeMeasureSpec;
                }
                D(view3, i22, i21, true);
            }
        }
        bVar2.f13079a = i27;
        if (this.mOrientation == 1) {
            if (cVar2.f13095f == -1) {
                i13 = cVar2.f13091b;
                i20 = i13 - i27;
            } else {
                i20 = cVar2.f13091b;
                i13 = i20 + i27;
            }
            i10 = i20;
            i12 = 0;
            i11 = 0;
        } else {
            if (cVar2.f13095f == -1) {
                i19 = cVar2.f13091b;
                i18 = i19 - i27;
            } else {
                i18 = cVar2.f13091b;
                i19 = i18 + i27;
            }
            i11 = i18;
            i10 = 0;
            i12 = i19;
            i13 = 0;
        }
        int i33 = 0;
        while (i33 < i25) {
            View view4 = this.f13058d[i33];
            b bVar4 = (b) view4.getLayoutParams();
            if (this.mOrientation == 1) {
                if (isLayoutRTL()) {
                    int paddingLeft = getPaddingLeft() + this.f13057c[this.f13056b - bVar4.f13065e];
                    i17 = i13;
                    i16 = paddingLeft;
                    i15 = paddingLeft - this.mOrientationHelper.f(view4);
                } else {
                    int paddingLeft2 = getPaddingLeft() + this.f13057c[bVar4.f13065e];
                    i17 = i13;
                    i15 = paddingLeft2;
                    i16 = this.mOrientationHelper.f(view4) + paddingLeft2;
                }
                i14 = i10;
            } else {
                int paddingTop = getPaddingTop() + this.f13057c[bVar4.f13065e];
                i14 = paddingTop;
                i16 = i12;
                i15 = i11;
                i17 = this.mOrientationHelper.f(view4) + paddingTop;
            }
            layoutDecoratedWithMargins(view4, i15, i14, i16, i17);
            if (bVar4.m() || bVar4.k()) {
                bVar2.f13081c = true;
            }
            bVar2.f13082d |= view4.hasFocusable();
            i33++;
            i13 = i17;
            i12 = i16;
            i11 = i15;
            i10 = i14;
        }
        Arrays.fill(this.f13058d, (Object) null);
    }

    /* access modifiers changed from: package-private */
    public void onAnchorReady(RecyclerView.s sVar, RecyclerView.x xVar, LinearLayoutManager.a aVar, int i10) {
        super.onAnchorReady(sVar, xVar, aVar, i10);
        H();
        if (xVar.d() > 0 && !xVar.j()) {
            s(sVar, xVar, aVar, i10);
        }
        t();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00d6, code lost:
        if (r13 == (r2 > r15)) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00f6, code lost:
        if (r13 == r11) goto L_0x00b8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0107  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.s r26, androidx.recyclerview.widget.RecyclerView.x r27) {
        /*
            r23 = this;
            r0 = r23
            r1 = r26
            r2 = r27
            android.view.View r3 = r23.findContainingItemView(r24)
            r4 = 0
            if (r3 != 0) goto L_0x000e
            return r4
        L_0x000e:
            android.view.ViewGroup$LayoutParams r5 = r3.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r5 = (androidx.recyclerview.widget.GridLayoutManager.b) r5
            int r6 = r5.f13065e
            int r5 = r5.f13066f
            int r5 = r5 + r6
            android.view.View r7 = super.onFocusSearchFailed(r24, r25, r26, r27)
            if (r7 != 0) goto L_0x0020
            return r4
        L_0x0020:
            r7 = r25
            int r7 = r0.convertFocusDirectionToLayoutDirection(r7)
            r9 = 1
            if (r7 != r9) goto L_0x002b
            r7 = r9
            goto L_0x002c
        L_0x002b:
            r7 = 0
        L_0x002c:
            boolean r10 = r0.mShouldReverseLayout
            if (r7 == r10) goto L_0x0032
            r7 = r9
            goto L_0x0033
        L_0x0032:
            r7 = 0
        L_0x0033:
            r10 = -1
            if (r7 == 0) goto L_0x003e
            int r7 = r23.getChildCount()
            int r7 = r7 - r9
            r11 = r10
            r12 = r11
            goto L_0x0045
        L_0x003e:
            int r7 = r23.getChildCount()
            r11 = r7
            r12 = r9
            r7 = 0
        L_0x0045:
            int r13 = r0.mOrientation
            if (r13 != r9) goto L_0x0051
            boolean r13 = r23.isLayoutRTL()
            if (r13 == 0) goto L_0x0051
            r13 = r9
            goto L_0x0052
        L_0x0051:
            r13 = 0
        L_0x0052:
            int r14 = r0.w(r1, r2, r7)
            r15 = r10
            r16 = r15
            r8 = 0
            r17 = 0
            r10 = r7
            r7 = r4
        L_0x005e:
            if (r10 == r11) goto L_0x0149
            int r9 = r0.w(r1, r2, r10)
            android.view.View r1 = r0.getChildAt(r10)
            if (r1 != r3) goto L_0x006c
            goto L_0x0149
        L_0x006c:
            boolean r18 = r1.hasFocusable()
            if (r18 == 0) goto L_0x0086
            if (r9 == r14) goto L_0x0086
            if (r4 == 0) goto L_0x0078
            goto L_0x0149
        L_0x0078:
            r18 = r3
            r21 = r7
            r19 = r8
            r20 = r11
            r7 = r16
            r8 = r17
            goto L_0x0135
        L_0x0086:
            android.view.ViewGroup$LayoutParams r9 = r1.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r9 = (androidx.recyclerview.widget.GridLayoutManager.b) r9
            int r2 = r9.f13065e
            r18 = r3
            int r3 = r9.f13066f
            int r3 = r3 + r2
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x009e
            if (r2 != r6) goto L_0x009e
            if (r3 != r5) goto L_0x009e
            return r1
        L_0x009e:
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00a6
            if (r4 == 0) goto L_0x00ae
        L_0x00a6:
            boolean r19 = r1.hasFocusable()
            if (r19 != 0) goto L_0x00ba
            if (r7 != 0) goto L_0x00ba
        L_0x00ae:
            r21 = r7
        L_0x00b0:
            r19 = r8
            r20 = r11
            r7 = r16
            r8 = r17
        L_0x00b8:
            r11 = 1
            goto L_0x0105
        L_0x00ba:
            int r19 = java.lang.Math.max(r2, r6)
            int r20 = java.lang.Math.min(r3, r5)
            r21 = r7
            int r7 = r20 - r19
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00d9
            if (r7 <= r8) goto L_0x00cf
        L_0x00ce:
            goto L_0x00b0
        L_0x00cf:
            if (r7 != r8) goto L_0x00fc
            if (r2 <= r15) goto L_0x00d5
            r7 = 1
            goto L_0x00d6
        L_0x00d5:
            r7 = 0
        L_0x00d6:
            if (r13 != r7) goto L_0x00fc
            goto L_0x00ce
        L_0x00d9:
            if (r4 != 0) goto L_0x00fc
            r19 = r8
            r20 = r11
            r8 = 0
            r11 = 1
            boolean r22 = r0.isViewPartiallyVisible(r1, r8, r11)
            if (r22 == 0) goto L_0x0100
            r8 = r17
            if (r7 <= r8) goto L_0x00ee
            r7 = r16
            goto L_0x0105
        L_0x00ee:
            if (r7 != r8) goto L_0x00f9
            r7 = r16
            if (r2 <= r7) goto L_0x00f5
            goto L_0x00f6
        L_0x00f5:
            r11 = 0
        L_0x00f6:
            if (r13 != r11) goto L_0x0104
            goto L_0x00b8
        L_0x00f9:
            r7 = r16
            goto L_0x0104
        L_0x00fc:
            r19 = r8
            r20 = r11
        L_0x0100:
            r7 = r16
            r8 = r17
        L_0x0104:
            r11 = 0
        L_0x0105:
            if (r11 == 0) goto L_0x0135
            boolean r11 = r1.hasFocusable()
            if (r11 == 0) goto L_0x0123
            int r4 = r9.f13065e
            int r3 = java.lang.Math.min(r3, r5)
            int r2 = java.lang.Math.max(r2, r6)
            int r2 = r3 - r2
            r15 = r4
            r16 = r7
            r17 = r8
            r7 = r21
            r4 = r1
            r8 = r2
            goto L_0x013d
        L_0x0123:
            int r7 = r9.f13065e
            int r3 = java.lang.Math.min(r3, r5)
            int r2 = java.lang.Math.max(r2, r6)
            int r17 = r3 - r2
            r16 = r7
            r8 = r19
            r7 = r1
            goto L_0x013d
        L_0x0135:
            r16 = r7
            r17 = r8
            r8 = r19
            r7 = r21
        L_0x013d:
            int r10 = r10 + r12
            r1 = r26
            r2 = r27
            r3 = r18
            r11 = r20
            r9 = 1
            goto L_0x005e
        L_0x0149:
            r21 = r7
            if (r4 == 0) goto L_0x014e
            goto L_0x0150
        L_0x014e:
            r4 = r21
        L_0x0150:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$s, androidx.recyclerview.widget.RecyclerView$x):android.view.View");
    }

    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.s sVar, RecyclerView.x xVar, View view, f0 f0Var) {
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        int i12;
        int i13;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, f0Var);
            return;
        }
        b bVar = (b) layoutParams;
        int w10 = w(sVar, xVar, bVar.f());
        if (this.mOrientation == 0) {
            i13 = bVar.p();
            i12 = bVar.s();
            i10 = 1;
            z11 = false;
            z10 = false;
            i11 = w10;
        } else {
            i12 = 1;
            i11 = bVar.p();
            i10 = bVar.s();
            z11 = false;
            z10 = false;
            i13 = w10;
        }
        f0Var.c1(f0.d.h(i13, i12, i11, i10, z11, z10));
    }

    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        this.f13061g.h();
        this.f13061g.g();
    }

    public void onItemsChanged(RecyclerView recyclerView) {
        this.f13061g.h();
        this.f13061g.g();
    }

    public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.f13061g.h();
        this.f13061g.g();
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        this.f13061g.h();
        this.f13061g.g();
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.f13061g.h();
        this.f13061g.g();
    }

    public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (xVar.j()) {
            m();
        }
        super.onLayoutChildren(sVar, xVar);
        p();
    }

    public void onLayoutCompleted(RecyclerView.x xVar) {
        super.onLayoutCompleted(xVar);
        this.f13055a = false;
    }

    public int scrollHorizontallyBy(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        H();
        t();
        return super.scrollHorizontallyBy(i10, sVar, xVar);
    }

    public int scrollVerticallyBy(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        H();
        t();
        return super.scrollVerticallyBy(i10, sVar, xVar);
    }

    public void setMeasuredDimension(Rect rect, int i10, int i11) {
        int i12;
        int i13;
        if (this.f13057c == null) {
            super.setMeasuredDimension(rect, i10, i11);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            i13 = RecyclerView.LayoutManager.chooseSize(i11, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.f13057c;
            i12 = RecyclerView.LayoutManager.chooseSize(i10, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            i12 = RecyclerView.LayoutManager.chooseSize(i10, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.f13057c;
            i13 = RecyclerView.LayoutManager.chooseSize(i11, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(i12, i13);
    }

    public void setStackFromEnd(boolean z10) {
        if (!z10) {
            super.setStackFromEnd(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f13055a;
    }

    /* access modifiers changed from: package-private */
    public int u(int i10, int i11) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f13057c;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f13057c;
        int i12 = this.f13056b;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    public int v() {
        return this.f13056b;
    }

    public c z() {
        return this.f13061g;
    }
}
