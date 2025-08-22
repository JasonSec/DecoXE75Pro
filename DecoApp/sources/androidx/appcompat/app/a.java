package androidx.appcompat.app;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.StringRes;
import androidx.appcompat.app.b;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.d0;
import androidx.drawerlayout.widget.DrawerLayout;

public class a implements DrawerLayout.e {

    /* renamed from: a  reason: collision with root package name */
    private final b f367a;

    /* renamed from: b  reason: collision with root package name */
    private final DrawerLayout f368b;

    /* renamed from: c  reason: collision with root package name */
    private DrawerArrowDrawable f369c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f370d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f371e;

    /* renamed from: f  reason: collision with root package name */
    boolean f372f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f373g;

    /* renamed from: h  reason: collision with root package name */
    private final int f374h;

    /* renamed from: i  reason: collision with root package name */
    private final int f375i;

    /* renamed from: j  reason: collision with root package name */
    View.OnClickListener f376j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f377k;

    /* renamed from: androidx.appcompat.app.a$a  reason: collision with other inner class name */
    class C0009a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f379b;

        C0009a() {
        }

        public void onClick(View view) {
            if (this.f379b == null) {
                this.f379b = new sb.c();
            }
            if (!this.f379b.b(sb.d.b("androidx/appcompat/app/ActionBarDrawerToggle$1", "onClick", new Object[]{view}))) {
                a aVar = a.this;
                if (aVar.f372f) {
                    aVar.v();
                    return;
                }
                View.OnClickListener onClickListener = aVar.f376j;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
            }
        }
    }

    public interface b {
        void a(Drawable drawable, @StringRes int i10);

        Drawable b();

        void c(@StringRes int i10);

        Context d();

        boolean e();
    }

    public interface c {
        @Nullable
        b a();
    }

    private static class d implements b {

        /* renamed from: a  reason: collision with root package name */
        private final Activity f380a;

        /* renamed from: b  reason: collision with root package name */
        private b.a f381b;

        @RequiresApi(18)
        /* renamed from: androidx.appcompat.app.a$d$a  reason: collision with other inner class name */
        static class C0010a {
            private C0010a() {
            }

            @DoNotInline
            static void a(ActionBar actionBar, int i10) {
                actionBar.setHomeActionContentDescription(i10);
            }

            @DoNotInline
            static void b(ActionBar actionBar, Drawable drawable) {
                actionBar.setHomeAsUpIndicator(drawable);
            }
        }

        d(Activity activity) {
            this.f380a = activity;
        }

        public void a(Drawable drawable, int i10) {
            ActionBar actionBar = this.f380a.getActionBar();
            if (actionBar != null) {
                C0010a.b(actionBar, drawable);
                C0010a.a(actionBar, i10);
            }
        }

        public Drawable b() {
            TypedArray obtainStyledAttributes = d().obtainStyledAttributes((AttributeSet) null, new int[]{16843531}, 16843470, 0);
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            obtainStyledAttributes.recycle();
            return drawable;
        }

        public void c(int i10) {
            ActionBar actionBar = this.f380a.getActionBar();
            if (actionBar != null) {
                C0010a.a(actionBar, i10);
            }
        }

        public Context d() {
            ActionBar actionBar = this.f380a.getActionBar();
            return actionBar != null ? actionBar.getThemedContext() : this.f380a;
        }

        public boolean e() {
            ActionBar actionBar = this.f380a.getActionBar();
            return (actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) ? false : true;
        }
    }

    static class e implements b {

        /* renamed from: a  reason: collision with root package name */
        final Toolbar f382a;

        /* renamed from: b  reason: collision with root package name */
        final Drawable f383b;

        /* renamed from: c  reason: collision with root package name */
        final CharSequence f384c;

        e(Toolbar toolbar) {
            this.f382a = toolbar;
            this.f383b = toolbar.getNavigationIcon();
            this.f384c = toolbar.getNavigationContentDescription();
        }

        public void a(Drawable drawable, @StringRes int i10) {
            this.f382a.setNavigationIcon(drawable);
            c(i10);
        }

        public Drawable b() {
            return this.f383b;
        }

        public void c(@StringRes int i10) {
            if (i10 == 0) {
                this.f382a.setNavigationContentDescription(this.f384c);
            } else {
                this.f382a.setNavigationContentDescription(i10);
            }
        }

        public Context d() {
            return this.f382a.getContext();
        }

        public boolean e() {
            return true;
        }
    }

    a(Activity activity, Toolbar toolbar, DrawerLayout drawerLayout, DrawerArrowDrawable drawerArrowDrawable, @StringRes int i10, @StringRes int i11) {
        this.f370d = true;
        this.f372f = true;
        this.f377k = false;
        if (toolbar != null) {
            this.f367a = new e(toolbar);
            toolbar.setNavigationOnClickListener(new C0009a());
        } else if (activity instanceof c) {
            this.f367a = ((c) activity).a();
        } else {
            this.f367a = new d(activity);
        }
        this.f368b = drawerLayout;
        this.f374h = i10;
        this.f375i = i11;
        if (drawerArrowDrawable == null) {
            this.f369c = new DrawerArrowDrawable(this.f367a.d());
        } else {
            this.f369c = drawerArrowDrawable;
        }
        this.f371e = f();
    }

    public a(Activity activity, DrawerLayout drawerLayout, @StringRes int i10, @StringRes int i11) {
        this(activity, (Toolbar) null, drawerLayout, (DrawerArrowDrawable) null, i10, i11);
    }

    public a(Activity activity, DrawerLayout drawerLayout, Toolbar toolbar, @StringRes int i10, @StringRes int i11) {
        this(activity, toolbar, drawerLayout, (DrawerArrowDrawable) null, i10, i11);
    }

    private void s(float f10) {
        DrawerArrowDrawable drawerArrowDrawable;
        boolean z10;
        if (f10 == 1.0f) {
            drawerArrowDrawable = this.f369c;
            z10 = true;
        } else {
            if (f10 == 0.0f) {
                drawerArrowDrawable = this.f369c;
                z10 = false;
            }
            this.f369c.setProgress(f10);
        }
        drawerArrowDrawable.t(z10);
        this.f369c.setProgress(f10);
    }

    public void a(View view) {
        s(1.0f);
        if (this.f372f) {
            l(this.f375i);
        }
    }

    public void b(View view) {
        s(0.0f);
        if (this.f372f) {
            l(this.f374h);
        }
    }

    public void c(int i10) {
    }

    public void d(View view, float f10) {
        if (this.f370d) {
            s(Math.min(1.0f, Math.max(0.0f, f10)));
        } else {
            s(0.0f);
        }
    }

    @NonNull
    public DrawerArrowDrawable e() {
        return this.f369c;
    }

    /* access modifiers changed from: package-private */
    public Drawable f() {
        return this.f367a.b();
    }

    public View.OnClickListener g() {
        return this.f376j;
    }

    public boolean h() {
        return this.f372f;
    }

    public boolean i() {
        return this.f370d;
    }

    public void j(Configuration configuration) {
        if (!this.f373g) {
            this.f371e = f();
        }
        u();
    }

    public boolean k(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != 16908332 || !this.f372f) {
            return false;
        }
        v();
        return true;
    }

    /* access modifiers changed from: package-private */
    public void l(int i10) {
        this.f367a.c(i10);
    }

    /* access modifiers changed from: package-private */
    public void m(Drawable drawable, int i10) {
        if (!this.f377k && !this.f367a.e()) {
            Log.w("ActionBarDrawerToggle", "DrawerToggle may not show up because NavigationIcon is not visible. You may need to call actionbar.setDisplayHomeAsUpEnabled(true);");
            this.f377k = true;
        }
        this.f367a.a(drawable, i10);
    }

    public void n(@NonNull DrawerArrowDrawable drawerArrowDrawable) {
        this.f369c = drawerArrowDrawable;
        u();
    }

    public void o(boolean z10) {
        int i10;
        Drawable drawable;
        if (z10 != this.f372f) {
            if (z10) {
                drawable = this.f369c;
                i10 = this.f368b.C(d0.f9814b) ? this.f375i : this.f374h;
            } else {
                drawable = this.f371e;
                i10 = 0;
            }
            m(drawable, i10);
            this.f372f = z10;
        }
    }

    public void p(boolean z10) {
        this.f370d = z10;
        if (!z10) {
            s(0.0f);
        }
    }

    public void q(int i10) {
        r(i10 != 0 ? this.f368b.getResources().getDrawable(i10) : null);
    }

    public void r(Drawable drawable) {
        if (drawable == null) {
            this.f371e = f();
            this.f373g = false;
        } else {
            this.f371e = drawable;
            this.f373g = true;
        }
        if (!this.f372f) {
            m(this.f371e, 0);
        }
    }

    public void t(View.OnClickListener onClickListener) {
        this.f376j = onClickListener;
    }

    public void u() {
        s(this.f368b.C(d0.f9814b) ? 1.0f : 0.0f);
        if (this.f372f) {
            m(this.f369c, this.f368b.C(d0.f9814b) ? this.f375i : this.f374h);
        }
    }

    /* access modifiers changed from: package-private */
    public void v() {
        int q10 = this.f368b.q(d0.f9814b);
        if (this.f368b.F(d0.f9814b) && q10 != 2) {
            this.f368b.d(d0.f9814b);
        } else if (q10 != 1) {
            this.f368b.K(d0.f9814b);
        }
    }
}
