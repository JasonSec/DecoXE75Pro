package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import sb.c;
import sb.d;

public class PagerTabStrip extends PagerTitleStrip {
    private static final String I = "PagerTabStrip";
    private static final int J = 3;
    private static final int K = 6;
    private static final int L = 16;
    private static final int M = 32;
    private static final int P = 64;
    private static final int Q = 1;
    private static final int S = 32;
    private int A;
    private boolean B;
    private boolean C;
    private int D;
    private boolean E;
    private float F;
    private float G;
    private int H;

    /* renamed from: s  reason: collision with root package name */
    private int f15000s;

    /* renamed from: t  reason: collision with root package name */
    private int f15001t;

    /* renamed from: u  reason: collision with root package name */
    private int f15002u;

    /* renamed from: v  reason: collision with root package name */
    private int f15003v;

    /* renamed from: w  reason: collision with root package name */
    private int f15004w;

    /* renamed from: x  reason: collision with root package name */
    private int f15005x;

    /* renamed from: y  reason: collision with root package name */
    private final Paint f15006y;

    /* renamed from: z  reason: collision with root package name */
    private final Rect f15007z;

    class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private c f15009b;

        a() {
        }

        public void onClick(View view) {
            if (this.f15009b == null) {
                this.f15009b = new c();
            }
            if (!this.f15009b.b(d.b("androidx/viewpager/widget/PagerTabStrip$1", "onClick", new Object[]{view}))) {
                ViewPager viewPager = PagerTabStrip.this.f15016a;
                viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
            }
        }
    }

    class b implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private c f15011b;

        b() {
        }

        public void onClick(View view) {
            if (this.f15011b == null) {
                this.f15011b = new c();
            }
            if (!this.f15011b.b(d.b("androidx/viewpager/widget/PagerTabStrip$2", "onClick", new Object[]{view}))) {
                ViewPager viewPager = PagerTabStrip.this.f15016a;
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
            }
        }
    }

    public PagerTabStrip(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public PagerTabStrip(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f15006y = paint;
        this.f15007z = new Rect();
        this.A = 255;
        this.B = false;
        this.C = false;
        int i10 = this.f15029n;
        this.f15000s = i10;
        paint.setColor(i10);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f15001t = (int) ((3.0f * f10) + 0.5f);
        this.f15002u = (int) ((6.0f * f10) + 0.5f);
        this.f15003v = (int) (64.0f * f10);
        this.f15005x = (int) ((16.0f * f10) + 0.5f);
        this.D = (int) ((1.0f * f10) + 0.5f);
        this.f15004w = (int) ((f10 * 32.0f) + 0.5f);
        this.H = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f15017b.setFocusable(true);
        this.f15017b.setOnClickListener(new a());
        this.f15019d.setFocusable(true);
        this.f15019d.setOnClickListener(new b());
        if (getBackground() == null) {
            this.B = true;
        }
    }

    /* access modifiers changed from: package-private */
    public void c(int i10, float f10, boolean z10) {
        Rect rect = this.f15007z;
        int height = getHeight();
        int left = this.f15018c.getLeft() - this.f15005x;
        int right = this.f15018c.getRight() + this.f15005x;
        int i11 = height - this.f15001t;
        rect.set(left, i11, right, height);
        super.c(i10, f10, z10);
        this.A = (int) (Math.abs(f10 - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f15018c.getLeft() - this.f15005x, i11, this.f15018c.getRight() + this.f15005x, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.B;
    }

    /* access modifiers changed from: package-private */
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f15004w);
    }

    @ColorInt
    public int getTabIndicatorColor() {
        return this.f15000s;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f15018c.getLeft() - this.f15005x;
        int right = this.f15018c.getRight() + this.f15005x;
        this.f15006y.setColor((this.A << 24) | (this.f15000s & 16777215));
        float f10 = (float) height;
        canvas.drawRect((float) left, (float) (height - this.f15001t), (float) right, f10, this.f15006y);
        if (this.B) {
            this.f15006y.setColor((this.f15000s & 16777215) | -16777216);
            canvas.drawRect((float) getPaddingLeft(), (float) (height - this.D), (float) (getWidth() - getPaddingRight()), f10, this.f15006y);
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewPager viewPager;
        int currentItem;
        int action = motionEvent.getAction();
        if (action != 0 && this.E) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (action == 0) {
            this.F = x10;
            this.G = y10;
            this.E = false;
        } else if (action == 1) {
            if (x10 < ((float) (this.f15018c.getLeft() - this.f15005x))) {
                viewPager = this.f15016a;
                currentItem = viewPager.getCurrentItem() - 1;
            } else if (x10 > ((float) (this.f15018c.getRight() + this.f15005x))) {
                viewPager = this.f15016a;
                currentItem = viewPager.getCurrentItem() + 1;
            }
            viewPager.setCurrentItem(currentItem);
        } else if (action == 2 && (Math.abs(x10 - this.F) > ((float) this.H) || Math.abs(y10 - this.G) > ((float) this.H))) {
            this.E = true;
        }
        return true;
    }

    public void setBackgroundColor(@ColorInt int i10) {
        super.setBackgroundColor(i10);
        if (!this.C) {
            this.B = (i10 & -16777216) == 0;
        }
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (!this.C) {
            this.B = drawable == null;
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        if (!this.C) {
            this.B = i10 == 0;
        }
    }

    public void setDrawFullUnderline(boolean z10) {
        this.B = z10;
        this.C = true;
        invalidate();
    }

    public void setPadding(int i10, int i11, int i12, int i13) {
        int i14 = this.f15002u;
        if (i13 < i14) {
            i13 = i14;
        }
        super.setPadding(i10, i11, i12, i13);
    }

    public void setTabIndicatorColor(@ColorInt int i10) {
        this.f15000s = i10;
        this.f15006y.setColor(i10);
        invalidate();
    }

    public void setTabIndicatorColorResource(@ColorRes int i10) {
        setTabIndicatorColor(ContextCompat.getColor(getContext(), i10));
    }

    public void setTextSpacing(int i10) {
        int i11 = this.f15003v;
        if (i10 < i11) {
            i10 = i11;
        }
        super.setTextSpacing(i10);
    }
}
