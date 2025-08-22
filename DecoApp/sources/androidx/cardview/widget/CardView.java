package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import r.a;

public class CardView extends FrameLayout {

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f5374h = {16842801};

    /* renamed from: i  reason: collision with root package name */
    private static final e f5375i;

    /* renamed from: a  reason: collision with root package name */
    private boolean f5376a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5377b;

    /* renamed from: c  reason: collision with root package name */
    int f5378c;

    /* renamed from: d  reason: collision with root package name */
    int f5379d;

    /* renamed from: e  reason: collision with root package name */
    final Rect f5380e;

    /* renamed from: f  reason: collision with root package name */
    final Rect f5381f;

    /* renamed from: g  reason: collision with root package name */
    private final d f5382g;

    class a implements d {

        /* renamed from: a  reason: collision with root package name */
        private Drawable f5383a;

        a() {
        }

        public void a(int i10, int i11, int i12, int i13) {
            CardView.this.f5381f.set(i10, i11, i12, i13);
            CardView cardView = CardView.this;
            Rect rect = cardView.f5380e;
            CardView.super.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
        }

        public void b(Drawable drawable) {
            this.f5383a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        public boolean c() {
            return CardView.this.getUseCompatPadding();
        }

        public Drawable d() {
            return this.f5383a;
        }

        public void e(int i10, int i11) {
            CardView cardView = CardView.this;
            if (i10 > cardView.f5378c) {
                CardView.super.setMinimumWidth(i10);
            }
            CardView cardView2 = CardView.this;
            if (i11 > cardView2.f5379d) {
                CardView.super.setMinimumHeight(i11);
            }
        }

        public boolean f() {
            return CardView.this.getPreventCornerOverlap();
        }

        public View g() {
            return CardView.this;
        }
    }

    static {
        b bVar = new b();
        f5375i = bVar;
        bVar.a();
    }

    public CardView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.C0180a.cardViewStyle);
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources;
        int i11;
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.f5380e = rect;
        this.f5381f = new Rect();
        a aVar = new a();
        this.f5382g = aVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.e.CardView, i10, a.d.CardView);
        int i12 = a.e.CardView_cardBackgroundColor;
        if (obtainStyledAttributes.hasValue(i12)) {
            valueOf = obtainStyledAttributes.getColorStateList(i12);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f5374h);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                resources = getResources();
                i11 = a.b.cardview_light_background;
            } else {
                resources = getResources();
                i11 = a.b.cardview_dark_background;
            }
            valueOf = ColorStateList.valueOf(resources.getColor(i11));
        }
        ColorStateList colorStateList = valueOf;
        float dimension = obtainStyledAttributes.getDimension(a.e.CardView_cardCornerRadius, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(a.e.CardView_cardElevation, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(a.e.CardView_cardMaxElevation, 0.0f);
        this.f5376a = obtainStyledAttributes.getBoolean(a.e.CardView_cardUseCompatPadding, false);
        this.f5377b = obtainStyledAttributes.getBoolean(a.e.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(a.e.CardView_contentPadding, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(a.e.CardView_contentPaddingLeft, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(a.e.CardView_contentPaddingTop, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(a.e.CardView_contentPaddingRight, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(a.e.CardView_contentPaddingBottom, dimensionPixelSize);
        float f10 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f5378c = obtainStyledAttributes.getDimensionPixelSize(a.e.CardView_android_minWidth, 0);
        this.f5379d = obtainStyledAttributes.getDimensionPixelSize(a.e.CardView_android_minHeight, 0);
        obtainStyledAttributes.recycle();
        f5375i.i(aVar, context, colorStateList, dimension, dimension2, f10);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return f5375i.f(this.f5382g);
    }

    public float getCardElevation() {
        return f5375i.j(this.f5382g);
    }

    @Px
    public int getContentPaddingBottom() {
        return this.f5380e.bottom;
    }

    @Px
    public int getContentPaddingLeft() {
        return this.f5380e.left;
    }

    @Px
    public int getContentPaddingRight() {
        return this.f5380e.right;
    }

    @Px
    public int getContentPaddingTop() {
        return this.f5380e.top;
    }

    public float getMaxCardElevation() {
        return f5375i.e(this.f5382g);
    }

    public boolean getPreventCornerOverlap() {
        return this.f5377b;
    }

    public float getRadius() {
        return f5375i.c(this.f5382g);
    }

    public boolean getUseCompatPadding() {
        return this.f5376a;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        e eVar = f5375i;
        if (!(eVar instanceof b)) {
            int mode = View.MeasureSpec.getMode(i10);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i10 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil((double) eVar.m(this.f5382g)), View.MeasureSpec.getSize(i10)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i11);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil((double) eVar.g(this.f5382g)), View.MeasureSpec.getSize(i11)), mode2);
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(@ColorInt int i10) {
        f5375i.n(this.f5382g, ColorStateList.valueOf(i10));
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        f5375i.n(this.f5382g, colorStateList);
    }

    public void setCardElevation(float f10) {
        f5375i.d(this.f5382g, f10);
    }

    public void setContentPadding(@Px int i10, @Px int i11, @Px int i12, @Px int i13) {
        this.f5380e.set(i10, i11, i12, i13);
        f5375i.l(this.f5382g);
    }

    public void setMaxCardElevation(float f10) {
        f5375i.o(this.f5382g, f10);
    }

    public void setMinimumHeight(int i10) {
        this.f5379d = i10;
        super.setMinimumHeight(i10);
    }

    public void setMinimumWidth(int i10) {
        this.f5378c = i10;
        super.setMinimumWidth(i10);
    }

    public void setPadding(int i10, int i11, int i12, int i13) {
    }

    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }

    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.f5377b) {
            this.f5377b = z10;
            f5375i.h(this.f5382g);
        }
    }

    public void setRadius(float f10) {
        f5375i.b(this.f5382g, f10);
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f5376a != z10) {
            this.f5376a = z10;
            f5375i.k(this.f5382g);
        }
    }
}
