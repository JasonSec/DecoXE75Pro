package com.tplink.design.card;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.constraintlayout.widget.ConstraintLayout;
import pb.b;

class ConstraintCardView extends ConstraintLayout {
    private static final int[] S = {16842801};
    private static final c W;
    private boolean I;
    private boolean J;
    int K;
    int L;
    final Rect M;
    final Rect P;
    private final b Q;

    class a implements b {

        /* renamed from: a  reason: collision with root package name */
        private Drawable f46189a;

        a() {
        }

        public void a(int i10, int i11, int i12, int i13) {
            ConstraintCardView.this.P.set(i10, i11, i12, i13);
            ConstraintCardView constraintCardView = ConstraintCardView.this;
            Rect rect = constraintCardView.M;
            ConstraintCardView.super.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
        }

        public void b(Drawable drawable) {
            this.f46189a = drawable;
            ConstraintCardView.this.setBackgroundDrawable(drawable);
        }

        public boolean c() {
            return ConstraintCardView.this.getUseCompatPadding();
        }

        public Drawable d() {
            return this.f46189a;
        }

        public void e(int i10, int i11) {
            ConstraintCardView constraintCardView = ConstraintCardView.this;
            if (i10 > constraintCardView.K) {
                ConstraintCardView.super.setMinimumWidth(i10);
            }
            ConstraintCardView constraintCardView2 = ConstraintCardView.this;
            if (i11 > constraintCardView2.L) {
                ConstraintCardView.super.setMinimumHeight(i11);
            }
        }

        public boolean f() {
            return ConstraintCardView.this.getPreventCornerOverlap();
        }

        @NonNull
        public View g() {
            return ConstraintCardView.this;
        }
    }

    static {
        a aVar = new a();
        W = aVar;
        aVar.a();
    }

    public ConstraintCardView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public ConstraintCardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, b.c.cardViewStyle);
    }

    public ConstraintCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        ColorStateList colorStateList;
        int i11;
        Resources resources;
        Rect rect = new Rect();
        this.M = rect;
        this.P = new Rect();
        a aVar = new a();
        this.Q = aVar;
        Context context2 = getContext();
        int[] iArr = b.q.ConstraintCardView;
        int i12 = b.p.CardView;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, i12);
        int i13 = b.q.CardView_cardBackgroundColor;
        if (obtainStyledAttributes.hasValue(i13)) {
            colorStateList = obtainStyledAttributes.getColorStateList(i13);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(S);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                resources = getResources();
                i11 = b.e.cardview_light_background;
            } else {
                resources = getResources();
                i11 = b.e.cardview_dark_background;
            }
            colorStateList = ColorStateList.valueOf(resources.getColor(i11));
        }
        float dimension = obtainStyledAttributes.getDimension(b.q.CardView_cardCornerRadius, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(b.q.CardView_cardElevation, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(b.q.CardView_cardMaxElevation, 0.0f);
        this.I = obtainStyledAttributes.getBoolean(b.q.CardView_cardUseCompatPadding, false);
        this.J = obtainStyledAttributes.getBoolean(b.q.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(b.q.CardView_contentPadding, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(b.q.CardView_contentPaddingLeft, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(b.q.CardView_contentPaddingTop, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(b.q.CardView_contentPaddingRight, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(b.q.CardView_contentPaddingBottom, dimensionPixelSize);
        float f10 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.K = obtainStyledAttributes.getDimensionPixelSize(b.q.CardView_android_minWidth, 0);
        this.L = obtainStyledAttributes.getDimensionPixelSize(b.q.CardView_android_minHeight, 0);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, b.q.ConstraintCardViewHelper, i10, i12);
        int i14 = b.q.ConstraintCardViewHelper_cardBackgroundColorHighContrast;
        ColorStateList colorStateList2 = obtainStyledAttributes3.hasValue(i14) ? obtainStyledAttributes3.getColorStateList(i14) : null;
        obtainStyledAttributes3.recycle();
        W.m(aVar, context2, colorStateList, colorStateList2, dimension, dimension2, f10);
    }

    public ColorStateList getCardBackgroundColor() {
        return W.f(this.Q);
    }

    public float getCardElevation() {
        return W.g(this.Q);
    }

    @Px
    public int getContentPaddingBottom() {
        return this.M.bottom;
    }

    @Px
    public int getContentPaddingLeft() {
        return this.M.left;
    }

    @Px
    public int getContentPaddingRight() {
        return this.M.right;
    }

    @Px
    public int getContentPaddingTop() {
        return this.M.top;
    }

    public float getMaxCardElevation() {
        return W.n(this.Q);
    }

    public boolean getPreventCornerOverlap() {
        return this.J;
    }

    public float getRadius() {
        return W.k(this.Q);
    }

    public boolean getUseCompatPadding() {
        return this.I;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        c cVar = W;
        if (!(cVar instanceof a)) {
            int mode = View.MeasureSpec.getMode(i10);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i10 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil((double) cVar.j(this.Q)), View.MeasureSpec.getSize(i10)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i11);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil((double) cVar.p(this.Q)), View.MeasureSpec.getSize(i11)), mode2);
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(@ColorInt int i10) {
        W.i(this.Q, ColorStateList.valueOf(i10));
    }

    public void setCardBackgroundColor(@ColorInt int i10, @ColorInt int i11) {
        W.h(this.Q, ColorStateList.valueOf(i10), ColorStateList.valueOf(i11));
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        W.i(this.Q, colorStateList);
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList, @Nullable ColorStateList colorStateList2) {
        W.h(this.Q, colorStateList, colorStateList2);
    }

    public void setCardElevation(float f10) {
        W.e(this.Q, f10);
    }

    public void setContentPadding(@Px int i10, @Px int i11, @Px int i12, @Px int i13) {
        this.M.set(i10, i11, i12, i13);
        W.o(this.Q);
    }

    public void setMaxCardElevation(float f10) {
        W.b(this.Q, f10);
    }

    public void setMinimumHeight(int i10) {
        this.L = i10;
        super.setMinimumHeight(i10);
    }

    public void setMinimumWidth(int i10) {
        this.K = i10;
        super.setMinimumWidth(i10);
    }

    public void setPadding(int i10, int i11, int i12, int i13) {
    }

    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }

    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.J) {
            this.J = z10;
            W.l(this.Q);
        }
    }

    public void setRadius(float f10) {
        W.c(this.Q, f10);
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.I != z10) {
            this.I = z10;
            W.d(this.Q);
        }
    }
}
