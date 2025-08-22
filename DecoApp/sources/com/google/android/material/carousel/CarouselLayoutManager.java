package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.q1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.google.android.material.carousel.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v2.a;

public class CarouselLayoutManager extends RecyclerView.LayoutManager implements a {

    /* renamed from: j  reason: collision with root package name */
    private static final String f23084j = "CarouselLayoutManager";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public int f23085a;

    /* renamed from: b  reason: collision with root package name */
    private int f23086b;

    /* renamed from: c  reason: collision with root package name */
    private int f23087c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f23088d = false;

    /* renamed from: e  reason: collision with root package name */
    private final c f23089e = new c();
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private b f23090f;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public d f23091g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private c f23092h;

    /* renamed from: i  reason: collision with root package name */
    private int f23093i = 0;

    class a extends r {
        a(Context context) {
            super(context);
        }

        @Nullable
        public PointF a(int i10) {
            if (CarouselLayoutManager.this.f23091g == null) {
                return null;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return new PointF(((float) carouselLayoutManager.H(carouselLayoutManager.f23091g.f(), i10)) - ((float) CarouselLayoutManager.this.f23085a), 0.0f);
        }

        public int u(View view, int i10) {
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return (int) (((float) CarouselLayoutManager.this.f23085a) - ((float) carouselLayoutManager.H(carouselLayoutManager.f23091g.f(), CarouselLayoutManager.this.getPosition(view))));
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        View f23095a;

        /* renamed from: b  reason: collision with root package name */
        float f23096b;

        /* renamed from: c  reason: collision with root package name */
        d f23097c;

        b(View view, float f10, d dVar) {
            this.f23095a = view;
            this.f23096b = f10;
            this.f23097c = dVar;
        }
    }

    private static class c extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        private final Paint f23098a;

        /* renamed from: b  reason: collision with root package name */
        private List<c.C0257c> f23099b = Collections.unmodifiableList(new ArrayList());

        c() {
            Paint paint = new Paint();
            this.f23098a = paint;
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        public void i(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.x xVar) {
            super.i(canvas, recyclerView, xVar);
            this.f23098a.setStrokeWidth(recyclerView.getResources().getDimension(a.f.m3_carousel_debug_keyline_width));
            for (c.C0257c next : this.f23099b) {
                this.f23098a.setColor(q1.i(-65281, -16776961, next.f23130c));
                canvas.drawLine(next.f23129b, (float) ((CarouselLayoutManager) recyclerView.getLayoutManager()).G(), next.f23129b, (float) ((CarouselLayoutManager) recyclerView.getLayoutManager()).D(), this.f23098a);
            }
        }

        /* access modifiers changed from: package-private */
        public void j(List<c.C0257c> list) {
            this.f23099b = Collections.unmodifiableList(list);
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        final c.C0257c f23100a;

        /* renamed from: b  reason: collision with root package name */
        final c.C0257c f23101b;

        d(c.C0257c cVar, c.C0257c cVar2) {
            androidx.core.util.r.a(cVar.f23128a <= cVar2.f23128a);
            this.f23100a = cVar;
            this.f23101b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        Q(new i());
    }

    private void A(RecyclerView.s sVar, RecyclerView.x xVar) {
        P(sVar);
        if (getChildCount() == 0) {
            u(sVar, this.f23093i - 1);
            t(sVar, xVar, this.f23093i);
        } else {
            int position = getPosition(getChildAt(0));
            int position2 = getPosition(getChildAt(getChildCount() - 1));
            u(sVar, position - 1);
            t(sVar, xVar, position2 + 1);
        }
        U();
    }

    private float B(View view) {
        Rect rect = new Rect();
        super.getDecoratedBoundsWithMargins(view, rect);
        return (float) rect.centerX();
    }

    private float C(float f10, d dVar) {
        c.C0257c cVar = dVar.f23100a;
        float f11 = cVar.f23131d;
        c.C0257c cVar2 = dVar.f23101b;
        return com.google.android.material.animation.b.b(f11, cVar2.f23131d, cVar.f23129b, cVar2.f23129b, f10);
    }

    /* access modifiers changed from: private */
    public int D() {
        return getHeight() - getPaddingBottom();
    }

    private int E() {
        if (J()) {
            return 0;
        }
        return getWidth();
    }

    private int F() {
        if (J()) {
            return getWidth();
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public int G() {
        return getPaddingTop();
    }

    /* access modifiers changed from: private */
    public int H(c cVar, int i10) {
        return J() ? (int) (((((float) a()) - cVar.f().f23128a) - (((float) i10) * cVar.d())) - (cVar.d() / 2.0f)) : (int) (((((float) i10) * cVar.d()) - cVar.a().f23128a) + (cVar.d() / 2.0f));
    }

    private static d I(List<c.C0257c> list, float f10, boolean z10) {
        float f11 = Float.MAX_VALUE;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        float f12 = -3.4028235E38f;
        float f13 = Float.MAX_VALUE;
        float f14 = Float.MAX_VALUE;
        for (int i14 = 0; i14 < list.size(); i14++) {
            c.C0257c cVar = list.get(i14);
            float f15 = z10 ? cVar.f23129b : cVar.f23128a;
            float abs = Math.abs(f15 - f10);
            if (f15 <= f10 && abs <= f11) {
                i10 = i14;
                f11 = abs;
            }
            if (f15 > f10 && abs <= f13) {
                i12 = i14;
                f13 = abs;
            }
            if (f15 <= f14) {
                i11 = i14;
                f14 = f15;
            }
            if (f15 > f12) {
                i13 = i14;
                f12 = f15;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new d(list.get(i10), list.get(i12));
    }

    private boolean J() {
        return getLayoutDirection() == 1;
    }

    private boolean K(float f10, d dVar) {
        int s10 = s((int) f10, (int) (C(f10, dVar) / 2.0f));
        if (J()) {
            if (s10 < 0) {
                return true;
            }
        } else if (s10 > a()) {
            return true;
        }
        return false;
    }

    private boolean L(float f10, d dVar) {
        int r10 = r((int) f10, (int) (C(f10, dVar) / 2.0f));
        if (J()) {
            if (r10 > a()) {
                return true;
            }
        } else if (r10 < 0) {
            return true;
        }
        return false;
    }

    private void M() {
        if (this.f23088d && Log.isLoggable(f23084j, 3)) {
            Log.d(f23084j, "internal representation of views on the screen");
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                float B = B(childAt);
                Log.d(f23084j, "item position " + getPosition(childAt) + ", center:" + B + ", child index:" + i10);
            }
            Log.d(f23084j, "==============");
        }
    }

    private b N(RecyclerView.s sVar, float f10, int i10) {
        View p10 = sVar.p(i10);
        measureChildWithMargins(p10, 0, 0);
        float r10 = (float) r((int) f10, (int) (this.f23092h.d() / 2.0f));
        d I = I(this.f23092h.e(), r10, false);
        float v10 = v(p10, r10, I);
        S(p10, r10, I);
        return new b(p10, v10, I);
    }

    private void O(View view, float f10, float f11, Rect rect) {
        float r10 = (float) r((int) f10, (int) f11);
        d I = I(this.f23092h.e(), r10, false);
        float v10 = v(view, r10, I);
        S(view, r10, I);
        super.getDecoratedBoundsWithMargins(view, rect);
        view.offsetLeftAndRight((int) (v10 - (((float) rect.left) + f11)));
    }

    private void P(RecyclerView.s sVar) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            float B = B(childAt);
            if (!L(B, I(this.f23092h.e(), B, true))) {
                break;
            }
            removeAndRecycleView(childAt, sVar);
        }
        while (getChildCount() - 1 >= 0) {
            View childAt2 = getChildAt(getChildCount() - 1);
            float B2 = B(childAt2);
            if (K(B2, I(this.f23092h.e(), B2, true))) {
                removeAndRecycleView(childAt2, sVar);
            } else {
                return;
            }
        }
    }

    private void S(View view, float f10, d dVar) {
        if (view instanceof e) {
            c.C0257c cVar = dVar.f23100a;
            float f11 = cVar.f23130c;
            c.C0257c cVar2 = dVar.f23101b;
            ((e) view).setMaskXPercentage(com.google.android.material.animation.b.b(f11, cVar2.f23130c, cVar.f23128a, cVar2.f23128a, f10));
        }
    }

    private void T() {
        int i10 = this.f23087c;
        int i11 = this.f23086b;
        this.f23092h = i10 <= i11 ? J() ? this.f23091g.h() : this.f23091g.g() : this.f23091g.i((float) this.f23085a, (float) i11, (float) i10);
        this.f23089e.j(this.f23092h.e());
    }

    private void U() {
        if (this.f23088d && getChildCount() >= 1) {
            int i10 = 0;
            while (i10 < getChildCount() - 1) {
                int position = getPosition(getChildAt(i10));
                int i11 = i10 + 1;
                int position2 = getPosition(getChildAt(i11));
                if (position <= position2) {
                    i10 = i11;
                } else {
                    M();
                    throw new IllegalStateException("Detected invalid child order. Child at index [" + i10 + "] had adapter position [" + position + "] and child at index [" + i11 + "] had adapter position [" + position2 + "].");
                }
            }
        }
    }

    private void q(View view, int i10, float f10) {
        float d10 = this.f23092h.d() / 2.0f;
        addView(view, i10);
        layoutDecoratedWithMargins(view, (int) (f10 - d10), G(), (int) (f10 + d10), D());
    }

    private int r(int i10, int i11) {
        return J() ? i10 - i11 : i10 + i11;
    }

    private int s(int i10, int i11) {
        return J() ? i10 + i11 : i10 - i11;
    }

    private int scrollBy(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        int y10 = y(i10, this.f23085a, this.f23086b, this.f23087c);
        this.f23085a += y10;
        T();
        float d10 = this.f23092h.d() / 2.0f;
        int w10 = w(getPosition(getChildAt(0)));
        Rect rect = new Rect();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            O(getChildAt(i11), (float) w10, d10, rect);
            w10 = r(w10, (int) this.f23092h.d());
        }
        A(sVar, xVar);
        return y10;
    }

    private void t(RecyclerView.s sVar, RecyclerView.x xVar, int i10) {
        int w10 = w(i10);
        while (i10 < xVar.d()) {
            b N = N(sVar, (float) w10, i10);
            if (!K(N.f23096b, N.f23097c)) {
                w10 = r(w10, (int) this.f23092h.d());
                if (!L(N.f23096b, N.f23097c)) {
                    q(N.f23095a, -1, N.f23096b);
                }
                i10++;
            } else {
                return;
            }
        }
    }

    private void u(RecyclerView.s sVar, int i10) {
        int w10 = w(i10);
        while (i10 >= 0) {
            b N = N(sVar, (float) w10, i10);
            if (!L(N.f23096b, N.f23097c)) {
                w10 = s(w10, (int) this.f23092h.d());
                if (!K(N.f23096b, N.f23097c)) {
                    q(N.f23095a, 0, N.f23096b);
                }
                i10--;
            } else {
                return;
            }
        }
    }

    private float v(View view, float f10, d dVar) {
        c.C0257c cVar = dVar.f23100a;
        float f11 = cVar.f23129b;
        c.C0257c cVar2 = dVar.f23101b;
        float b10 = com.google.android.material.animation.b.b(f11, cVar2.f23129b, cVar.f23128a, cVar2.f23128a, f10);
        if (dVar.f23101b != this.f23092h.c() && dVar.f23100a != this.f23092h.h()) {
            return b10;
        }
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        float d10 = ((float) (mVar.rightMargin + mVar.leftMargin)) / this.f23092h.d();
        c.C0257c cVar3 = dVar.f23101b;
        return b10 + ((f10 - cVar3.f23128a) * ((1.0f - cVar3.f23130c) + d10));
    }

    private int w(int i10) {
        return r((int) ((float) (F() - this.f23085a)), (int) (this.f23092h.d() * ((float) i10)));
    }

    private int x(RecyclerView.x xVar, d dVar) {
        boolean J = J();
        c g10 = J ? dVar.g() : dVar.h();
        c.C0257c a10 = J ? g10.a() : g10.f();
        float d10 = ((((float) (xVar.d() - 1)) * g10.d()) + ((float) getPaddingEnd())) * (J ? -1.0f : 1.0f);
        float F = a10.f23128a - ((float) F());
        float E = ((float) E()) - a10.f23128a;
        if (Math.abs(F) > Math.abs(d10)) {
            return 0;
        }
        return (int) ((d10 - F) + E);
    }

    private static int y(int i10, int i11, int i12, int i13) {
        int i14 = i11 + i10;
        return i14 < i12 ? i12 - i11 : i14 > i13 ? i13 - i11 : i10;
    }

    private int z(d dVar) {
        boolean J = J();
        c h10 = J ? dVar.h() : dVar.g();
        return (int) ((((float) (getPaddingStart() * (J ? 1 : -1))) + ((float) F())) - ((float) s((int) (J ? h10.f() : h10.a()).f23128a, (int) (h10.d() / 2.0f))));
    }

    public void Q(@NonNull b bVar) {
        this.f23090f = bVar;
        this.f23091g = null;
        requestLayout();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void R(@NonNull RecyclerView recyclerView, boolean z10) {
        this.f23088d = z10;
        recyclerView.removeItemDecoration(this.f23089e);
        if (z10) {
            recyclerView.addItemDecoration(this.f23089e);
        }
        recyclerView.invalidateItemDecorations();
    }

    public int a() {
        return getWidth();
    }

    public boolean canScrollHorizontally() {
        return true;
    }

    public int computeHorizontalScrollExtent(@NonNull RecyclerView.x xVar) {
        return (int) this.f23091g.f().d();
    }

    public int computeHorizontalScrollOffset(@NonNull RecyclerView.x xVar) {
        return this.f23085a;
    }

    public int computeHorizontalScrollRange(@NonNull RecyclerView.x xVar) {
        return this.f23087c - this.f23086b;
    }

    public RecyclerView.m generateDefaultLayoutParams() {
        return new RecyclerView.m(-2, -2);
    }

    public void getDecoratedBoundsWithMargins(@NonNull View view, @NonNull Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        float centerX = (float) rect.centerX();
        float width = (((float) rect.width()) - C(centerX, I(this.f23092h.e(), centerX, true))) / 2.0f;
        rect.set((int) (((float) rect.left) + width), rect.top, (int) (((float) rect.right) - width), rect.bottom);
    }

    public void measureChildWithMargins(@NonNull View view, int i10, int i11) {
        if (view instanceof e) {
            RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
            Rect rect = new Rect();
            calculateItemDecorationsForChild(view, rect);
            int i12 = i10 + rect.left + rect.right;
            int i13 = i11 + rect.top + rect.bottom;
            d dVar = this.f23091g;
            view.measure(RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + mVar.leftMargin + mVar.rightMargin + i12, (int) (dVar != null ? dVar.f().d() : (float) mVar.width), canScrollHorizontally()), RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + mVar.topMargin + mVar.bottomMargin + i13, mVar.height, canScrollVertically()));
            return;
        }
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
        if (xVar.d() <= 0) {
            removeAndRecycleAllViews(sVar);
            this.f23093i = 0;
            return;
        }
        boolean J = J();
        boolean z10 = this.f23091g == null;
        if (z10) {
            View p10 = sVar.p(0);
            measureChildWithMargins(p10, 0, 0);
            c b10 = this.f23090f.b(this, p10);
            if (J) {
                b10 = c.j(b10);
            }
            this.f23091g = d.e(this, b10);
        }
        int z11 = z(this.f23091g);
        int x10 = x(xVar, this.f23091g);
        int i10 = J ? x10 : z11;
        this.f23086b = i10;
        if (J) {
            x10 = z11;
        }
        this.f23087c = x10;
        if (z10) {
            this.f23085a = z11;
        } else {
            int i11 = this.f23085a;
            this.f23085a = i11 + y(0, i11, i10, x10);
        }
        this.f23093i = x.a.e(this.f23093i, 0, xVar.d());
        T();
        detachAndScrapAttachedViews(sVar);
        A(sVar, xVar);
    }

    public void onLayoutCompleted(RecyclerView.x xVar) {
        super.onLayoutCompleted(xVar);
        if (getChildCount() == 0) {
            this.f23093i = 0;
        } else {
            this.f23093i = getPosition(getChildAt(0));
        }
        U();
    }

    public boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10, boolean z11) {
        d dVar = this.f23091g;
        if (dVar == null) {
            return false;
        }
        int H = H(dVar.f(), getPosition(view)) - this.f23085a;
        if (z11 || H == 0) {
            return false;
        }
        recyclerView.scrollBy(H, 0);
        return true;
    }

    public int scrollHorizontallyBy(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (canScrollHorizontally()) {
            return scrollBy(i10, sVar, xVar);
        }
        return 0;
    }

    public void scrollToPosition(int i10) {
        d dVar = this.f23091g;
        if (dVar != null) {
            this.f23085a = H(dVar.f(), i10);
            this.f23093i = x.a.e(i10, 0, Math.max(0, getItemCount() - 1));
            T();
            requestLayout();
        }
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.x xVar, int i10) {
        a aVar = new a(recyclerView.getContext());
        aVar.q(i10);
        startSmoothScroll(aVar);
    }
}
