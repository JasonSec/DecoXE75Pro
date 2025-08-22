package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.Locale;

@ViewPager.DecorView
public class PagerTitleStrip extends ViewGroup {

    /* renamed from: o  reason: collision with root package name */
    private static final int[] f15012o = {16842804, 16842901, 16842904, 16842927};

    /* renamed from: p  reason: collision with root package name */
    private static final int[] f15013p = {16843660};

    /* renamed from: q  reason: collision with root package name */
    private static final float f15014q = 0.6f;

    /* renamed from: r  reason: collision with root package name */
    private static final int f15015r = 16;

    /* renamed from: a  reason: collision with root package name */
    ViewPager f15016a;

    /* renamed from: b  reason: collision with root package name */
    TextView f15017b;

    /* renamed from: c  reason: collision with root package name */
    TextView f15018c;

    /* renamed from: d  reason: collision with root package name */
    TextView f15019d;

    /* renamed from: e  reason: collision with root package name */
    private int f15020e;

    /* renamed from: f  reason: collision with root package name */
    float f15021f;

    /* renamed from: g  reason: collision with root package name */
    private int f15022g;

    /* renamed from: h  reason: collision with root package name */
    private int f15023h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f15024i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f15025j;

    /* renamed from: k  reason: collision with root package name */
    private final a f15026k;

    /* renamed from: l  reason: collision with root package name */
    private WeakReference<a> f15027l;

    /* renamed from: m  reason: collision with root package name */
    private int f15028m;

    /* renamed from: n  reason: collision with root package name */
    int f15029n;

    private class a extends DataSetObserver implements ViewPager.i, ViewPager.h {

        /* renamed from: a  reason: collision with root package name */
        private int f15030a;

        a() {
        }

        public void a(int i10) {
            if (this.f15030a == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.b(pagerTitleStrip.f15016a.getCurrentItem(), PagerTitleStrip.this.f15016a.getAdapter());
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                float f10 = pagerTitleStrip2.f15021f;
                if (f10 < 0.0f) {
                    f10 = 0.0f;
                }
                pagerTitleStrip2.c(pagerTitleStrip2.f15016a.getCurrentItem(), f10, true);
            }
        }

        public void b(int i10, float f10, int i11) {
            if (f10 > 0.5f) {
                i10++;
            }
            PagerTitleStrip.this.c(i10, f10, false);
        }

        public void c(int i10) {
            this.f15030a = i10;
        }

        public void d(ViewPager viewPager, a aVar, a aVar2) {
            PagerTitleStrip.this.a(aVar, aVar2);
        }

        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.b(pagerTitleStrip.f15016a.getCurrentItem(), PagerTitleStrip.this.f15016a.getAdapter());
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            float f10 = pagerTitleStrip2.f15021f;
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            pagerTitleStrip2.c(pagerTitleStrip2.f15016a.getCurrentItem(), f10, true);
        }
    }

    private static class b extends SingleLineTransformationMethod {

        /* renamed from: a  reason: collision with root package name */
        private Locale f15032a;

        b(Context context) {
            this.f15032a = context.getResources().getConfiguration().locale;
        }

        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f15032a);
            }
            return null;
        }
    }

    public PagerTitleStrip(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public PagerTitleStrip(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15020e = -1;
        this.f15021f = -1.0f;
        this.f15026k = new a();
        TextView textView = new TextView(context);
        this.f15017b = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f15018c = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f15019d = textView3;
        addView(textView3);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f15012o);
        boolean z10 = false;
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            TextViewCompat.E(this.f15017b, resourceId);
            TextViewCompat.E(this.f15018c, resourceId);
            TextViewCompat.E(this.f15019d, resourceId);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            setTextSize(0, (float) dimensionPixelSize);
        }
        if (obtainStyledAttributes.hasValue(2)) {
            int color = obtainStyledAttributes.getColor(2, 0);
            this.f15017b.setTextColor(color);
            this.f15018c.setTextColor(color);
            this.f15019d.setTextColor(color);
        }
        this.f15023h = obtainStyledAttributes.getInteger(3, 80);
        obtainStyledAttributes.recycle();
        this.f15029n = this.f15018c.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        this.f15017b.setEllipsize(TextUtils.TruncateAt.END);
        this.f15018c.setEllipsize(TextUtils.TruncateAt.END);
        this.f15019d.setEllipsize(TextUtils.TruncateAt.END);
        if (resourceId != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f15013p);
            z10 = obtainStyledAttributes2.getBoolean(0, false);
            obtainStyledAttributes2.recycle();
        }
        TextView textView4 = this.f15017b;
        if (z10) {
            setSingleLineAllCaps(textView4);
            setSingleLineAllCaps(this.f15018c);
            setSingleLineAllCaps(this.f15019d);
        } else {
            textView4.setSingleLine();
            this.f15018c.setSingleLine();
            this.f15019d.setSingleLine();
        }
        this.f15022g = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new b(textView.getContext()));
    }

    /* access modifiers changed from: package-private */
    public void a(a aVar, a aVar2) {
        if (aVar != null) {
            aVar.u(this.f15026k);
            this.f15027l = null;
        }
        if (aVar2 != null) {
            aVar2.m(this.f15026k);
            this.f15027l = new WeakReference<>(aVar2);
        }
        ViewPager viewPager = this.f15016a;
        if (viewPager != null) {
            this.f15020e = -1;
            this.f15021f = -1.0f;
            b(viewPager.getCurrentItem(), aVar2);
            requestLayout();
        }
    }

    /* access modifiers changed from: package-private */
    public void b(int i10, a aVar) {
        int e10 = aVar != null ? aVar.e() : 0;
        this.f15024i = true;
        CharSequence charSequence = null;
        this.f15017b.setText((i10 < 1 || aVar == null) ? null : aVar.g(i10 - 1));
        this.f15018c.setText((aVar == null || i10 >= e10) ? null : aVar.g(i10));
        int i11 = i10 + 1;
        if (i11 < e10 && aVar != null) {
            charSequence = aVar.g(i11);
        }
        this.f15019d.setText(charSequence);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((float) ((getWidth() - getPaddingLeft()) - getPaddingRight())) * 0.8f)), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.f15017b.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f15018c.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f15019d.measure(makeMeasureSpec, makeMeasureSpec2);
        this.f15020e = i10;
        if (!this.f15025j) {
            c(i10, this.f15021f, false);
        }
        this.f15024i = false;
    }

    /* access modifiers changed from: package-private */
    public void c(int i10, float f10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = i10;
        float f11 = f10;
        if (i15 != this.f15020e) {
            b(i15, this.f15016a.getAdapter());
        } else if (!z10 && f11 == this.f15021f) {
            return;
        }
        this.f15025j = true;
        int measuredWidth = this.f15017b.getMeasuredWidth();
        int measuredWidth2 = this.f15018c.getMeasuredWidth();
        int measuredWidth3 = this.f15019d.getMeasuredWidth();
        int i16 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i17 = paddingRight + i16;
        int i18 = (width - (paddingLeft + i16)) - i17;
        float f12 = 0.5f + f11;
        if (f12 > 1.0f) {
            f12 -= 1.0f;
        }
        int i19 = ((width - i17) - ((int) (((float) i18) * f12))) - i16;
        int i20 = measuredWidth2 + i19;
        int baseline = this.f15017b.getBaseline();
        int baseline2 = this.f15018c.getBaseline();
        int baseline3 = this.f15019d.getBaseline();
        int max = Math.max(Math.max(baseline, baseline2), baseline3);
        int i21 = max - baseline;
        int i22 = max - baseline2;
        int i23 = max - baseline3;
        int i24 = measuredWidth3;
        int max2 = Math.max(Math.max(this.f15017b.getMeasuredHeight() + i21, this.f15018c.getMeasuredHeight() + i22), this.f15019d.getMeasuredHeight() + i23);
        int i25 = this.f15023h & 112;
        if (i25 == 16) {
            i14 = (((height - paddingTop) - paddingBottom) - max2) / 2;
        } else if (i25 != 80) {
            i13 = i21 + paddingTop;
            i11 = i22 + paddingTop;
            i12 = paddingTop + i23;
            TextView textView = this.f15018c;
            textView.layout(i19, i11, i20, textView.getMeasuredHeight() + i11);
            int min = Math.min(paddingLeft, (i19 - this.f15022g) - measuredWidth);
            TextView textView2 = this.f15017b;
            textView2.layout(min, i13, measuredWidth + min, textView2.getMeasuredHeight() + i13);
            int max3 = Math.max((width - paddingRight) - i24, i20 + this.f15022g);
            TextView textView3 = this.f15019d;
            textView3.layout(max3, i12, max3 + i24, textView3.getMeasuredHeight() + i12);
            this.f15021f = f10;
            this.f15025j = false;
        } else {
            i14 = (height - paddingBottom) - max2;
        }
        i13 = i21 + i14;
        i11 = i22 + i14;
        i12 = i14 + i23;
        TextView textView4 = this.f15018c;
        textView4.layout(i19, i11, i20, textView4.getMeasuredHeight() + i11);
        int min2 = Math.min(paddingLeft, (i19 - this.f15022g) - measuredWidth);
        TextView textView22 = this.f15017b;
        textView22.layout(min2, i13, measuredWidth + min2, textView22.getMeasuredHeight() + i13);
        int max32 = Math.max((width - paddingRight) - i24, i20 + this.f15022g);
        TextView textView32 = this.f15019d;
        textView32.layout(max32, i12, max32 + i24, textView32.getMeasuredHeight() + i12);
        this.f15021f = f10;
        this.f15025j = false;
    }

    /* access modifiers changed from: package-private */
    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f15022g;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof ViewPager) {
            ViewPager viewPager = (ViewPager) parent;
            a adapter = viewPager.getAdapter();
            viewPager.U(this.f15026k);
            viewPager.b(this.f15026k);
            this.f15016a = viewPager;
            WeakReference<a> weakReference = this.f15027l;
            a(weakReference != null ? weakReference.get() : null, adapter);
            return;
        }
        throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f15016a;
        if (viewPager != null) {
            a(viewPager.getAdapter(), (a) null);
            this.f15016a.U((ViewPager.i) null);
            this.f15016a.N(this.f15026k);
            this.f15016a = null;
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f15016a != null) {
            float f10 = this.f15021f;
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            c(this.f15020e, f10, true);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12;
        if (View.MeasureSpec.getMode(i10) == 1073741824) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingTop, -2);
            int size = View.MeasureSpec.getSize(i10);
            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, (int) (((float) size) * 0.2f), -2);
            this.f15017b.measure(childMeasureSpec2, childMeasureSpec);
            this.f15018c.measure(childMeasureSpec2, childMeasureSpec);
            this.f15019d.measure(childMeasureSpec2, childMeasureSpec);
            if (View.MeasureSpec.getMode(i11) == 1073741824) {
                i12 = View.MeasureSpec.getSize(i11);
            } else {
                i12 = Math.max(getMinHeight(), this.f15018c.getMeasuredHeight() + paddingTop);
            }
            setMeasuredDimension(size, View.resolveSizeAndState(i12, i11, this.f15018c.getMeasuredState() << 16));
            return;
        }
        throw new IllegalStateException("Must measure with an exact width");
    }

    public void requestLayout() {
        if (!this.f15024i) {
            super.requestLayout();
        }
    }

    public void setGravity(int i10) {
        this.f15023h = i10;
        requestLayout();
    }

    public void setNonPrimaryAlpha(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        int i10 = ((int) (f10 * 255.0f)) & 255;
        this.f15028m = i10;
        int i11 = (i10 << 24) | (this.f15029n & 16777215);
        this.f15017b.setTextColor(i11);
        this.f15019d.setTextColor(i11);
    }

    public void setTextColor(@ColorInt int i10) {
        this.f15029n = i10;
        this.f15018c.setTextColor(i10);
        int i11 = (this.f15028m << 24) | (this.f15029n & 16777215);
        this.f15017b.setTextColor(i11);
        this.f15019d.setTextColor(i11);
    }

    public void setTextSize(int i10, float f10) {
        this.f15017b.setTextSize(i10, f10);
        this.f15018c.setTextSize(i10, f10);
        this.f15019d.setTextSize(i10, f10);
    }

    public void setTextSpacing(int i10) {
        this.f15022g = i10;
        requestLayout();
    }
}
