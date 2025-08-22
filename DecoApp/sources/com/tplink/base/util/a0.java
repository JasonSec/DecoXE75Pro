package com.tplink.base.util;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.lang.reflect.Method;

public class a0 {

    /* renamed from: h  reason: collision with root package name */
    public static final int f45318h = -1728053248;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static String f45319i;

    /* renamed from: a  reason: collision with root package name */
    private final b f45320a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f45321b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f45322c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f45323d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f45324e;

    /* renamed from: f  reason: collision with root package name */
    private View f45325f;

    /* renamed from: g  reason: collision with root package name */
    private View f45326g;

    public static class b {

        /* renamed from: j  reason: collision with root package name */
        private static final String f45327j = "status_bar_height";

        /* renamed from: k  reason: collision with root package name */
        private static final String f45328k = "navigation_bar_height";

        /* renamed from: l  reason: collision with root package name */
        private static final String f45329l = "navigation_bar_height_landscape";

        /* renamed from: m  reason: collision with root package name */
        private static final String f45330m = "navigation_bar_width";

        /* renamed from: n  reason: collision with root package name */
        private static final String f45331n = "config_showNavigationBar";

        /* renamed from: a  reason: collision with root package name */
        private final boolean f45332a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f45333b;

        /* renamed from: c  reason: collision with root package name */
        private final int f45334c;

        /* renamed from: d  reason: collision with root package name */
        private final int f45335d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f45336e;

        /* renamed from: f  reason: collision with root package name */
        private final int f45337f;

        /* renamed from: g  reason: collision with root package name */
        private final int f45338g;

        /* renamed from: h  reason: collision with root package name */
        private final boolean f45339h;

        /* renamed from: i  reason: collision with root package name */
        private final float f45340i;

        private b(Activity activity, boolean z10, boolean z11) {
            Resources resources = activity.getResources();
            boolean z12 = false;
            this.f45339h = resources.getConfiguration().orientation == 1;
            this.f45340i = k(activity);
            this.f45334c = c(resources, f45327j);
            this.f45335d = b(activity);
            int e10 = e(activity);
            this.f45337f = e10;
            this.f45338g = g(activity);
            this.f45336e = e10 > 0 ? true : z12;
            this.f45332a = z10;
            this.f45333b = z11;
        }

        @TargetApi(14)
        private int b(Context context) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(16843499, typedValue, true);
            return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }

        private int c(Resources resources, String str) {
            int identifier = resources.getIdentifier(str, "dimen", AppPlatform.ANDROID);
            if (identifier > 0) {
                return resources.getDimensionPixelSize(identifier);
            }
            return 0;
        }

        @TargetApi(14)
        private int e(Context context) {
            Resources resources = context.getResources();
            if (!m(context)) {
                return 0;
            }
            return c(resources, this.f45339h ? f45328k : f45329l);
        }

        @TargetApi(14)
        private int g(Context context) {
            Resources resources = context.getResources();
            if (m(context)) {
                return c(resources, f45330m);
            }
            return 0;
        }

        @SuppressLint({"NewApi"})
        private float k(Activity activity) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            float f10 = displayMetrics.density;
            return Math.min(((float) displayMetrics.widthPixels) / f10, ((float) displayMetrics.heightPixels) / f10);
        }

        @TargetApi(14)
        private boolean m(Context context) {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier(f45331n, "bool", AppPlatform.ANDROID);
            if (identifier == 0) {
                return !ViewConfiguration.get(context).hasPermanentMenuKey();
            }
            boolean z10 = resources.getBoolean(identifier);
            if (TerminalMeta.ANDROID.equals(a0.f45319i)) {
                return false;
            }
            if ("0".equals(a0.f45319i)) {
                return true;
            }
            return z10;
        }

        public int a() {
            return this.f45335d;
        }

        public int d() {
            return this.f45337f;
        }

        public int f() {
            return this.f45338g;
        }

        public int h() {
            if (!this.f45333b || !o()) {
                return 0;
            }
            return this.f45337f;
        }

        public int i() {
            if (!this.f45333b || o()) {
                return 0;
            }
            return this.f45338g;
        }

        public int j(boolean z10) {
            int i10 = 0;
            int i11 = this.f45332a ? this.f45334c : 0;
            if (z10) {
                i10 = this.f45335d;
            }
            return i11 + i10;
        }

        public int l() {
            return this.f45334c;
        }

        public boolean n() {
            return this.f45336e;
        }

        public boolean o() {
            return this.f45340i >= 600.0f || this.f45339h;
        }
    }

    static {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", new Class[]{String.class});
            declaredMethod.setAccessible(true);
            f45319i = (String) declaredMethod.invoke((Object) null, new Object[]{"qemu.hw.mainkeys"});
        } catch (Throwable unused) {
            f45319i = null;
        }
    }

    /* JADX INFO: finally extract failed */
    @SuppressLint({"ResourceType"})
    public a0(Activity activity) {
        Window window = activity.getWindow();
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(new int[]{16843759, 16843760});
        try {
            this.f45321b = obtainStyledAttributes.getBoolean(0, false);
            this.f45322c = obtainStyledAttributes.getBoolean(1, false);
            obtainStyledAttributes.recycle();
            int i10 = window.getAttributes().flags;
            if ((67108864 & i10) != 0) {
                this.f45321b = true;
            }
            if ((i10 & 134217728) != 0) {
                this.f45322c = true;
            }
            b bVar = new b(activity, this.f45321b, this.f45322c);
            this.f45320a = bVar;
            if (!bVar.n()) {
                this.f45322c = false;
            }
            if (this.f45321b) {
                t(activity, viewGroup);
            }
            if (this.f45322c) {
                s(activity, viewGroup);
            }
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    private void s(Context context, ViewGroup viewGroup) {
        FrameLayout.LayoutParams layoutParams;
        int i10;
        this.f45326g = new View(context);
        if (this.f45320a.o()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.f45320a.d());
            i10 = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f45320a.f(), -1);
            i10 = 5;
        }
        layoutParams.gravity = i10;
        this.f45326g.setLayoutParams(layoutParams);
        this.f45326g.setBackgroundColor(f45318h);
        this.f45326g.setVisibility(8);
        viewGroup.addView(this.f45326g);
    }

    private void t(Context context, ViewGroup viewGroup) {
        this.f45325f = new View(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f45320a.l());
        layoutParams.gravity = 48;
        if (this.f45322c && !this.f45320a.o()) {
            layoutParams.rightMargin = this.f45320a.f();
        }
        this.f45325f.setLayoutParams(layoutParams);
        this.f45325f.setBackgroundColor(f45318h);
        this.f45325f.setVisibility(8);
        viewGroup.addView(this.f45325f);
    }

    public b b() {
        return this.f45320a;
    }

    public boolean c() {
        return this.f45324e;
    }

    public boolean d() {
        return this.f45323d;
    }

    @TargetApi(11)
    public void e(float f10) {
        if (this.f45322c) {
            this.f45326g.setAlpha(f10);
        }
    }

    public void f(int i10) {
        if (this.f45322c) {
            this.f45326g.setBackgroundColor(i10);
        }
    }

    public void g(Drawable drawable) {
        if (this.f45322c) {
            this.f45326g.setBackgroundDrawable(drawable);
        }
    }

    public void h(boolean z10) {
        this.f45324e = z10;
        if (this.f45322c) {
            this.f45326g.setVisibility(z10 ? 0 : 8);
        }
    }

    public void i(int i10) {
        if (this.f45322c) {
            this.f45326g.setBackgroundResource(i10);
        }
    }

    @TargetApi(11)
    public void j(float f10) {
        if (this.f45321b) {
            this.f45325f.setAlpha(f10);
        }
    }

    public void k(int i10) {
        if (this.f45321b) {
            this.f45325f.setBackgroundColor(i10);
        }
    }

    public void l(Drawable drawable) {
        if (this.f45321b) {
            this.f45325f.setBackgroundDrawable(drawable);
        }
    }

    public void m(boolean z10) {
        this.f45323d = z10;
        if (this.f45321b) {
            this.f45325f.setVisibility(z10 ? 0 : 8);
        }
    }

    public void n(int i10) {
        if (this.f45321b) {
            this.f45325f.setBackgroundResource(i10);
        }
    }

    public void o(float f10) {
        j(f10);
        e(f10);
    }

    public void p(int i10) {
        k(i10);
        f(i10);
    }

    public void q(Drawable drawable) {
        l(drawable);
        g(drawable);
    }

    public void r(int i10) {
        n(i10);
        i(i10);
    }
}
