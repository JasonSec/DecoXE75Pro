package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public abstract class y {

    /* renamed from: d  reason: collision with root package name */
    private static final int f13758d = Integer.MIN_VALUE;

    /* renamed from: e  reason: collision with root package name */
    public static final int f13759e = 0;

    /* renamed from: f  reason: collision with root package name */
    public static final int f13760f = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final RecyclerView.LayoutManager f13761a;

    /* renamed from: b  reason: collision with root package name */
    private int f13762b;

    /* renamed from: c  reason: collision with root package name */
    final Rect f13763c;

    class a extends y {
        a(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, (a) null);
        }

        public int d(View view) {
            return this.f13761a.getDecoratedRight(view) + ((RecyclerView.m) view.getLayoutParams()).rightMargin;
        }

        public int e(View view) {
            RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
            return this.f13761a.getDecoratedMeasuredWidth(view) + mVar.leftMargin + mVar.rightMargin;
        }

        public int f(View view) {
            RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
            return this.f13761a.getDecoratedMeasuredHeight(view) + mVar.topMargin + mVar.bottomMargin;
        }

        public int g(View view) {
            return this.f13761a.getDecoratedLeft(view) - ((RecyclerView.m) view.getLayoutParams()).leftMargin;
        }

        public int h() {
            return this.f13761a.getWidth();
        }

        public int i() {
            return this.f13761a.getWidth() - this.f13761a.getPaddingRight();
        }

        public int j() {
            return this.f13761a.getPaddingRight();
        }

        public int l() {
            return this.f13761a.getWidthMode();
        }

        public int m() {
            return this.f13761a.getHeightMode();
        }

        public int n() {
            return this.f13761a.getPaddingLeft();
        }

        public int o() {
            return (this.f13761a.getWidth() - this.f13761a.getPaddingLeft()) - this.f13761a.getPaddingRight();
        }

        public int q(View view) {
            this.f13761a.getTransformedBoundingBox(view, true, this.f13763c);
            return this.f13763c.right;
        }

        public int r(View view) {
            this.f13761a.getTransformedBoundingBox(view, true, this.f13763c);
            return this.f13763c.left;
        }

        public void s(View view, int i10) {
            view.offsetLeftAndRight(i10);
        }

        public void t(int i10) {
            this.f13761a.offsetChildrenHorizontal(i10);
        }
    }

    class b extends y {
        b(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, (a) null);
        }

        public int d(View view) {
            return this.f13761a.getDecoratedBottom(view) + ((RecyclerView.m) view.getLayoutParams()).bottomMargin;
        }

        public int e(View view) {
            RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
            return this.f13761a.getDecoratedMeasuredHeight(view) + mVar.topMargin + mVar.bottomMargin;
        }

        public int f(View view) {
            RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
            return this.f13761a.getDecoratedMeasuredWidth(view) + mVar.leftMargin + mVar.rightMargin;
        }

        public int g(View view) {
            return this.f13761a.getDecoratedTop(view) - ((RecyclerView.m) view.getLayoutParams()).topMargin;
        }

        public int h() {
            return this.f13761a.getHeight();
        }

        public int i() {
            return this.f13761a.getHeight() - this.f13761a.getPaddingBottom();
        }

        public int j() {
            return this.f13761a.getPaddingBottom();
        }

        public int l() {
            return this.f13761a.getHeightMode();
        }

        public int m() {
            return this.f13761a.getWidthMode();
        }

        public int n() {
            return this.f13761a.getPaddingTop();
        }

        public int o() {
            return (this.f13761a.getHeight() - this.f13761a.getPaddingTop()) - this.f13761a.getPaddingBottom();
        }

        public int q(View view) {
            this.f13761a.getTransformedBoundingBox(view, true, this.f13763c);
            return this.f13763c.bottom;
        }

        public int r(View view) {
            this.f13761a.getTransformedBoundingBox(view, true, this.f13763c);
            return this.f13763c.top;
        }

        public void s(View view, int i10) {
            view.offsetTopAndBottom(i10);
        }

        public void t(int i10) {
            this.f13761a.offsetChildrenVertical(i10);
        }
    }

    private y(RecyclerView.LayoutManager layoutManager) {
        this.f13762b = Integer.MIN_VALUE;
        this.f13763c = new Rect();
        this.f13761a = layoutManager;
    }

    /* synthetic */ y(RecyclerView.LayoutManager layoutManager, a aVar) {
        this(layoutManager);
    }

    public static y a(RecyclerView.LayoutManager layoutManager) {
        return new a(layoutManager);
    }

    public static y b(RecyclerView.LayoutManager layoutManager, int i10) {
        if (i10 == 0) {
            return a(layoutManager);
        }
        if (i10 == 1) {
            return c(layoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static y c(RecyclerView.LayoutManager layoutManager) {
        return new b(layoutManager);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public RecyclerView.LayoutManager k() {
        return this.f13761a;
    }

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public abstract int o();

    public int p() {
        if (Integer.MIN_VALUE == this.f13762b) {
            return 0;
        }
        return o() - this.f13762b;
    }

    public abstract int q(View view);

    public abstract int r(View view);

    public abstract void s(View view, int i10);

    public abstract void t(int i10);

    public void u() {
        this.f13762b = o();
    }
}
