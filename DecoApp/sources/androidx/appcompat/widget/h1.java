package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.p3;
import androidx.core.view.r3;
import d.a;
import sb.c;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class h1 implements b0 {

    /* renamed from: s  reason: collision with root package name */
    private static final String f1462s = "ToolbarWidgetWrapper";

    /* renamed from: t  reason: collision with root package name */
    private static final int f1463t = 3;

    /* renamed from: u  reason: collision with root package name */
    private static final long f1464u = 200;

    /* renamed from: a  reason: collision with root package name */
    Toolbar f1465a;

    /* renamed from: b  reason: collision with root package name */
    private int f1466b;

    /* renamed from: c  reason: collision with root package name */
    private View f1467c;

    /* renamed from: d  reason: collision with root package name */
    private Spinner f1468d;

    /* renamed from: e  reason: collision with root package name */
    private View f1469e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f1470f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable f1471g;

    /* renamed from: h  reason: collision with root package name */
    private Drawable f1472h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1473i;

    /* renamed from: j  reason: collision with root package name */
    CharSequence f1474j;

    /* renamed from: k  reason: collision with root package name */
    private CharSequence f1475k;

    /* renamed from: l  reason: collision with root package name */
    private CharSequence f1476l;

    /* renamed from: m  reason: collision with root package name */
    Window.Callback f1477m;

    /* renamed from: n  reason: collision with root package name */
    boolean f1478n;

    /* renamed from: o  reason: collision with root package name */
    private ActionMenuPresenter f1479o;

    /* renamed from: p  reason: collision with root package name */
    private int f1480p;

    /* renamed from: q  reason: collision with root package name */
    private int f1481q;

    /* renamed from: r  reason: collision with root package name */
    private Drawable f1482r;

    class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final androidx.appcompat.view.menu.a f1483a;

        /* renamed from: c  reason: collision with root package name */
        private c f1485c;

        a() {
            this.f1483a = new androidx.appcompat.view.menu.a(h1.this.f1465a.getContext(), 0, 16908332, 0, 0, h1.this.f1474j);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0022, code lost:
            r4 = r3.f1484b;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onClick(android.view.View r4) {
            /*
                r3 = this;
                sb.c r0 = r3.f1485c
                if (r0 != 0) goto L_0x000b
                sb.c r0 = new sb.c
                r0.<init>()
                r3.f1485c = r0
            L_0x000b:
                r0 = 1
                java.lang.Object[] r0 = new java.lang.Object[r0]
                r1 = 0
                r0[r1] = r4
                java.lang.String r4 = "androidx/appcompat/widget/ToolbarWidgetWrapper$1"
                java.lang.String r2 = "onClick"
                sb.d r4 = sb.d.b(r4, r2, r0)
                sb.c r0 = r3.f1485c
                boolean r4 = r0.b(r4)
                if (r4 == 0) goto L_0x0022
                return
            L_0x0022:
                androidx.appcompat.widget.h1 r4 = androidx.appcompat.widget.h1.this
                android.view.Window$Callback r0 = r4.f1477m
                if (r0 == 0) goto L_0x0031
                boolean r4 = r4.f1478n
                if (r4 == 0) goto L_0x0031
                androidx.appcompat.view.menu.a r4 = r3.f1483a
                r0.onMenuItemSelected(r1, r4)
            L_0x0031:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.h1.a.onClick(android.view.View):void");
        }
    }

    class b extends r3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f1486a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f1487b;

        b(int i10) {
            this.f1487b = i10;
        }

        public void a(View view) {
            this.f1486a = true;
        }

        public void b(View view) {
            if (!this.f1486a) {
                h1.this.f1465a.setVisibility(this.f1487b);
            }
        }

        public void c(View view) {
            h1.this.f1465a.setVisibility(0);
        }
    }

    public h1(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, a.k.abc_action_bar_up_description, a.f.abc_ic_ab_back_material);
    }

    public h1(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f1480p = 0;
        this.f1481q = 0;
        this.f1465a = toolbar;
        this.f1474j = toolbar.getTitle();
        this.f1475k = toolbar.getSubtitle();
        this.f1473i = this.f1474j != null;
        this.f1472h = toolbar.getNavigationIcon();
        e1 G = e1.G(toolbar.getContext(), (AttributeSet) null, a.m.ActionBar, a.b.actionBarStyle, 0);
        this.f1482r = G.h(a.m.ActionBar_homeAsUpIndicator);
        if (z10) {
            CharSequence x10 = G.x(a.m.ActionBar_title);
            if (!TextUtils.isEmpty(x10)) {
                setTitle(x10);
            }
            CharSequence x11 = G.x(a.m.ActionBar_subtitle);
            if (!TextUtils.isEmpty(x11)) {
                m(x11);
            }
            Drawable h10 = G.h(a.m.ActionBar_logo);
            if (h10 != null) {
                D(h10);
            }
            Drawable h11 = G.h(a.m.ActionBar_icon);
            if (h11 != null) {
                setIcon(h11);
            }
            if (this.f1472h == null && (drawable = this.f1482r) != null) {
                Q(drawable);
            }
            k(G.o(a.m.ActionBar_displayOptions, 0));
            int u10 = G.u(a.m.ActionBar_customNavigationLayout, 0);
            if (u10 != 0) {
                O(LayoutInflater.from(this.f1465a.getContext()).inflate(u10, this.f1465a, false));
                k(this.f1466b | 16);
            }
            int q10 = G.q(a.m.ActionBar_height, 0);
            if (q10 > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1465a.getLayoutParams();
                layoutParams.height = q10;
                this.f1465a.setLayoutParams(layoutParams);
            }
            int f10 = G.f(a.m.ActionBar_contentInsetStart, -1);
            int f11 = G.f(a.m.ActionBar_contentInsetEnd, -1);
            if (f10 >= 0 || f11 >= 0) {
                this.f1465a.setContentInsetsRelative(Math.max(f10, 0), Math.max(f11, 0));
            }
            int u11 = G.u(a.m.ActionBar_titleTextStyle, 0);
            if (u11 != 0) {
                Toolbar toolbar2 = this.f1465a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), u11);
            }
            int u12 = G.u(a.m.ActionBar_subtitleTextStyle, 0);
            if (u12 != 0) {
                Toolbar toolbar3 = this.f1465a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), u12);
            }
            int u13 = G.u(a.m.ActionBar_popupTheme, 0);
            if (u13 != 0) {
                this.f1465a.setPopupTheme(u13);
            }
        } else {
            this.f1466b = R();
        }
        G.I();
        z(i10);
        this.f1476l = this.f1465a.getNavigationContentDescription();
        this.f1465a.setNavigationOnClickListener(new a());
    }

    private int R() {
        if (this.f1465a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1482r = this.f1465a.getNavigationIcon();
        return 15;
    }

    private void S() {
        if (this.f1468d == null) {
            this.f1468d = new AppCompatSpinner(getContext(), (AttributeSet) null, a.b.actionDropDownStyle);
            this.f1468d.setLayoutParams(new Toolbar.g(-2, -2, 8388627));
        }
    }

    private void T(CharSequence charSequence) {
        this.f1474j = charSequence;
        if ((this.f1466b & 8) != 0) {
            this.f1465a.setTitle(charSequence);
            if (this.f1473i) {
                ViewCompat.E1(this.f1465a.getRootView(), charSequence);
            }
        }
    }

    private void U() {
        if ((this.f1466b & 4) == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.f1476l)) {
            this.f1465a.setNavigationContentDescription(this.f1481q);
        } else {
            this.f1465a.setNavigationContentDescription(this.f1476l);
        }
    }

    private void V() {
        Drawable drawable;
        Toolbar toolbar;
        if ((this.f1466b & 4) != 0) {
            toolbar = this.f1465a;
            drawable = this.f1472h;
            if (drawable == null) {
                drawable = this.f1482r;
            }
        } else {
            toolbar = this.f1465a;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void W() {
        Drawable drawable;
        int i10 = this.f1466b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f1471g) == null) {
            drawable = this.f1470f;
        }
        this.f1465a.setLogo(drawable);
    }

    public void A() {
        this.f1465a.f();
    }

    public View B() {
        return this.f1469e;
    }

    public void C(ScrollingTabContainerView scrollingTabContainerView) {
        Toolbar toolbar;
        View view = this.f1467c;
        if (view != null && view.getParent() == (toolbar = this.f1465a)) {
            toolbar.removeView(this.f1467c);
        }
        this.f1467c = scrollingTabContainerView;
        if (scrollingTabContainerView != null && this.f1480p == 2) {
            this.f1465a.addView(scrollingTabContainerView, 0);
            Toolbar.g gVar = (Toolbar.g) this.f1467c.getLayoutParams();
            gVar.width = -2;
            gVar.height = -2;
            gVar.f184a = 8388691;
            scrollingTabContainerView.setAllowCollapse(true);
        }
    }

    public void D(Drawable drawable) {
        this.f1471g = drawable;
        W();
    }

    public void E(Drawable drawable) {
        if (this.f1482r != drawable) {
            this.f1482r = drawable;
            V();
        }
    }

    public void F(SparseArray<Parcelable> sparseArray) {
        this.f1465a.saveHierarchyState(sparseArray);
    }

    public boolean G() {
        return this.f1467c != null;
    }

    public void H(int i10) {
        p3 q10 = q(i10, f1464u);
        if (q10 != null) {
            q10.y();
        }
    }

    public void I(int i10) {
        Q(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    public void J(m.a aVar, f.a aVar2) {
        this.f1465a.setMenuCallbacks(aVar, aVar2);
    }

    public void K(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener) {
        S();
        this.f1468d.setAdapter(spinnerAdapter);
        this.f1468d.setOnItemSelectedListener(onItemSelectedListener);
    }

    public void L(SparseArray<Parcelable> sparseArray) {
        this.f1465a.restoreHierarchyState(sparseArray);
    }

    public CharSequence M() {
        return this.f1465a.getSubtitle();
    }

    public int N() {
        return this.f1466b;
    }

    public void O(View view) {
        View view2 = this.f1469e;
        if (!(view2 == null || (this.f1466b & 16) == 0)) {
            this.f1465a.removeView(view2);
        }
        this.f1469e = view;
        if (view != null && (this.f1466b & 16) != 0) {
            this.f1465a.addView(view);
        }
    }

    public void P() {
        Log.i(f1462s, "Progress display unsupported");
    }

    public void Q(Drawable drawable) {
        this.f1472h = drawable;
        V();
    }

    public boolean a() {
        return this.f1470f != null;
    }

    public void b(Drawable drawable) {
        ViewCompat.I1(this.f1465a, drawable);
    }

    public boolean c() {
        return this.f1465a.d();
    }

    public void collapseActionView() {
        this.f1465a.e();
    }

    public boolean d() {
        return this.f1465a.w();
    }

    public boolean e() {
        return this.f1465a.P();
    }

    public boolean f() {
        return this.f1465a.C();
    }

    public boolean g() {
        return this.f1471g != null;
    }

    public Context getContext() {
        return this.f1465a.getContext();
    }

    public int getHeight() {
        return this.f1465a.getHeight();
    }

    public CharSequence getTitle() {
        return this.f1465a.getTitle();
    }

    public int getVisibility() {
        return this.f1465a.getVisibility();
    }

    public boolean h() {
        return this.f1465a.B();
    }

    public boolean i() {
        return this.f1465a.v();
    }

    public boolean j() {
        return this.f1465a.D();
    }

    public void k(int i10) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i11 = this.f1466b ^ i10;
        this.f1466b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    U();
                }
                V();
            }
            if ((i11 & 3) != 0) {
                W();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f1465a.setTitle(this.f1474j);
                    toolbar = this.f1465a;
                    charSequence = this.f1475k;
                } else {
                    charSequence = null;
                    this.f1465a.setTitle((CharSequence) null);
                    toolbar = this.f1465a;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i11 & 16) != 0 && (view = this.f1469e) != null) {
                if ((i10 & 16) != 0) {
                    this.f1465a.addView(view);
                } else {
                    this.f1465a.removeView(view);
                }
            }
        }
    }

    public void l(CharSequence charSequence) {
        this.f1476l = charSequence;
        U();
    }

    public void m(CharSequence charSequence) {
        this.f1475k = charSequence;
        if ((this.f1466b & 8) != 0) {
            this.f1465a.setSubtitle(charSequence);
        }
    }

    public void n(int i10) {
        Spinner spinner = this.f1468d;
        if (spinner != null) {
            spinner.setSelection(i10);
            return;
        }
        throw new IllegalStateException("Can't set dropdown selected position without an adapter");
    }

    public Menu o() {
        return this.f1465a.getMenu();
    }

    public int p() {
        return this.f1480p;
    }

    public p3 q(int i10, long j10) {
        return ViewCompat.g(this.f1465a).b(i10 == 0 ? 1.0f : 0.0f).s(j10).u(new b(i10));
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void r(int r5) {
        /*
            r4 = this;
            int r0 = r4.f1480p
            if (r5 == r0) goto L_0x0071
            r1 = 2
            r2 = 1
            if (r0 == r2) goto L_0x001a
            if (r0 == r1) goto L_0x000b
            goto L_0x002b
        L_0x000b:
            android.view.View r0 = r4.f1467c
            if (r0 == 0) goto L_0x002b
            android.view.ViewParent r0 = r0.getParent()
            androidx.appcompat.widget.Toolbar r3 = r4.f1465a
            if (r0 != r3) goto L_0x002b
            android.view.View r0 = r4.f1467c
            goto L_0x0028
        L_0x001a:
            android.widget.Spinner r0 = r4.f1468d
            if (r0 == 0) goto L_0x002b
            android.view.ViewParent r0 = r0.getParent()
            androidx.appcompat.widget.Toolbar r3 = r4.f1465a
            if (r0 != r3) goto L_0x002b
            android.widget.Spinner r0 = r4.f1468d
        L_0x0028:
            r3.removeView(r0)
        L_0x002b:
            r4.f1480p = r5
            if (r5 == 0) goto L_0x0071
            r0 = 0
            if (r5 == r2) goto L_0x0067
            if (r5 != r1) goto L_0x0050
            android.view.View r5 = r4.f1467c
            if (r5 == 0) goto L_0x0071
            androidx.appcompat.widget.Toolbar r1 = r4.f1465a
            r1.addView(r5, r0)
            android.view.View r5 = r4.f1467c
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            androidx.appcompat.widget.Toolbar$g r5 = (androidx.appcompat.widget.Toolbar.g) r5
            r0 = -2
            r5.width = r0
            r5.height = r0
            r0 = 8388691(0x800053, float:1.175506E-38)
            r5.f184a = r0
            goto L_0x0071
        L_0x0050:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Invalid navigation mode "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r0.<init>(r5)
            throw r0
        L_0x0067:
            r4.S()
            androidx.appcompat.widget.Toolbar r5 = r4.f1465a
            android.widget.Spinner r1 = r4.f1468d
            r5.addView(r1, r0)
        L_0x0071:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.h1.r(int):void");
    }

    public ViewGroup s() {
        return this.f1465a;
    }

    public void setIcon(int i10) {
        setIcon(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    public void setIcon(Drawable drawable) {
        this.f1470f = drawable;
        W();
    }

    public void setLogo(int i10) {
        D(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    public void setMenu(Menu menu, m.a aVar) {
        if (this.f1479o == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f1465a.getContext());
            this.f1479o = actionMenuPresenter;
            actionMenuPresenter.s(a.g.action_menu_presenter);
        }
        this.f1479o.d(aVar);
        this.f1465a.setMenu((f) menu, this.f1479o);
    }

    public void setMenuPrepared() {
        this.f1478n = true;
    }

    public void setTitle(CharSequence charSequence) {
        this.f1473i = true;
        T(charSequence);
    }

    public void setVisibility(int i10) {
        this.f1465a.setVisibility(i10);
    }

    public void setWindowCallback(Window.Callback callback) {
        this.f1477m = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        if (!this.f1473i) {
            T(charSequence);
        }
    }

    public void t(boolean z10) {
    }

    public int u() {
        Spinner spinner = this.f1468d;
        if (spinner != null) {
            return spinner.getSelectedItemPosition();
        }
        return 0;
    }

    public void v(int i10) {
        l(i10 == 0 ? null : getContext().getString(i10));
    }

    public void w() {
        Log.i(f1462s, "Progress display unsupported");
    }

    public int x() {
        Spinner spinner = this.f1468d;
        if (spinner != null) {
            return spinner.getCount();
        }
        return 0;
    }

    public void y(boolean z10) {
        this.f1465a.setCollapsible(z10);
    }

    public void z(int i10) {
        if (i10 != this.f1481q) {
            this.f1481q = i10;
            if (TextUtils.isEmpty(this.f1465a.getNavigationContentDescription())) {
                v(this.f1481q);
            }
        }
    }
}
