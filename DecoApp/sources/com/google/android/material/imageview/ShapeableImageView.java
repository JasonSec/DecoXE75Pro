package com.google.android.material.imageview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import com.google.android.material.shape.o;
import com.google.android.material.shape.r;
import v2.a;

public class ShapeableImageView extends AppCompatImageView implements r {

    /* renamed from: v  reason: collision with root package name */
    private static final int f23950v = a.n.Widget_MaterialComponents_ShapeableImageView;

    /* renamed from: w  reason: collision with root package name */
    private static final int f23951w = Integer.MIN_VALUE;

    /* renamed from: d  reason: collision with root package name */
    private final o f23952d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final RectF f23953e;

    /* renamed from: f  reason: collision with root package name */
    private final RectF f23954f;

    /* renamed from: g  reason: collision with root package name */
    private final Paint f23955g;

    /* renamed from: h  reason: collision with root package name */
    private final Paint f23956h;

    /* renamed from: i  reason: collision with root package name */
    private final Path f23957i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private ColorStateList f23958j;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    public MaterialShapeDrawable f23959k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public n f23960l;
    @Dimension

    /* renamed from: m  reason: collision with root package name */
    private float f23961m;

    /* renamed from: n  reason: collision with root package name */
    private Path f23962n;
    @Dimension

    /* renamed from: o  reason: collision with root package name */
    private int f23963o;
    @Dimension

    /* renamed from: p  reason: collision with root package name */
    private int f23964p;
    @Dimension

    /* renamed from: q  reason: collision with root package name */
    private int f23965q;
    @Dimension

    /* renamed from: r  reason: collision with root package name */
    private int f23966r;
    @Dimension

    /* renamed from: s  reason: collision with root package name */
    private int f23967s;
    @Dimension

    /* renamed from: t  reason: collision with root package name */
    private int f23968t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f23969u;

    @TargetApi(21)
    class a extends ViewOutlineProvider {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f23970a = new Rect();

        a() {
        }

        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f23960l != null) {
                if (ShapeableImageView.this.f23959k == null) {
                    MaterialShapeDrawable unused = ShapeableImageView.this.f23959k = new MaterialShapeDrawable(ShapeableImageView.this.f23960l);
                }
                ShapeableImageView.this.f23953e.round(this.f23970a);
                ShapeableImageView.this.f23959k.setBounds(this.f23970a);
                ShapeableImageView.this.f23959k.getOutline(outline);
            }
        }
    }

    public ShapeableImageView(Context context) {
        this(context, (AttributeSet) null, 0);
    }

    public ShapeableImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ShapeableImageView(android.content.Context r7, @androidx.annotation.Nullable android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r0 = f23950v
            android.content.Context r7 = d3.a.c(r7, r8, r9, r0)
            r6.<init>(r7, r8, r9)
            com.google.android.material.shape.o r7 = com.google.android.material.shape.o.k()
            r6.f23952d = r7
            android.graphics.Path r7 = new android.graphics.Path
            r7.<init>()
            r6.f23957i = r7
            r7 = 0
            r6.f23969u = r7
            android.content.Context r1 = r6.getContext()
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r6.f23956h = r2
            r3 = 1
            r2.setAntiAlias(r3)
            r4 = -1
            r2.setColor(r4)
            android.graphics.PorterDuffXfermode r4 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.DST_OUT
            r4.<init>(r5)
            r2.setXfermode(r4)
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r6.f23953e = r2
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r6.f23954f = r2
            android.graphics.Path r2 = new android.graphics.Path
            r2.<init>()
            r6.f23962n = r2
            int[] r2 = v2.a.o.ShapeableImageView
            android.content.res.TypedArray r2 = r1.obtainStyledAttributes(r8, r2, r9, r0)
            r4 = 2
            r5 = 0
            r6.setLayerType(r4, r5)
            int r4 = v2.a.o.ShapeableImageView_strokeColor
            android.content.res.ColorStateList r4 = com.google.android.material.resources.c.a(r1, r2, r4)
            r6.f23958j = r4
            int r4 = v2.a.o.ShapeableImageView_strokeWidth
            int r4 = r2.getDimensionPixelSize(r4, r7)
            float r4 = (float) r4
            r6.f23961m = r4
            int r4 = v2.a.o.ShapeableImageView_contentPadding
            int r7 = r2.getDimensionPixelSize(r4, r7)
            r6.f23963o = r7
            r6.f23964p = r7
            r6.f23965q = r7
            r6.f23966r = r7
            int r4 = v2.a.o.ShapeableImageView_contentPaddingLeft
            int r4 = r2.getDimensionPixelSize(r4, r7)
            r6.f23963o = r4
            int r4 = v2.a.o.ShapeableImageView_contentPaddingTop
            int r4 = r2.getDimensionPixelSize(r4, r7)
            r6.f23964p = r4
            int r4 = v2.a.o.ShapeableImageView_contentPaddingRight
            int r4 = r2.getDimensionPixelSize(r4, r7)
            r6.f23965q = r4
            int r4 = v2.a.o.ShapeableImageView_contentPaddingBottom
            int r7 = r2.getDimensionPixelSize(r4, r7)
            r6.f23966r = r7
            int r7 = v2.a.o.ShapeableImageView_contentPaddingStart
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = r2.getDimensionPixelSize(r7, r4)
            r6.f23967s = r7
            int r7 = v2.a.o.ShapeableImageView_contentPaddingEnd
            int r7 = r2.getDimensionPixelSize(r7, r4)
            r6.f23968t = r7
            r2.recycle()
            android.graphics.Paint r7 = new android.graphics.Paint
            r7.<init>()
            r6.f23955g = r7
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            r7.setStyle(r2)
            r7.setAntiAlias(r3)
            com.google.android.material.shape.n$b r7 = com.google.android.material.shape.n.e(r1, r8, r9, r0)
            com.google.android.material.shape.n r7 = r7.m()
            r6.f23960l = r7
            com.google.android.material.imageview.ShapeableImageView$a r7 = new com.google.android.material.imageview.ShapeableImageView$a
            r7.<init>()
            r6.setOutlineProvider(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.imageview.ShapeableImageView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void j(Canvas canvas) {
        if (this.f23958j != null) {
            this.f23955g.setStrokeWidth(this.f23961m);
            int colorForState = this.f23958j.getColorForState(getDrawableState(), this.f23958j.getDefaultColor());
            if (this.f23961m > 0.0f && colorForState != 0) {
                this.f23955g.setColor(colorForState);
                canvas.drawPath(this.f23957i, this.f23955g);
            }
        }
    }

    private boolean k() {
        return (this.f23967s == Integer.MIN_VALUE && this.f23968t == Integer.MIN_VALUE) ? false : true;
    }

    private boolean l() {
        return getLayoutDirection() == 1;
    }

    private void m(int i10, int i11) {
        this.f23953e.set((float) getPaddingLeft(), (float) getPaddingTop(), (float) (i10 - getPaddingRight()), (float) (i11 - getPaddingBottom()));
        this.f23952d.d(this.f23960l, 1.0f, this.f23953e, this.f23957i);
        this.f23962n.rewind();
        this.f23962n.addPath(this.f23957i);
        this.f23954f.set(0.0f, 0.0f, (float) i10, (float) i11);
        this.f23962n.addRect(this.f23954f, Path.Direction.CCW);
    }

    @Dimension
    public int getContentPaddingBottom() {
        return this.f23966r;
    }

    @Dimension
    public final int getContentPaddingEnd() {
        int i10 = this.f23968t;
        return i10 != Integer.MIN_VALUE ? i10 : l() ? this.f23963o : this.f23965q;
    }

    @Dimension
    public int getContentPaddingLeft() {
        int i10;
        int i11;
        if (k()) {
            if (l() && (i11 = this.f23968t) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!l() && (i10 = this.f23967s) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f23963o;
    }

    @Dimension
    public int getContentPaddingRight() {
        int i10;
        int i11;
        if (k()) {
            if (l() && (i11 = this.f23967s) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!l() && (i10 = this.f23968t) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f23965q;
    }

    @Dimension
    public final int getContentPaddingStart() {
        int i10 = this.f23967s;
        return i10 != Integer.MIN_VALUE ? i10 : l() ? this.f23965q : this.f23963o;
    }

    @Dimension
    public int getContentPaddingTop() {
        return this.f23964p;
    }

    @Dimension
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Dimension
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Dimension
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Dimension
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Dimension
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Dimension
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @NonNull
    public n getShapeAppearanceModel() {
        return this.f23960l;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        return this.f23958j;
    }

    @Dimension
    public float getStrokeWidth() {
        return this.f23961m;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f23962n, this.f23956h);
        j(canvas);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.f23969u && isLayoutDirectionResolved()) {
            this.f23969u = true;
            if (isPaddingRelative() || k()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        m(i10, i11);
    }

    public void setContentPadding(@Dimension int i10, @Dimension int i11, @Dimension int i12, @Dimension int i13) {
        this.f23967s = Integer.MIN_VALUE;
        this.f23968t = Integer.MIN_VALUE;
        super.setPadding((super.getPaddingLeft() - this.f23963o) + i10, (super.getPaddingTop() - this.f23964p) + i11, (super.getPaddingRight() - this.f23965q) + i12, (super.getPaddingBottom() - this.f23966r) + i13);
        this.f23963o = i10;
        this.f23964p = i11;
        this.f23965q = i12;
        this.f23966r = i13;
    }

    @RequiresApi(17)
    public void setContentPaddingRelative(@Dimension int i10, @Dimension int i11, @Dimension int i12, @Dimension int i13) {
        super.setPaddingRelative((super.getPaddingStart() - getContentPaddingStart()) + i10, (super.getPaddingTop() - this.f23964p) + i11, (super.getPaddingEnd() - getContentPaddingEnd()) + i12, (super.getPaddingBottom() - this.f23966r) + i13);
        this.f23963o = l() ? i12 : i10;
        this.f23964p = i11;
        if (!l()) {
            i10 = i12;
        }
        this.f23965q = i10;
        this.f23966r = i13;
    }

    public void setPadding(@Dimension int i10, @Dimension int i11, @Dimension int i12, @Dimension int i13) {
        super.setPadding(i10 + getContentPaddingLeft(), i11 + getContentPaddingTop(), i12 + getContentPaddingRight(), i13 + getContentPaddingBottom());
    }

    public void setPaddingRelative(@Dimension int i10, @Dimension int i11, @Dimension int i12, @Dimension int i13) {
        super.setPaddingRelative(i10 + getContentPaddingStart(), i11 + getContentPaddingTop(), i12 + getContentPaddingEnd(), i13 + getContentPaddingBottom());
    }

    public void setShapeAppearanceModel(@NonNull n nVar) {
        this.f23960l = nVar;
        MaterialShapeDrawable materialShapeDrawable = this.f23959k;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(nVar);
        }
        m(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        this.f23958j = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(@ColorRes int i10) {
        setStrokeColor(e.a.a(getContext(), i10));
    }

    public void setStrokeWidth(@Dimension float f10) {
        if (this.f23961m != f10) {
            this.f23961m = f10;
            invalidate();
        }
    }

    public void setStrokeWidthResource(@DimenRes int i10) {
        setStrokeWidth((float) getResources().getDimensionPixelSize(i10));
    }
}
