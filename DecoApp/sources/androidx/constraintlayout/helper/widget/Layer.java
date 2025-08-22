package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;

public class Layer extends ConstraintHelper {
    private static final String B = "Layer";
    private boolean A;

    /* renamed from: j  reason: collision with root package name */
    private float f6823j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    private float f6824k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    private float f6825l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    ConstraintLayout f6826m;

    /* renamed from: n  reason: collision with root package name */
    private float f6827n = 1.0f;

    /* renamed from: o  reason: collision with root package name */
    private float f6828o = 1.0f;

    /* renamed from: p  reason: collision with root package name */
    protected float f6829p = Float.NaN;

    /* renamed from: q  reason: collision with root package name */
    protected float f6830q = Float.NaN;

    /* renamed from: r  reason: collision with root package name */
    protected float f6831r = Float.NaN;

    /* renamed from: s  reason: collision with root package name */
    protected float f6832s = Float.NaN;

    /* renamed from: t  reason: collision with root package name */
    protected float f6833t = Float.NaN;

    /* renamed from: u  reason: collision with root package name */
    protected float f6834u = Float.NaN;

    /* renamed from: v  reason: collision with root package name */
    boolean f6835v = true;

    /* renamed from: w  reason: collision with root package name */
    View[] f6836w = null;

    /* renamed from: x  reason: collision with root package name */
    private float f6837x = 0.0f;

    /* renamed from: y  reason: collision with root package name */
    private float f6838y = 0.0f;

    /* renamed from: z  reason: collision with root package name */
    private boolean f6839z;

    public Layer(Context context) {
        super(context);
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Layer(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    private void K() {
        int i10;
        if (this.f6826m != null && (i10 = this.f7543b) != 0) {
            View[] viewArr = this.f6836w;
            if (viewArr == null || viewArr.length != i10) {
                this.f6836w = new View[i10];
            }
            for (int i11 = 0; i11 < this.f7543b; i11++) {
                this.f6836w[i11] = this.f6826m.p(this.f7542a[i11]);
            }
        }
    }

    private void L() {
        if (this.f6826m != null) {
            if (this.f6836w == null) {
                K();
            }
            J();
            double radians = Float.isNaN(this.f6825l) ? 0.0d : Math.toRadians((double) this.f6825l);
            float sin = (float) Math.sin(radians);
            float cos = (float) Math.cos(radians);
            float f10 = this.f6827n;
            float f11 = f10 * cos;
            float f12 = this.f6828o;
            float f13 = (-f12) * sin;
            float f14 = f10 * sin;
            float f15 = f12 * cos;
            for (int i10 = 0; i10 < this.f7543b; i10++) {
                View view = this.f6836w[i10];
                float left = ((float) ((view.getLeft() + view.getRight()) / 2)) - this.f6829p;
                float top = ((float) ((view.getTop() + view.getBottom()) / 2)) - this.f6830q;
                view.setTranslationX((((f11 * left) + (f13 * top)) - left) + this.f6837x);
                view.setTranslationY((((left * f14) + (f15 * top)) - top) + this.f6838y);
                view.setScaleY(this.f6828o);
                view.setScaleX(this.f6827n);
                if (!Float.isNaN(this.f6825l)) {
                    view.setRotation(this.f6825l);
                }
            }
        }
    }

    public void D(ConstraintLayout constraintLayout) {
        K();
        this.f6829p = Float.NaN;
        this.f6830q = Float.NaN;
        ConstraintWidget b10 = ((ConstraintLayout.b) getLayoutParams()).b();
        b10.c2(0);
        b10.y1(0);
        J();
        layout(((int) this.f6833t) - getPaddingLeft(), ((int) this.f6834u) - getPaddingTop(), ((int) this.f6831r) + getPaddingRight(), ((int) this.f6832s) + getPaddingBottom());
        L();
    }

    public void F(ConstraintLayout constraintLayout) {
        this.f6826m = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f || !Float.isNaN(this.f6825l)) {
            this.f6825l = rotation;
        }
    }

    /* access modifiers changed from: protected */
    public void J() {
        if (this.f6826m != null) {
            if (!this.f6835v && !Float.isNaN(this.f6829p) && !Float.isNaN(this.f6830q)) {
                return;
            }
            if (Float.isNaN(this.f6823j) || Float.isNaN(this.f6824k)) {
                View[] w10 = w(this.f6826m);
                int left = w10[0].getLeft();
                int top = w10[0].getTop();
                int right = w10[0].getRight();
                int bottom = w10[0].getBottom();
                for (int i10 = 0; i10 < this.f7543b; i10++) {
                    View view = w10[i10];
                    left = Math.min(left, view.getLeft());
                    top = Math.min(top, view.getTop());
                    right = Math.max(right, view.getRight());
                    bottom = Math.max(bottom, view.getBottom());
                }
                this.f6831r = (float) right;
                this.f6832s = (float) bottom;
                this.f6833t = (float) left;
                this.f6834u = (float) top;
                this.f6829p = Float.isNaN(this.f6823j) ? (float) ((left + right) / 2) : this.f6823j;
                this.f6830q = Float.isNaN(this.f6824k) ? (float) ((top + bottom) / 2) : this.f6824k;
                return;
            }
            this.f6830q = this.f6824k;
            this.f6829p = this.f6823j;
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6826m = (ConstraintLayout) getParent();
        if (this.f6839z || this.A) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i10 = 0; i10 < this.f7543b; i10++) {
                View p10 = this.f6826m.p(this.f7542a[i10]);
                if (p10 != null) {
                    if (this.f6839z) {
                        p10.setVisibility(visibility);
                    }
                    if (this.A && elevation > 0.0f) {
                        p10.setTranslationZ(p10.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void r(ConstraintLayout constraintLayout) {
        q(constraintLayout);
    }

    public void setElevation(float f10) {
        super.setElevation(f10);
        p();
    }

    public void setPivotX(float f10) {
        this.f6823j = f10;
        L();
    }

    public void setPivotY(float f10) {
        this.f6824k = f10;
        L();
    }

    public void setRotation(float f10) {
        this.f6825l = f10;
        L();
    }

    public void setScaleX(float f10) {
        this.f6827n = f10;
        L();
    }

    public void setScaleY(float f10) {
        this.f6828o = f10;
        L();
    }

    public void setTranslationX(float f10) {
        this.f6837x = f10;
        L();
    }

    public void setTranslationY(float f10) {
        this.f6838y = f10;
        L();
    }

    public void setVisibility(int i10) {
        super.setVisibility(i10);
        p();
    }

    /* access modifiers changed from: protected */
    public void y(AttributeSet attributeSet) {
        super.y(attributeSet);
        this.f7546e = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.ConstraintLayout_Layout_android_visibility) {
                    this.f6839z = true;
                } else if (index == e.m.ConstraintLayout_Layout_android_elevation) {
                    this.A = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }
}
