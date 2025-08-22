package com.tplink.libtpinappmessaging.view.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.libtpinappmessaging.accessibility.IACAccessibilityUtilsKt;
import com.tplink.libtpinappmessaging.view.banner.adapter.b;
import com.tplink.libtpinappmessaging.view.banner.config.IndicatorConfig;
import com.tplink.libtpinappmessaging.view.banner.indicator.BaseIndicator;
import com.tplink.libtpinappmessaging.view.banner.utils.BannerLifecycleObserverAdapter;
import com.tplink.libtpinappmessaging.view.banner.utils.ScrollSpeedManger;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.d1;
import yc.b;

public class Banner<T, BA extends com.tplink.libtpinappmessaging.view.banner.adapter.b> extends FrameLayout implements com.tplink.libtpinappmessaging.view.banner.utils.a, BaseIndicator.a {
    private static final String I = "Banner";
    public static final int J = -1;
    public static final int K = 0;
    public static final int L = 1;
    private int A;
    private float B;
    private float C;
    private boolean D;
    private boolean E;
    private Paint F;
    private Paint G;
    private final RecyclerView.i H;

    /* renamed from: a  reason: collision with root package name */
    private ViewPager2 f55799a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public b f55800b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public gd.c f55801c;

    /* renamed from: d  reason: collision with root package name */
    private BA f55802d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public com.tplink.libtpinappmessaging.view.banner.indicator.a f55803e;

    /* renamed from: f  reason: collision with root package name */
    private CompositePageTransformer f55804f;

    /* renamed from: g  reason: collision with root package name */
    private Banner<T, BA>.defpackage.c f55805g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f55806h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f55807i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public long f55808j;

    /* renamed from: k  reason: collision with root package name */
    private int f55809k;

    /* renamed from: l  reason: collision with root package name */
    private int f55810l;

    /* renamed from: m  reason: collision with root package name */
    private float f55811m;

    /* renamed from: n  reason: collision with root package name */
    private int f55812n;

    /* renamed from: o  reason: collision with root package name */
    private int f55813o;

    /* renamed from: p  reason: collision with root package name */
    private int f55814p;

    /* renamed from: q  reason: collision with root package name */
    private int f55815q;

    /* renamed from: r  reason: collision with root package name */
    private int f55816r;

    /* renamed from: s  reason: collision with root package name */
    private int f55817s;

    /* renamed from: t  reason: collision with root package name */
    private int f55818t;

    /* renamed from: u  reason: collision with root package name */
    private int f55819u;

    /* renamed from: v  reason: collision with root package name */
    private int f55820v;

    /* renamed from: w  reason: collision with root package name */
    private int f55821w;

    /* renamed from: x  reason: collision with root package name */
    private int f55822x;

    /* renamed from: y  reason: collision with root package name */
    private int f55823y;

    /* renamed from: z  reason: collision with root package name */
    private int f55824z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Orientation {
    }

    class a extends RecyclerView.i {
        a() {
        }

        public void onChanged() {
            if (Banner.this.getItemCount() <= 1) {
                Banner.this.x0();
            } else {
                Banner.this.w0();
            }
            Banner.this.d0();
        }
    }

    static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<Banner> f55826a;

        b(Banner banner) {
            this.f55826a = new WeakReference<>(banner);
        }

        public void run() {
            int itemCount;
            Banner banner = this.f55826a.get();
            if (banner != null && banner.f55807i && (itemCount = banner.getItemCount()) != 0) {
                banner.S((banner.getCurrentItem() + 1) % itemCount);
                banner.postDelayed(banner.f55800b, banner.f55808j);
            }
        }
    }

    class c extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        private int f55827a = -1;

        /* renamed from: b  reason: collision with root package name */
        private boolean f55828b;

        c() {
        }

        public void onPageScrollStateChanged(int i10) {
            if (i10 == 1 || i10 == 2) {
                this.f55828b = true;
            } else if (i10 == 0) {
                this.f55828b = false;
                if (this.f55827a != -1 && Banner.this.f55806h) {
                    int i11 = this.f55827a;
                    if (i11 == 0) {
                        Banner banner = Banner.this;
                        banner.T(banner.getRealCount(), false);
                    } else if (i11 == Banner.this.getItemCount() - 1) {
                        Banner.this.T(1, false);
                    }
                }
            }
            if (Banner.this.f55801c != null) {
                Banner.this.f55801c.c(i10);
            }
            if (Banner.this.f55803e != null) {
                Banner.this.f55803e.c(i10);
            }
        }

        public void onPageScrolled(int i10, float f10, int i11) {
            int b10 = com.tplink.libtpinappmessaging.view.banner.utils.b.b(Banner.this.C(), i10, Banner.this.getRealCount());
            if (Banner.this.f55801c != null) {
                Banner.this.f55801c.b(b10, f10, i11);
            }
            if (Banner.this.f55803e != null) {
                Banner.this.f55803e.b(b10, f10, i11);
            }
        }

        public void onPageSelected(int i10) {
            if (this.f55828b) {
                this.f55827a = i10;
                int b10 = com.tplink.libtpinappmessaging.view.banner.utils.b.b(Banner.this.C(), i10, Banner.this.getRealCount());
                if (Banner.this.f55801c != null) {
                    Banner.this.f55801c.a(b10);
                }
                if (Banner.this.f55803e != null) {
                    Banner.this.f55803e.a(b10);
                }
            }
        }
    }

    public Banner(Context context) {
        this(context, (AttributeSet) null);
    }

    public Banner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Banner(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f55806h = true;
        this.f55807i = true;
        this.f55808j = 3000;
        this.f55809k = 600;
        this.f55810l = 1;
        this.f55811m = 0.0f;
        this.f55812n = ed.a.f66056g;
        this.f55813o = ed.a.f66057h;
        this.f55814p = ed.a.f66054e;
        this.f55815q = ed.a.f66055f;
        this.f55816r = 1;
        this.f55823y = ed.a.f66060k;
        this.f55824z = ed.a.f66061l;
        this.E = true;
        this.H = new a();
        x(context);
        A(context, attributeSet);
    }

    private void A(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.p.Banner);
            this.f55811m = (float) obtainStyledAttributes.getDimensionPixelSize(b.p.Banner_banner_radius, 0);
            this.f55808j = (long) obtainStyledAttributes.getInt(b.p.Banner_banner_loop_time, 3000);
            this.f55807i = obtainStyledAttributes.getBoolean(b.p.Banner_banner_auto_loop, true);
            this.f55806h = obtainStyledAttributes.getBoolean(b.p.Banner_banner_infinite_loop, true);
            this.f55812n = obtainStyledAttributes.getDimensionPixelSize(b.p.Banner_banner_indicator_normal_width, ed.a.f66056g);
            this.f55813o = obtainStyledAttributes.getDimensionPixelSize(b.p.Banner_banner_indicator_selected_width, ed.a.f66057h);
            this.f55814p = obtainStyledAttributes.getColor(b.p.Banner_banner_indicator_normal_color, ed.a.f66054e);
            this.f55815q = obtainStyledAttributes.getColor(b.p.Banner_banner_indicator_selected_color, ed.a.f66055f);
            this.f55816r = obtainStyledAttributes.getInt(b.p.Banner_banner_indicator_gravity, 1);
            this.f55817s = obtainStyledAttributes.getDimensionPixelSize(b.p.Banner_banner_indicator_space, 0);
            this.f55818t = obtainStyledAttributes.getDimensionPixelSize(b.p.Banner_banner_indicator_margin, 0);
            this.f55819u = obtainStyledAttributes.getDimensionPixelSize(b.p.Banner_banner_indicator_marginLeft, 0);
            this.f55820v = obtainStyledAttributes.getDimensionPixelSize(b.p.Banner_banner_indicator_marginTop, 0);
            this.f55821w = obtainStyledAttributes.getDimensionPixelSize(b.p.Banner_banner_indicator_marginRight, 0);
            this.f55822x = obtainStyledAttributes.getDimensionPixelSize(b.p.Banner_banner_indicator_marginBottom, 0);
            this.f55823y = obtainStyledAttributes.getDimensionPixelSize(b.p.Banner_banner_indicator_height, ed.a.f66060k);
            this.f55824z = obtainStyledAttributes.getDimensionPixelSize(b.p.Banner_banner_indicator_radius, ed.a.f66061l);
            o0(obtainStyledAttributes.getInt(b.p.Banner_banner_orientation, 0));
            k0();
            obtainStyledAttributes.recycle();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 D() {
        H();
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 E() {
        w();
        return null;
    }

    private void H() {
        String str;
        int currentItem = getCurrentItem();
        int realCount = getRealCount();
        if (realCount >= currentItem && realCount >= 1) {
            if (currentItem > 1) {
                int i10 = currentItem - 1;
                getViewPager2().setCurrentItem(i10, true);
                str = getContext().getString(b.n.iac_banner_ada_current_page, new Object[]{Integer.valueOf(i10), Integer.valueOf(realCount)});
            } else {
                getViewPager2().setCurrentItem(realCount, false);
                getIndicator().a(realCount - 1);
                str = getContext().getString(b.n.iac_banner_ada_current_page, new Object[]{Integer.valueOf(realCount), Integer.valueOf(realCount)});
            }
            announceForAccessibility(str);
        }
    }

    private void k0() {
        if (!C()) {
            B(false);
        }
        s0(C() ? 1 : 0);
    }

    private void q0(int i10, int i11) {
        RecyclerView recyclerView = (RecyclerView) getViewPager2().getChildAt(0);
        if (getViewPager2().getOrientation() == 1) {
            recyclerView.setPadding(0, i10, 0, i11);
        } else {
            recyclerView.setPadding(i10, 0, i11, 0);
        }
        recyclerView.setClipToPadding(false);
    }

    private void s(Canvas canvas) {
        int height = getHeight();
        Path path = new Path();
        float f10 = (float) height;
        path.moveTo(0.0f, f10 - this.f55811m);
        path.lineTo(0.0f, f10);
        path.lineTo(this.f55811m, f10);
        float f11 = this.f55811m;
        path.arcTo(new RectF(0.0f, f10 - (f11 * 2.0f), f11 * 2.0f, f10), 90.0f, 90.0f);
        path.close();
        canvas.drawPath(path, this.F);
    }

    private void setRecyclerViewPadding(int i10) {
        q0(i10, i10);
    }

    private void t(Canvas canvas) {
        int height = getHeight();
        int width = getWidth();
        Path path = new Path();
        float f10 = (float) width;
        float f11 = (float) height;
        path.moveTo(f10 - this.f55811m, f11);
        path.lineTo(f10, f11);
        path.lineTo(f10, f11 - this.f55811m);
        float f12 = this.f55811m;
        path.arcTo(new RectF(f10 - (f12 * 2.0f), f11 - (f12 * 2.0f), f10, f11), 0.0f, 90.0f);
        path.close();
        canvas.drawPath(path, this.F);
    }

    private void u(Canvas canvas) {
        Path path = new Path();
        path.moveTo(0.0f, this.f55811m);
        path.lineTo(0.0f, 0.0f);
        path.lineTo(this.f55811m, 0.0f);
        float f10 = this.f55811m;
        path.arcTo(new RectF(0.0f, 0.0f, f10 * 2.0f, f10 * 2.0f), -90.0f, -90.0f);
        path.close();
        canvas.drawPath(path, this.F);
    }

    private void u0() {
        this.f55799a.setImportantForAccessibility(2);
    }

    private void v(Canvas canvas) {
        int width = getWidth();
        Path path = new Path();
        float f10 = (float) width;
        path.moveTo(f10 - this.f55811m, 0.0f);
        path.lineTo(f10, 0.0f);
        path.lineTo(f10, this.f55811m);
        float f11 = this.f55811m;
        path.arcTo(new RectF(f10 - (f11 * 2.0f), 0.0f, f10, f11 * 2.0f), 0.0f, -90.0f);
        path.close();
        canvas.drawPath(path, this.F);
    }

    private void w() {
        String str;
        int currentItem = getCurrentItem();
        int realCount = getRealCount();
        if (realCount >= currentItem && realCount >= 1) {
            if (currentItem < realCount) {
                int i10 = currentItem + 1;
                getViewPager2().setCurrentItem(i10, true);
                str = getContext().getString(b.n.iac_banner_ada_current_page, new Object[]{Integer.valueOf(i10), Integer.valueOf(realCount)});
            } else {
                getViewPager2().setCurrentItem(1, false);
                getIndicator().a(0);
                str = getContext().getString(b.n.iac_banner_ada_current_page, new Object[]{1, Integer.valueOf(realCount)});
            }
            announceForAccessibility(str);
        }
    }

    private void x(Context context) {
        this.A = ViewConfiguration.get(context).getScaledTouchSlop() / 2;
        this.f55804f = new CompositePageTransformer();
        this.f55805g = new c();
        this.f55800b = new b(this);
        ViewPager2 viewPager2 = new ViewPager2(context);
        this.f55799a = viewPager2;
        viewPager2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f55799a.setOffscreenPageLimit(1);
        this.f55799a.registerOnPageChangeCallback(this.f55805g);
        this.f55799a.setPageTransformer(this.f55804f);
        ScrollSpeedManger.m(this);
        addView(this.f55799a);
        Paint paint = new Paint();
        this.F = paint;
        paint.setColor(-1);
        this.F.setAntiAlias(true);
        this.F.setStyle(Paint.Style.FILL);
        this.F.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint paint2 = new Paint();
        this.G = paint2;
        paint2.setXfermode((Xfermode) null);
        u0();
    }

    private void y() {
        if (this.f55803e != null && getAdapter() != null) {
            if (this.f55803e.getIndicatorConfig().l()) {
                F();
                addView(this.f55803e.getIndicatorView());
            }
            z();
            d0();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void z() {
        /*
            r5 = this;
            int r0 = r5.f55818t
            if (r0 == 0) goto L_0x000d
            com.tplink.libtpinappmessaging.view.banner.config.IndicatorConfig$a r1 = new com.tplink.libtpinappmessaging.view.banner.config.IndicatorConfig$a
            r1.<init>(r0)
        L_0x0009:
            r5.Z(r1)
            goto L_0x0029
        L_0x000d:
            int r0 = r5.f55819u
            if (r0 != 0) goto L_0x001d
            int r1 = r5.f55820v
            if (r1 != 0) goto L_0x001d
            int r1 = r5.f55821w
            if (r1 != 0) goto L_0x001d
            int r1 = r5.f55822x
            if (r1 == 0) goto L_0x0029
        L_0x001d:
            com.tplink.libtpinappmessaging.view.banner.config.IndicatorConfig$a r1 = new com.tplink.libtpinappmessaging.view.banner.config.IndicatorConfig$a
            int r2 = r5.f55820v
            int r3 = r5.f55821w
            int r4 = r5.f55822x
            r1.<init>(r0, r2, r3, r4)
            goto L_0x0009
        L_0x0029:
            int r0 = r5.f55817s
            if (r0 <= 0) goto L_0x0030
            r5.i0(r0)
        L_0x0030:
            int r0 = r5.f55816r
            r1 = 1
            if (r0 == r1) goto L_0x0038
            r5.X(r0)
        L_0x0038:
            int r0 = r5.f55812n
            if (r0 <= 0) goto L_0x003f
            r5.c0(r0)
        L_0x003f:
            int r0 = r5.f55813o
            if (r0 <= 0) goto L_0x0046
            r5.h0(r0)
        L_0x0046:
            int r0 = r5.f55823y
            if (r0 <= 0) goto L_0x004d
            r5.Y(r0)
        L_0x004d:
            int r0 = r5.f55824z
            if (r0 <= 0) goto L_0x0054
            r5.e0(r0)
        L_0x0054:
            int r0 = r5.f55814p
            r5.a0(r0)
            int r0 = r5.f55815q
            r5.f0(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.view.banner.Banner.z():void");
    }

    public Banner B(boolean z10) {
        this.f55807i = z10;
        return this;
    }

    public boolean C() {
        return this.f55806h;
    }

    public Banner F() {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f55803e;
        if (aVar != null) {
            removeView(aVar.getIndicatorView());
        }
        return this;
    }

    public Banner G(ViewPager2.PageTransformer pageTransformer) {
        this.f55804f.removeTransformer(pageTransformer);
        return this;
    }

    public Banner I(BA ba2) {
        if (ba2 != null) {
            this.f55802d = ba2;
            if (!C()) {
                this.f55802d.l(0);
            }
            this.f55802d.registerAdapterDataObserver(this.H);
            this.f55799a.setAdapter(ba2);
            T(this.f55810l, false);
            y();
            return this;
        }
        throw new NullPointerException(getContext().getString(b.n.banner_adapter_null_error));
    }

    public Banner J(BA ba2, boolean z10) {
        this.f55806h = z10;
        k0();
        I(ba2);
        return this;
    }

    public Banner M(int i10, int i11) {
        return N(i10, i11, 0.85f);
    }

    public Banner N(int i10, int i11, float f10) {
        return P(i10, i10, i11, f10);
    }

    public Banner O(int i10, int i11, int i12) {
        return P(i10, i11, i12, 0.85f);
    }

    public Banner P(int i10, int i11, int i12, float f10) {
        if (i12 > 0) {
            q(new MarginPageTransformer((int) com.tplink.libtpinappmessaging.view.banner.utils.b.a((float) i12)));
        }
        if (f10 < 1.0f && f10 > 0.0f) {
            q(new hd.b(f10));
        }
        int i13 = 0;
        int a10 = i10 > 0 ? (int) com.tplink.libtpinappmessaging.view.banner.utils.b.a((float) (i10 + i12)) : 0;
        if (i11 > 0) {
            i13 = (int) com.tplink.libtpinappmessaging.view.banner.utils.b.a((float) (i11 + i12));
        }
        q0(a10, i13);
        return this;
    }

    public Banner Q(float f10) {
        this.f55811m = f10;
        return this;
    }

    @RequiresApi(api = 21)
    public Banner R(float f10) {
        com.tplink.libtpinappmessaging.view.banner.utils.b.d(this, f10);
        return this;
    }

    public Banner S(int i10) {
        return T(i10, true);
    }

    public Banner T(int i10, boolean z10) {
        getViewPager2().setCurrentItem(i10, z10);
        return this;
    }

    public Banner U(List<T> list) {
        if (getAdapter() != null) {
            getAdapter().k(list);
            getAdapter().notifyDataSetChanged();
            T(this.f55810l, false);
            d0();
            w0();
        }
        return this;
    }

    public Banner V(com.tplink.libtpinappmessaging.view.banner.indicator.a aVar) {
        return W(aVar, true);
    }

    public Banner W(com.tplink.libtpinappmessaging.view.banner.indicator.a aVar, boolean z10) {
        F();
        aVar.getIndicatorConfig().m(z10);
        this.f55803e = aVar;
        y();
        return this;
    }

    public Banner X(int i10) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f55803e;
        if (aVar != null && aVar.getIndicatorConfig().l()) {
            this.f55803e.getIndicatorConfig().o(i10);
            this.f55803e.getIndicatorView().postInvalidate();
        }
        return this;
    }

    public Banner<T, BA> Y(int i10) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f55803e;
        if (aVar != null) {
            aVar.getIndicatorConfig().p(i10);
        }
        return this;
    }

    public Banner Z(IndicatorConfig.a aVar) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar2 = this.f55803e;
        if (aVar2 != null && aVar2.getIndicatorConfig().l()) {
            this.f55803e.getIndicatorConfig().s(aVar);
            this.f55803e.getIndicatorView().requestLayout();
        }
        return this;
    }

    public Banner a0(@ColorInt int i10) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f55803e;
        if (aVar != null) {
            aVar.getIndicatorConfig().t(i10);
        }
        return this;
    }

    public void b(@NonNull View view) {
        if (getRealCount() <= 1) {
            view.setImportantForAccessibility(2);
        } else {
            IACAccessibilityUtilsKt.d(view).s().c(new a(this)).j(new b(this));
        }
    }

    public Banner b0(@ColorRes int i10) {
        a0(ContextCompat.getColor(getContext(), i10));
        return this;
    }

    public void c() {
        B(!IACAccessibilityUtilsKt.i(getContext()));
    }

    public Banner c0(int i10) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f55803e;
        if (aVar != null) {
            aVar.getIndicatorConfig().u(i10);
        }
        return this;
    }

    public Banner d0() {
        if (this.f55803e != null) {
            this.f55803e.d(getRealCount(), com.tplink.libtpinappmessaging.view.banner.utils.b.b(C(), getCurrentItem(), getRealCount()));
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        if (this.f55811m > 0.0f) {
            canvas.saveLayer(new RectF(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight()), this.G, 31);
            super.dispatchDraw(canvas);
            u(canvas);
            v(canvas);
            s(canvas);
            t(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!getViewPager2().isUserInputEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3 || actionMasked == 4) {
            w0();
        } else if (actionMasked == 0) {
            x0();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public Banner<T, BA> e0(int i10) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f55803e;
        if (aVar != null) {
            aVar.getIndicatorConfig().v(i10);
        }
        return this;
    }

    public Banner f0(@ColorInt int i10) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f55803e;
        if (aVar != null) {
            aVar.getIndicatorConfig().w(i10);
        }
        return this;
    }

    public Banner g0(@ColorRes int i10) {
        f0(ContextCompat.getColor(getContext(), i10));
        return this;
    }

    public BA getAdapter() {
        if (this.f55802d == null) {
            Log.e(I, getContext().getString(b.n.banner_adapter_use_error));
        }
        return this.f55802d;
    }

    public int getCurrentItem() {
        return getViewPager2().getCurrentItem();
    }

    public com.tplink.libtpinappmessaging.view.banner.indicator.a getIndicator() {
        if (this.f55803e == null) {
            Log.e(I, getContext().getString(b.n.indicator_null_error));
        }
        return this.f55803e;
    }

    public IndicatorConfig getIndicatorConfig() {
        if (getIndicator() != null) {
            return getIndicator().getIndicatorConfig();
        }
        return null;
    }

    public int getItemCount() {
        if (getAdapter() == null) {
            return 0;
        }
        return getAdapter().getItemCount();
    }

    public int getRealCount() {
        return getAdapter().g();
    }

    public int getScrollTime() {
        return this.f55809k;
    }

    public ViewPager2 getViewPager2() {
        return this.f55799a;
    }

    public Banner h0(int i10) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f55803e;
        if (aVar != null) {
            aVar.getIndicatorConfig().x(i10);
        }
        return this;
    }

    public Banner i0(int i10) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f55803e;
        if (aVar != null) {
            aVar.getIndicatorConfig().r(i10);
        }
        return this;
    }

    public Banner j0(int i10, int i11) {
        com.tplink.libtpinappmessaging.view.banner.indicator.a aVar = this.f55803e;
        if (aVar != null) {
            aVar.getIndicatorConfig().u(i10);
            this.f55803e.getIndicatorConfig().x(i11);
        }
        return this;
    }

    public Banner l0(boolean z10) {
        this.E = z10;
        return this;
    }

    public Banner m(x xVar) {
        if (xVar != null) {
            xVar.getLifecycle().a(new BannerLifecycleObserverAdapter(xVar, this));
        }
        return this;
    }

    public Banner m0(long j10) {
        this.f55808j = j10;
        return this;
    }

    public Banner n(RecyclerView.l lVar) {
        getViewPager2().addItemDecoration(lVar);
        return this;
    }

    public Banner n0(gd.b bVar) {
        if (getAdapter() != null) {
            getAdapter().m(bVar);
        }
        return this;
    }

    public Banner o(RecyclerView.l lVar, int i10) {
        getViewPager2().addItemDecoration(lVar, i10);
        return this;
    }

    public Banner o0(int i10) {
        getViewPager2().setOrientation(i10);
        return this;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        w0();
    }

    public void onDestroy(x xVar) {
        r();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001e, code lost:
        if (r0 != 3) goto L_0x007e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.viewpager2.widget.ViewPager2 r0 = r5.getViewPager2()
            boolean r0 = r0.isUserInputEnabled()
            if (r0 == 0) goto L_0x0083
            boolean r0 = r5.E
            if (r0 != 0) goto L_0x0010
            goto L_0x0083
        L_0x0010:
            int r0 = r6.getAction()
            r1 = 1
            if (r0 == 0) goto L_0x006b
            r2 = 0
            if (r0 == r1) goto L_0x0063
            r3 = 2
            if (r0 == r3) goto L_0x0021
            r1 = 3
            if (r0 == r1) goto L_0x0063
            goto L_0x007e
        L_0x0021:
            float r0 = r6.getX()
            float r3 = r6.getY()
            float r4 = r5.B
            float r0 = r0 - r4
            float r0 = java.lang.Math.abs(r0)
            float r4 = r5.C
            float r3 = r3 - r4
            float r3 = java.lang.Math.abs(r3)
            androidx.viewpager2.widget.ViewPager2 r4 = r5.getViewPager2()
            int r4 = r4.getOrientation()
            if (r4 != 0) goto L_0x004d
            int r4 = r5.A
            float r4 = (float) r4
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x0059
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x0059
            goto L_0x005a
        L_0x004d:
            int r4 = r5.A
            float r4 = (float) r4
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x0059
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r1 = r2
        L_0x005a:
            r5.D = r1
            android.view.ViewParent r0 = r5.getParent()
            boolean r1 = r5.D
            goto L_0x007b
        L_0x0063:
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L_0x007e
        L_0x006b:
            float r0 = r6.getX()
            r5.B = r0
            float r0 = r6.getY()
            r5.C = r0
            android.view.ViewParent r0 = r5.getParent()
        L_0x007b:
            r0.requestDisallowInterceptTouchEvent(r1)
        L_0x007e:
            boolean r6 = super.onInterceptTouchEvent(r6)
            return r6
        L_0x0083:
            boolean r6 = super.onInterceptTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.view.banner.Banner.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public void onStart(x xVar) {
        w0();
    }

    public void onStop(x xVar) {
        x0();
    }

    public Banner p(gd.c cVar) {
        this.f55801c = cVar;
        return this;
    }

    public Banner p0(@Nullable ViewPager2.PageTransformer pageTransformer) {
        getViewPager2().setPageTransformer(pageTransformer);
        return this;
    }

    public Banner q(@Nullable ViewPager2.PageTransformer pageTransformer) {
        this.f55804f.addTransformer(pageTransformer);
        return this;
    }

    public void r() {
        if (!(getViewPager2() == null || this.f55805g == null)) {
            getViewPager2().unregisterOnPageChangeCallback(this.f55805g);
            this.f55805g = null;
        }
        x0();
    }

    public Banner r0(int i10) {
        this.f55809k = i10;
        return this;
    }

    public Banner s0(int i10) {
        this.f55810l = i10;
        return this;
    }

    public Banner t0(int i10) {
        this.A = i10;
        return this;
    }

    public Banner v0(boolean z10) {
        getViewPager2().setUserInputEnabled(z10);
        return this;
    }

    public Banner w0() {
        if (this.f55807i) {
            x0();
            postDelayed(this.f55800b, this.f55808j);
        }
        return this;
    }

    public Banner x0() {
        if (this.f55807i) {
            removeCallbacks(this.f55800b);
        }
        return this;
    }
}
