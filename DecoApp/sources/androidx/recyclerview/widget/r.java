package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

public class r extends RecyclerView.w {

    /* renamed from: q  reason: collision with root package name */
    private static final boolean f13698q = false;

    /* renamed from: r  reason: collision with root package name */
    private static final float f13699r = 25.0f;

    /* renamed from: s  reason: collision with root package name */
    private static final int f13700s = 10000;

    /* renamed from: t  reason: collision with root package name */
    public static final int f13701t = -1;

    /* renamed from: u  reason: collision with root package name */
    public static final int f13702u = 1;

    /* renamed from: v  reason: collision with root package name */
    public static final int f13703v = 0;

    /* renamed from: w  reason: collision with root package name */
    private static final float f13704w = 1.2f;

    /* renamed from: i  reason: collision with root package name */
    protected final LinearInterpolator f13705i = new LinearInterpolator();

    /* renamed from: j  reason: collision with root package name */
    protected final DecelerateInterpolator f13706j = new DecelerateInterpolator();

    /* renamed from: k  reason: collision with root package name */
    protected PointF f13707k;

    /* renamed from: l  reason: collision with root package name */
    private final DisplayMetrics f13708l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f13709m = false;

    /* renamed from: n  reason: collision with root package name */
    private float f13710n;

    /* renamed from: o  reason: collision with root package name */
    protected int f13711o = 0;

    /* renamed from: p  reason: collision with root package name */
    protected int f13712p = 0;

    public r(Context context) {
        this.f13708l = context.getResources().getDisplayMetrics();
    }

    private float B() {
        if (!this.f13709m) {
            this.f13710n = w(this.f13708l);
            this.f13709m = true;
        }
        return this.f13710n;
    }

    private int z(int i10, int i11) {
        int i12 = i10 - i11;
        if (i10 * i12 <= 0) {
            return 0;
        }
        return i12;
    }

    /* access modifiers changed from: protected */
    public int A() {
        PointF pointF = this.f13707k;
        if (pointF != null) {
            float f10 = pointF.x;
            if (f10 != 0.0f) {
                return f10 > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    /* access modifiers changed from: protected */
    public int C() {
        PointF pointF = this.f13707k;
        if (pointF != null) {
            float f10 = pointF.y;
            if (f10 != 0.0f) {
                return f10 > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    /* access modifiers changed from: protected */
    public void D(RecyclerView.w.a aVar) {
        PointF a10 = a(f());
        if (a10 == null || (a10.x == 0.0f && a10.y == 0.0f)) {
            aVar.f(f());
            s();
            return;
        }
        j(a10);
        this.f13707k = a10;
        this.f13711o = (int) (a10.x * 10000.0f);
        this.f13712p = (int) (a10.y * 10000.0f);
        aVar.l((int) (((float) this.f13711o) * f13704w), (int) (((float) this.f13712p) * f13704w), (int) (((float) y(10000)) * f13704w), this.f13705i);
    }

    /* access modifiers changed from: protected */
    public void m(int i10, int i11, RecyclerView.x xVar, RecyclerView.w.a aVar) {
        if (c() == 0) {
            s();
            return;
        }
        this.f13711o = z(this.f13711o, i10);
        int z10 = z(this.f13712p, i11);
        this.f13712p = z10;
        if (this.f13711o == 0 && z10 == 0) {
            D(aVar);
        }
    }

    /* access modifiers changed from: protected */
    public void n() {
    }

    /* access modifiers changed from: protected */
    public void o() {
        this.f13712p = 0;
        this.f13711o = 0;
        this.f13707k = null;
    }

    /* access modifiers changed from: protected */
    public void p(View view, RecyclerView.x xVar, RecyclerView.w.a aVar) {
        int u10 = u(view, A());
        int v10 = v(view, C());
        int x10 = x((int) Math.sqrt((double) ((u10 * u10) + (v10 * v10))));
        if (x10 > 0) {
            aVar.l(-u10, -v10, x10, this.f13706j);
        }
    }

    public int t(int i10, int i11, int i12, int i13, int i14) {
        if (i14 == -1) {
            return i12 - i10;
        }
        if (i14 == 0) {
            int i15 = i12 - i10;
            if (i15 > 0) {
                return i15;
            }
            int i16 = i13 - i11;
            if (i16 < 0) {
                return i16;
            }
            return 0;
        } else if (i14 == 1) {
            return i13 - i11;
        } else {
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
    }

    public int u(View view, int i10) {
        RecyclerView.LayoutManager e10 = e();
        if (e10 == null || !e10.canScrollHorizontally()) {
            return 0;
        }
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        return t(e10.getDecoratedLeft(view) - mVar.leftMargin, e10.getDecoratedRight(view) + mVar.rightMargin, e10.getPaddingLeft(), e10.getWidth() - e10.getPaddingRight(), i10);
    }

    public int v(View view, int i10) {
        RecyclerView.LayoutManager e10 = e();
        if (e10 == null || !e10.canScrollVertically()) {
            return 0;
        }
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        return t(e10.getDecoratedTop(view) - mVar.topMargin, e10.getDecoratedBottom(view) + mVar.bottomMargin, e10.getPaddingTop(), e10.getHeight() - e10.getPaddingBottom(), i10);
    }

    /* access modifiers changed from: protected */
    public float w(DisplayMetrics displayMetrics) {
        return 25.0f / ((float) displayMetrics.densityDpi);
    }

    /* access modifiers changed from: protected */
    public int x(int i10) {
        return (int) Math.ceil(((double) y(i10)) / 0.3356d);
    }

    /* access modifiers changed from: protected */
    public int y(int i10) {
        return (int) Math.ceil((double) (((float) Math.abs(i10)) * B()));
    }
}
