package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import com.scwang.smart.refresh.header.material.CircleImageView;
import com.scwang.smart.refresh.header.material.MaterialProgressDrawable;
import com.scwang.smart.refresh.header.material.b;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.b;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import z3.d;
import z3.e;
import z3.f;

public class MaterialHeader extends SimpleComponent implements d {

    /* renamed from: o  reason: collision with root package name */
    public static final int f27815o = 0;

    /* renamed from: p  reason: collision with root package name */
    public static final int f27816p = 1;

    /* renamed from: q  reason: collision with root package name */
    protected static final int f27817q = -328966;

    /* renamed from: r  reason: collision with root package name */
    protected static final float f27818r = 0.8f;
    @VisibleForTesting

    /* renamed from: s  reason: collision with root package name */
    protected static final int f27819s = 40;
    @VisibleForTesting

    /* renamed from: t  reason: collision with root package name */
    protected static final int f27820t = 56;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f27821d;

    /* renamed from: e  reason: collision with root package name */
    protected int f27822e;

    /* renamed from: f  reason: collision with root package name */
    protected ImageView f27823f;

    /* renamed from: g  reason: collision with root package name */
    protected MaterialProgressDrawable f27824g;

    /* renamed from: h  reason: collision with root package name */
    protected int f27825h;

    /* renamed from: i  reason: collision with root package name */
    protected int f27826i;

    /* renamed from: j  reason: collision with root package name */
    protected Path f27827j;

    /* renamed from: k  reason: collision with root package name */
    protected Paint f27828k;

    /* renamed from: l  reason: collision with root package name */
    protected RefreshState f27829l;

    /* renamed from: m  reason: collision with root package name */
    protected boolean f27830m;

    /* renamed from: n  reason: collision with root package name */
    protected boolean f27831n;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f27832a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.scwang.smart.refresh.layout.constant.RefreshState[] r0 = com.scwang.smart.refresh.layout.constant.RefreshState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f27832a = r0
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.None     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f27832a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.ReleaseToRefresh     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f27832a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.Refreshing     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f27832a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.PullDownToRefresh     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.header.MaterialHeader.a.<clinit>():void");
        }
    }

    public MaterialHeader(Context context) {
        this(context, (AttributeSet) null);
    }

    public MaterialHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f27830m = false;
        this.f27831n = true;
        this.f28039b = b.f28033h;
        setMinimumHeight(com.scwang.smart.refresh.layout.util.a.c(100.0f));
        MaterialProgressDrawable materialProgressDrawable = new MaterialProgressDrawable(this);
        this.f27824g = materialProgressDrawable;
        materialProgressDrawable.h(-16737844, -48060, -10053376, -5609780, -30720);
        CircleImageView circleImageView = new CircleImageView(context, f27817q);
        this.f27823f = circleImageView;
        circleImageView.setImageDrawable(this.f27824g);
        this.f27823f.setAlpha(0.0f);
        addView(this.f27823f);
        this.f27822e = (int) (getResources().getDisplayMetrics().density * 40.0f);
        this.f27827j = new Path();
        Paint paint = new Paint();
        this.f27828k = paint;
        paint.setAntiAlias(true);
        this.f27828k.setStyle(Paint.Style.FILL);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.C0283b.MaterialHeader);
        this.f27830m = obtainStyledAttributes.getBoolean(b.C0283b.MaterialHeader_srlShowBezierWave, this.f27830m);
        this.f27831n = obtainStyledAttributes.getBoolean(b.C0283b.MaterialHeader_srlScrollableWhenRefreshing, this.f27831n);
        this.f27828k.setColor(obtainStyledAttributes.getColor(b.C0283b.MaterialHeader_srlPrimaryColor, -15614977));
        int i10 = b.C0283b.MaterialHeader_srlShadowRadius;
        if (obtainStyledAttributes.hasValue(i10)) {
            int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(i10, 0);
            this.f27828k.setShadowLayer((float) dimensionPixelOffset, 0.0f, 0.0f, obtainStyledAttributes.getColor(b.C0283b.MaterialHeader_mhShadowColor, -16777216));
            setLayerType(1, (Paint) null);
        }
        this.f27830m = obtainStyledAttributes.getBoolean(b.C0283b.MaterialHeader_mhShowBezierWave, this.f27830m);
        this.f27831n = obtainStyledAttributes.getBoolean(b.C0283b.MaterialHeader_mhScrollableWhenRefreshing, this.f27831n);
        int i11 = b.C0283b.MaterialHeader_mhPrimaryColor;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.f27828k.setColor(obtainStyledAttributes.getColor(i11, -15614977));
        }
        int i12 = b.C0283b.MaterialHeader_mhShadowRadius;
        if (obtainStyledAttributes.hasValue(i12)) {
            int dimensionPixelOffset2 = obtainStyledAttributes.getDimensionPixelOffset(i12, 0);
            this.f27828k.setShadowLayer((float) dimensionPixelOffset2, 0.0f, 0.0f, obtainStyledAttributes.getColor(b.C0283b.MaterialHeader_mhShadowColor, -16777216));
            setLayerType(1, (Paint) null);
        }
        obtainStyledAttributes.recycle();
    }

    public MaterialHeader b(@ColorInt int... iArr) {
        this.f27824g.h(iArr);
        return this;
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        if (this.f27830m) {
            this.f27827j.reset();
            this.f27827j.lineTo(0.0f, (float) this.f27826i);
            this.f27827j.quadTo(((float) getMeasuredWidth()) / 2.0f, ((float) this.f27826i) + (((float) this.f27825h) * 1.9f), (float) getMeasuredWidth(), (float) this.f27826i);
            this.f27827j.lineTo((float) getMeasuredWidth(), 0.0f);
            canvas.drawPath(this.f27827j, this.f27828k);
        }
        super.dispatchDraw(canvas);
    }

    public void g(@NonNull f fVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.f27823f;
        this.f27829l = refreshState2;
        if (a.f27832a[refreshState2.ordinal()] == 4) {
            this.f27821d = false;
            imageView.setVisibility(0);
            imageView.setTranslationY(0.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
        }
    }

    public void h(@NonNull f fVar, int i10, int i11) {
        this.f27824g.start();
    }

    public MaterialHeader m(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = ContextCompat.getColor(context, iArr[i10]);
        }
        return b(iArr2);
    }

    public void o(@NonNull e eVar, int i10, int i11) {
        if (!this.f27830m) {
            eVar.i(this, false);
        }
        if (isInEditMode()) {
            int i12 = i10 / 2;
            this.f27826i = i12;
            this.f27825h = i12;
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        if (getChildCount() != 0) {
            ImageView imageView = this.f27823f;
            int measuredWidth = getMeasuredWidth();
            int measuredWidth2 = imageView.getMeasuredWidth();
            int measuredHeight = imageView.getMeasuredHeight();
            if (!isInEditMode() || (i14 = this.f27826i) <= 0) {
                int i15 = measuredWidth / 2;
                int i16 = measuredWidth2 / 2;
                imageView.layout(i15 - i16, -measuredHeight, i15 + i16, 0);
                return;
            }
            int i17 = i14 - (measuredHeight / 2);
            int i18 = measuredWidth / 2;
            int i19 = measuredWidth2 / 2;
            imageView.layout(i18 - i19, i17, i18 + i19, measuredHeight + i17);
            this.f27824g.n(true);
            this.f27824g.l(0.0f, 0.8f);
            this.f27824g.g(1.0f);
            imageView.setAlpha(1.0f);
            imageView.setVisibility(0);
        }
    }

    public void onMeasure(int i10, int i11) {
        super.setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
        this.f27823f.measure(View.MeasureSpec.makeMeasureSpec(this.f27822e, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f27822e, 1073741824));
    }

    public int p(@NonNull f fVar, boolean z10) {
        ImageView imageView = this.f27823f;
        this.f27824g.stop();
        imageView.animate().scaleX(0.0f).scaleY(0.0f);
        this.f27821d = true;
        return 0;
    }

    public void q(boolean z10, float f10, int i10, int i11, int i12) {
        RefreshState refreshState = this.f27829l;
        RefreshState refreshState2 = RefreshState.Refreshing;
        if (refreshState != refreshState2) {
            if (this.f27830m) {
                this.f27826i = Math.min(i10, i11);
                this.f27825h = Math.max(0, i10 - i11);
                postInvalidate();
            }
            if (z10 || (!this.f27824g.isRunning() && !this.f27821d)) {
                if (this.f27829l != refreshState2) {
                    float f11 = (float) i11;
                    float max = (((float) Math.max(((double) Math.min(1.0f, Math.abs((((float) i10) * 1.0f) / f11))) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                    double max2 = (double) (Math.max(0.0f, Math.min((float) (Math.abs(i10) - i11), f11 * 2.0f) / f11) / 4.0f);
                    this.f27824g.n(true);
                    this.f27824g.l(0.0f, Math.min(0.8f, max * 0.8f));
                    this.f27824g.g(Math.min(1.0f, max));
                    this.f27824g.i((((max * 0.4f) - 16.0f) + (((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f * 2.0f)) * 0.5f);
                }
                ImageView imageView = this.f27823f;
                float f12 = (float) i10;
                imageView.setTranslationY(Math.min(f12, (f12 / 2.0f) + (((float) this.f27822e) / 2.0f)));
                imageView.setAlpha(Math.min(1.0f, (f12 * 4.0f) / ((float) this.f27822e)));
            }
        }
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.f27828k.setColor(iArr[0]);
        }
    }

    public MaterialHeader t(@ColorInt int i10) {
        this.f27823f.setBackgroundColor(i10);
        return this;
    }

    public MaterialHeader u(@ColorRes int i10) {
        t(ContextCompat.getColor(getContext(), i10));
        return this;
    }

    public MaterialHeader v(boolean z10) {
        this.f27831n = z10;
        return this;
    }

    public MaterialHeader w(boolean z10) {
        this.f27830m = z10;
        return this;
    }

    public MaterialHeader x(int i10) {
        if (i10 != 0 && i10 != 1) {
            return this;
        }
        this.f27822e = (int) (getResources().getDisplayMetrics().density * (i10 == 0 ? 56.0f : 40.0f));
        this.f27823f.setImageDrawable((Drawable) null);
        this.f27824g.p(i10);
        this.f27823f.setImageDrawable(this.f27824g);
        return this;
    }
}
