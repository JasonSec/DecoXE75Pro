package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.transition.d0;

@SuppressLint({"ViewConstructor"})
class t extends ViewGroup implements q {

    /* renamed from: a  reason: collision with root package name */
    ViewGroup f14756a;

    /* renamed from: b  reason: collision with root package name */
    View f14757b;

    /* renamed from: c  reason: collision with root package name */
    final View f14758c;

    /* renamed from: d  reason: collision with root package name */
    int f14759d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Matrix f14760e;

    /* renamed from: f  reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f14761f = new a();

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        public boolean onPreDraw() {
            View view;
            ViewCompat.n1(t.this);
            t tVar = t.this;
            ViewGroup viewGroup = tVar.f14756a;
            if (viewGroup == null || (view = tVar.f14757b) == null) {
                return true;
            }
            viewGroup.endViewTransition(view);
            ViewCompat.n1(t.this.f14756a);
            t tVar2 = t.this;
            tVar2.f14756a = null;
            tVar2.f14757b = null;
            return true;
        }
    }

    t(View view) {
        super(view.getContext());
        this.f14758c = view;
        setWillNotDraw(false);
        setClipChildren(false);
        setLayerType(2, (Paint) null);
    }

    static t b(View view, ViewGroup viewGroup, Matrix matrix) {
        int i10;
        r rVar;
        if (view.getParent() instanceof ViewGroup) {
            r b10 = r.b(viewGroup);
            t e10 = e(view);
            if (e10 == null || (rVar = (r) e10.getParent()) == b10) {
                i10 = 0;
            } else {
                i10 = e10.f14759d;
                rVar.removeView(e10);
                e10 = null;
            }
            if (e10 == null) {
                if (matrix == null) {
                    matrix = new Matrix();
                    c(view, viewGroup, matrix);
                }
                e10 = new t(view);
                e10.h(matrix);
                if (b10 == null) {
                    b10 = new r(viewGroup);
                } else {
                    b10.g();
                }
                d(viewGroup, b10);
                d(viewGroup, e10);
                b10.a(e10);
                e10.f14759d = i10;
            } else if (matrix != null) {
                e10.h(matrix);
            }
            e10.f14759d++;
            return e10;
        }
        throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
    }

    static void c(View view, ViewGroup viewGroup, Matrix matrix) {
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        matrix.reset();
        c1.j(viewGroup2, matrix);
        matrix.preTranslate((float) (-viewGroup2.getScrollX()), (float) (-viewGroup2.getScrollY()));
        c1.k(viewGroup, matrix);
    }

    static void d(View view, View view2) {
        c1.g(view2, view2.getLeft(), view2.getTop(), view2.getLeft() + view.getWidth(), view2.getTop() + view.getHeight());
    }

    static t e(View view) {
        return (t) view.getTag(d0.g.ghost_view);
    }

    static void f(View view) {
        t e10 = e(view);
        if (e10 != null) {
            int i10 = e10.f14759d - 1;
            e10.f14759d = i10;
            if (i10 <= 0) {
                ((r) e10.getParent()).removeView(e10);
            }
        }
    }

    static void g(@NonNull View view, @Nullable t tVar) {
        view.setTag(d0.g.ghost_view, tVar);
    }

    public void a(ViewGroup viewGroup, View view) {
        this.f14756a = viewGroup;
        this.f14757b = view;
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull Matrix matrix) {
        this.f14760e = matrix;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        g(this.f14758c, this);
        this.f14758c.getViewTreeObserver().addOnPreDrawListener(this.f14761f);
        c1.i(this.f14758c, 4);
        if (this.f14758c.getParent() != null) {
            ((View) this.f14758c.getParent()).invalidate();
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        this.f14758c.getViewTreeObserver().removeOnPreDrawListener(this.f14761f);
        c1.i(this.f14758c, 0);
        g(this.f14758c, (t) null);
        if (this.f14758c.getParent() != null) {
            ((View) this.f14758c.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        f.a(canvas, true);
        canvas.setMatrix(this.f14760e);
        c1.i(this.f14758c, 0);
        this.f14758c.invalidate();
        c1.i(this.f14758c, 4);
        drawChild(canvas, this.f14758c, getDrawingTime());
        f.a(canvas, false);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (e(this.f14758c) == this) {
            c1.i(this.f14758c, i10 == 0 ? 4 : 0);
        }
    }
}
