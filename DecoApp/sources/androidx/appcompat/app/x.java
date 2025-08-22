package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.SpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.b;
import androidx.appcompat.view.h;
import androidx.appcompat.view.i;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.r;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.b0;
import androidx.core.view.ViewCompat;
import androidx.core.view.p3;
import androidx.core.view.q3;
import androidx.core.view.r3;
import androidx.core.view.s3;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import d.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class x extends ActionBar implements ActionBarOverlayLayout.d {
    private static final String N = "WindowDecorActionBar";
    private static final Interpolator O = new AccelerateInterpolator();
    private static final Interpolator P = new DecelerateInterpolator();
    private static final int Q = -1;
    private static final long R = 100;
    private static final long S = 200;
    private boolean A;
    private int B = 0;
    boolean C = true;
    boolean D;
    boolean E;
    private boolean F;
    private boolean G = true;
    i H;
    private boolean I;
    boolean J;
    final q3 K = new a();
    final q3 L = new b();
    final s3 M = new c();

    /* renamed from: i  reason: collision with root package name */
    Context f479i;

    /* renamed from: j  reason: collision with root package name */
    private Context f480j;

    /* renamed from: k  reason: collision with root package name */
    private Activity f481k;

    /* renamed from: l  reason: collision with root package name */
    ActionBarOverlayLayout f482l;

    /* renamed from: m  reason: collision with root package name */
    ActionBarContainer f483m;

    /* renamed from: n  reason: collision with root package name */
    b0 f484n;

    /* renamed from: o  reason: collision with root package name */
    ActionBarContextView f485o;

    /* renamed from: p  reason: collision with root package name */
    View f486p;

    /* renamed from: q  reason: collision with root package name */
    ScrollingTabContainerView f487q;

    /* renamed from: r  reason: collision with root package name */
    private ArrayList<e> f488r = new ArrayList<>();

    /* renamed from: s  reason: collision with root package name */
    private e f489s;

    /* renamed from: t  reason: collision with root package name */
    private int f490t = -1;

    /* renamed from: u  reason: collision with root package name */
    private boolean f491u;

    /* renamed from: v  reason: collision with root package name */
    d f492v;

    /* renamed from: w  reason: collision with root package name */
    androidx.appcompat.view.b f493w;

    /* renamed from: x  reason: collision with root package name */
    b.a f494x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f495y;

    /* renamed from: z  reason: collision with root package name */
    private ArrayList<ActionBar.b> f496z = new ArrayList<>();

    class a extends r3 {
        a() {
        }

        public void b(View view) {
            View view2;
            x xVar = x.this;
            if (xVar.C && (view2 = xVar.f486p) != null) {
                view2.setTranslationY(0.0f);
                x.this.f483m.setTranslationY(0.0f);
            }
            x.this.f483m.setVisibility(8);
            x.this.f483m.setTransitioning(false);
            x xVar2 = x.this;
            xVar2.H = null;
            xVar2.H0();
            ActionBarOverlayLayout actionBarOverlayLayout = x.this.f482l;
            if (actionBarOverlayLayout != null) {
                ViewCompat.v1(actionBarOverlayLayout);
            }
        }
    }

    class b extends r3 {
        b() {
        }

        public void b(View view) {
            x xVar = x.this;
            xVar.H = null;
            xVar.f483m.requestLayout();
        }
    }

    class c implements s3 {
        c() {
        }

        public void a(View view) {
            ((View) x.this.f483m.getParent()).invalidate();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public class d extends androidx.appcompat.view.b implements f.a {

        /* renamed from: c  reason: collision with root package name */
        private final Context f500c;

        /* renamed from: d  reason: collision with root package name */
        private final f f501d;

        /* renamed from: e  reason: collision with root package name */
        private b.a f502e;

        /* renamed from: f  reason: collision with root package name */
        private WeakReference<View> f503f;

        public d(Context context, b.a aVar) {
            this.f500c = context;
            this.f502e = aVar;
            f Z = new f(context).Z(1);
            this.f501d = Z;
            Z.X(this);
        }

        public boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
            b.a aVar = this.f502e;
            if (aVar != null) {
                return aVar.c(this, menuItem);
            }
            return false;
        }

        public void b(@NonNull f fVar) {
            if (this.f502e != null) {
                k();
                x.this.f485o.o();
            }
        }

        public void c() {
            x xVar = x.this;
            if (xVar.f492v == this) {
                if (!x.F0(xVar.D, xVar.E, false)) {
                    x xVar2 = x.this;
                    xVar2.f493w = this;
                    xVar2.f494x = this.f502e;
                } else {
                    this.f502e.a(this);
                }
                this.f502e = null;
                x.this.E0(false);
                x.this.f485o.p();
                x xVar3 = x.this;
                xVar3.f482l.setHideOnContentScrollEnabled(xVar3.J);
                x.this.f492v = null;
            }
        }

        public View d() {
            WeakReference<View> weakReference = this.f503f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        public Menu e() {
            return this.f501d;
        }

        public MenuInflater f() {
            return new h(this.f500c);
        }

        public CharSequence g() {
            return x.this.f485o.getSubtitle();
        }

        public CharSequence i() {
            return x.this.f485o.getTitle();
        }

        public void k() {
            if (x.this.f492v == this) {
                this.f501d.m0();
                try {
                    this.f502e.d(this, this.f501d);
                } finally {
                    this.f501d.l0();
                }
            }
        }

        public boolean l() {
            return x.this.f485o.s();
        }

        public void n(View view) {
            x.this.f485o.setCustomView(view);
            this.f503f = new WeakReference<>(view);
        }

        public void o(int i10) {
            p(x.this.f479i.getResources().getString(i10));
        }

        public void p(CharSequence charSequence) {
            x.this.f485o.setSubtitle(charSequence);
        }

        public void r(int i10) {
            s(x.this.f479i.getResources().getString(i10));
        }

        public void s(CharSequence charSequence) {
            x.this.f485o.setTitle(charSequence);
        }

        public void t(boolean z10) {
            super.t(z10);
            x.this.f485o.setTitleOptional(z10);
        }

        public boolean u() {
            this.f501d.m0();
            try {
                return this.f502e.b(this, this.f501d);
            } finally {
                this.f501d.l0();
            }
        }

        public void v(f fVar, boolean z10) {
        }

        public void w(r rVar) {
        }

        public boolean x(r rVar) {
            if (this.f502e == null) {
                return false;
            }
            if (!rVar.hasVisibleItems()) {
                return true;
            }
            new l(x.this.A(), rVar).l();
            return true;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public class e extends ActionBar.d {

        /* renamed from: b  reason: collision with root package name */
        private ActionBar.e f505b;

        /* renamed from: c  reason: collision with root package name */
        private Object f506c;

        /* renamed from: d  reason: collision with root package name */
        private Drawable f507d;

        /* renamed from: e  reason: collision with root package name */
        private CharSequence f508e;

        /* renamed from: f  reason: collision with root package name */
        private CharSequence f509f;

        /* renamed from: g  reason: collision with root package name */
        private int f510g = -1;

        /* renamed from: h  reason: collision with root package name */
        private View f511h;

        public e() {
        }

        public CharSequence a() {
            return this.f509f;
        }

        public View b() {
            return this.f511h;
        }

        public Drawable c() {
            return this.f507d;
        }

        public int d() {
            return this.f510g;
        }

        public Object e() {
            return this.f506c;
        }

        public CharSequence f() {
            return this.f508e;
        }

        public void g() {
            x.this.S(this);
        }

        public ActionBar.d h(int i10) {
            return i(x.this.f479i.getResources().getText(i10));
        }

        public ActionBar.d i(CharSequence charSequence) {
            this.f509f = charSequence;
            int i10 = this.f510g;
            if (i10 >= 0) {
                x.this.f487q.m(i10);
            }
            return this;
        }

        public ActionBar.d j(int i10) {
            return k(LayoutInflater.from(x.this.A()).inflate(i10, (ViewGroup) null));
        }

        public ActionBar.d k(View view) {
            this.f511h = view;
            int i10 = this.f510g;
            if (i10 >= 0) {
                x.this.f487q.m(i10);
            }
            return this;
        }

        public ActionBar.d l(int i10) {
            return m(e.a.b(x.this.f479i, i10));
        }

        public ActionBar.d m(Drawable drawable) {
            this.f507d = drawable;
            int i10 = this.f510g;
            if (i10 >= 0) {
                x.this.f487q.m(i10);
            }
            return this;
        }

        public ActionBar.d n(ActionBar.e eVar) {
            this.f505b = eVar;
            return this;
        }

        public ActionBar.d o(Object obj) {
            this.f506c = obj;
            return this;
        }

        public ActionBar.d p(int i10) {
            return q(x.this.f479i.getResources().getText(i10));
        }

        public ActionBar.d q(CharSequence charSequence) {
            this.f508e = charSequence;
            int i10 = this.f510g;
            if (i10 >= 0) {
                x.this.f487q.m(i10);
            }
            return this;
        }

        public ActionBar.e r() {
            return this.f505b;
        }

        public void s(int i10) {
            this.f510g = i10;
        }
    }

    public x(Activity activity, boolean z10) {
        this.f481k = activity;
        View decorView = activity.getWindow().getDecorView();
        Q0(decorView);
        if (!z10) {
            this.f486p = decorView.findViewById(16908290);
        }
    }

    public x(Dialog dialog) {
        Q0(dialog.getWindow().getDecorView());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public x(View view) {
        Q0(view);
    }

    static boolean F0(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return !z10 && !z11;
    }

    private void G0() {
        if (this.f489s != null) {
            S((ActionBar.d) null);
        }
        this.f488r.clear();
        ScrollingTabContainerView scrollingTabContainerView = this.f487q;
        if (scrollingTabContainerView != null) {
            scrollingTabContainerView.k();
        }
        this.f490t = -1;
    }

    private void I0(ActionBar.d dVar, int i10) {
        e eVar = (e) dVar;
        if (eVar.r() != null) {
            eVar.s(i10);
            this.f488r.add(i10, eVar);
            int size = this.f488r.size();
            while (true) {
                i10++;
                if (i10 < size) {
                    this.f488r.get(i10).s(i10);
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalStateException("Action Bar Tab must have a Callback");
        }
    }

    private void L0() {
        if (this.f487q == null) {
            ScrollingTabContainerView scrollingTabContainerView = new ScrollingTabContainerView(this.f479i);
            if (this.A) {
                scrollingTabContainerView.setVisibility(0);
                this.f484n.C(scrollingTabContainerView);
            } else {
                if (u() == 2) {
                    scrollingTabContainerView.setVisibility(0);
                    ActionBarOverlayLayout actionBarOverlayLayout = this.f482l;
                    if (actionBarOverlayLayout != null) {
                        ViewCompat.v1(actionBarOverlayLayout);
                    }
                } else {
                    scrollingTabContainerView.setVisibility(8);
                }
                this.f483m.setTabContainer(scrollingTabContainerView);
            }
            this.f487q = scrollingTabContainerView;
        }
    }

    private b0 M0(View view) {
        if (view instanceof b0) {
            return (b0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        sb2.append(view != null ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb2.toString());
    }

    private void P0() {
        if (this.F) {
            this.F = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f482l;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            U0(false);
        }
    }

    private void Q0(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(a.g.decor_content_parent);
        this.f482l = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f484n = M0(view.findViewById(a.g.action_bar));
        this.f485o = (ActionBarContextView) view.findViewById(a.g.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(a.g.action_bar_container);
        this.f483m = actionBarContainer;
        b0 b0Var = this.f484n;
        if (b0Var == null || this.f485o == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f479i = b0Var.getContext();
        boolean z10 = (this.f484n.N() & 4) != 0;
        if (z10) {
            this.f491u = true;
        }
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(this.f479i);
        m0(b10.a() || z10);
        R0(b10.g());
        TypedArray obtainStyledAttributes = this.f479i.obtainStyledAttributes((AttributeSet) null, a.m.ActionBar, a.b.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(a.m.ActionBar_hideOnContentScroll, false)) {
            h0(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(a.m.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            f0((float) dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    private void R0(boolean z10) {
        this.A = z10;
        if (!z10) {
            this.f484n.C((ScrollingTabContainerView) null);
            this.f483m.setTabContainer(this.f487q);
        } else {
            this.f483m.setTabContainer((ScrollingTabContainerView) null);
            this.f484n.C(this.f487q);
        }
        boolean z11 = true;
        boolean z12 = u() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f487q;
        if (scrollingTabContainerView != null) {
            if (z12) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f482l;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.v1(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f484n.y(!this.A && z12);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f482l;
        if (this.A || !z12) {
            z11 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z11);
    }

    private boolean S0() {
        return ViewCompat.U0(this.f483m);
    }

    private void T0() {
        if (!this.F) {
            this.F = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f482l;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            U0(false);
        }
    }

    private void U0(boolean z10) {
        if (F0(this.D, this.E, this.F)) {
            if (!this.G) {
                this.G = true;
                K0(z10);
            }
        } else if (this.G) {
            this.G = false;
            J0(z10);
        }
    }

    public Context A() {
        if (this.f480j == null) {
            TypedValue typedValue = new TypedValue();
            this.f479i.getTheme().resolveAttribute(a.b.actionBarWidgetTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f480j = new ContextThemeWrapper(this.f479i, i10);
            } else {
                this.f480j = this.f479i;
            }
        }
        return this.f480j;
    }

    public void A0(CharSequence charSequence) {
        this.f484n.setTitle(charSequence);
    }

    public CharSequence B() {
        return this.f484n.getTitle();
    }

    public void B0(CharSequence charSequence) {
        this.f484n.setWindowTitle(charSequence);
    }

    public void C() {
        if (!this.D) {
            this.D = true;
            U0(false);
        }
    }

    public void C0() {
        if (this.D) {
            this.D = false;
            U0(false);
        }
    }

    public androidx.appcompat.view.b D0(b.a aVar) {
        d dVar = this.f492v;
        if (dVar != null) {
            dVar.c();
        }
        this.f482l.setHideOnContentScrollEnabled(false);
        this.f485o.t();
        d dVar2 = new d(this.f485o.getContext(), aVar);
        if (!dVar2.u()) {
            return null;
        }
        this.f492v = dVar2;
        dVar2.k();
        this.f485o.q(dVar2);
        E0(true);
        return dVar2;
    }

    public boolean E() {
        return this.f482l.v();
    }

    public void E0(boolean z10) {
        p3 p3Var;
        p3 p3Var2;
        if (z10) {
            T0();
        } else {
            P0();
        }
        if (S0()) {
            if (z10) {
                p3Var = this.f484n.q(4, R);
                p3Var2 = this.f485o.n(0, S);
            } else {
                p3Var2 = this.f484n.q(0, S);
                p3Var = this.f485o.n(8, R);
            }
            i iVar = new i();
            iVar.d(p3Var, p3Var2);
            iVar.h();
        } else if (z10) {
            this.f484n.setVisibility(4);
            this.f485o.setVisibility(0);
        } else {
            this.f484n.setVisibility(0);
            this.f485o.setVisibility(8);
        }
    }

    public boolean F() {
        int r10 = r();
        return this.G && (r10 == 0 || s() < r10);
    }

    public boolean G() {
        b0 b0Var = this.f484n;
        return b0Var != null && b0Var.j();
    }

    public ActionBar.d H() {
        return new e();
    }

    /* access modifiers changed from: package-private */
    public void H0() {
        b.a aVar = this.f494x;
        if (aVar != null) {
            aVar.a(this.f493w);
            this.f493w = null;
            this.f494x = null;
        }
    }

    public void I(Configuration configuration) {
        R0(androidx.appcompat.view.a.b(this.f479i).g());
    }

    public void J0(boolean z10) {
        View view;
        i iVar = this.H;
        if (iVar != null) {
            iVar.a();
        }
        if (this.B != 0 || (!this.I && !z10)) {
            this.K.b((View) null);
            return;
        }
        this.f483m.setAlpha(1.0f);
        this.f483m.setTransitioning(true);
        i iVar2 = new i();
        float f10 = (float) (-this.f483m.getHeight());
        if (z10) {
            int[] iArr = {0, 0};
            this.f483m.getLocationInWindow(iArr);
            f10 -= (float) iArr[1];
        }
        p3 B2 = ViewCompat.g(this.f483m).B(f10);
        B2.x(this.M);
        iVar2.c(B2);
        if (this.C && (view = this.f486p) != null) {
            iVar2.c(ViewCompat.g(view).B(f10));
        }
        iVar2.f(O);
        iVar2.e(250);
        iVar2.g(this.K);
        this.H = iVar2;
        iVar2.h();
    }

    public boolean K(int i10, KeyEvent keyEvent) {
        Menu e10;
        d dVar = this.f492v;
        if (dVar == null || (e10 = dVar.e()) == null) {
            return false;
        }
        boolean z10 = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z10 = false;
        }
        e10.setQwertyMode(z10);
        return e10.performShortcut(i10, keyEvent, 0);
    }

    public void K0(boolean z10) {
        View view;
        View view2;
        i iVar = this.H;
        if (iVar != null) {
            iVar.a();
        }
        this.f483m.setVisibility(0);
        if (this.B != 0 || (!this.I && !z10)) {
            this.f483m.setAlpha(1.0f);
            this.f483m.setTranslationY(0.0f);
            if (this.C && (view = this.f486p) != null) {
                view.setTranslationY(0.0f);
            }
            this.L.b((View) null);
        } else {
            this.f483m.setTranslationY(0.0f);
            float f10 = (float) (-this.f483m.getHeight());
            if (z10) {
                int[] iArr = {0, 0};
                this.f483m.getLocationInWindow(iArr);
                f10 -= (float) iArr[1];
            }
            this.f483m.setTranslationY(f10);
            i iVar2 = new i();
            p3 B2 = ViewCompat.g(this.f483m).B(0.0f);
            B2.x(this.M);
            iVar2.c(B2);
            if (this.C && (view2 = this.f486p) != null) {
                view2.setTranslationY(f10);
                iVar2.c(ViewCompat.g(this.f486p).B(0.0f));
            }
            iVar2.f(P);
            iVar2.e(250);
            iVar2.g(this.L);
            this.H = iVar2;
            iVar2.h();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f482l;
        if (actionBarOverlayLayout != null) {
            ViewCompat.v1(actionBarOverlayLayout);
        }
    }

    public void N() {
        G0();
    }

    public boolean N0() {
        return this.f484n.a();
    }

    public void O(ActionBar.b bVar) {
        this.f496z.remove(bVar);
    }

    public boolean O0() {
        return this.f484n.g();
    }

    public void P(ActionBar.d dVar) {
        Q(dVar.d());
    }

    public void Q(int i10) {
        if (this.f487q != null) {
            e eVar = this.f489s;
            int d10 = eVar != null ? eVar.d() : this.f490t;
            this.f487q.l(i10);
            e remove = this.f488r.remove(i10);
            if (remove != null) {
                remove.s(-1);
            }
            int size = this.f488r.size();
            for (int i11 = i10; i11 < size; i11++) {
                this.f488r.get(i11).s(i11);
            }
            if (d10 == i10) {
                S(this.f488r.isEmpty() ? null : this.f488r.get(Math.max(0, i10 - 1)));
            }
        }
    }

    public boolean R() {
        ViewGroup s10 = this.f484n.s();
        if (s10 == null || s10.hasFocus()) {
            return false;
        }
        s10.requestFocus();
        return true;
    }

    public void S(ActionBar.d dVar) {
        int i10 = -1;
        if (u() != 2) {
            if (dVar != null) {
                i10 = dVar.d();
            }
            this.f490t = i10;
            return;
        }
        f0 w10 = (!(this.f481k instanceof FragmentActivity) || this.f484n.s().isInEditMode()) ? null : ((FragmentActivity) this.f481k).B0().u().w();
        e eVar = this.f489s;
        if (eVar != dVar) {
            ScrollingTabContainerView scrollingTabContainerView = this.f487q;
            if (dVar != null) {
                i10 = dVar.d();
            }
            scrollingTabContainerView.setTabSelected(i10);
            e eVar2 = this.f489s;
            if (eVar2 != null) {
                eVar2.r().b(this.f489s, w10);
            }
            e eVar3 = (e) dVar;
            this.f489s = eVar3;
            if (eVar3 != null) {
                eVar3.r().a(this.f489s, w10);
            }
        } else if (eVar != null) {
            eVar.r().c(this.f489s, w10);
            this.f487q.c(dVar.d());
        }
        if (w10 != null && !w10.A()) {
            w10.q();
        }
    }

    public void T(Drawable drawable) {
        this.f483m.setPrimaryBackground(drawable);
    }

    public void U(int i10) {
        V(LayoutInflater.from(A()).inflate(i10, this.f484n.s(), false));
    }

    public void V(View view) {
        this.f484n.O(view);
    }

    public void W(View view, ActionBar.a aVar) {
        view.setLayoutParams(aVar);
        this.f484n.O(view);
    }

    public void X(boolean z10) {
        if (!this.f491u) {
            Y(z10);
        }
    }

    public void Y(boolean z10) {
        a0(z10 ? 4 : 0, 4);
    }

    public void Z(int i10) {
        if ((i10 & 4) != 0) {
            this.f491u = true;
        }
        this.f484n.k(i10);
    }

    public void a() {
        if (this.E) {
            this.E = false;
            U0(true);
        }
    }

    public void a0(int i10, int i11) {
        int N2 = this.f484n.N();
        if ((i11 & 4) != 0) {
            this.f491u = true;
        }
        this.f484n.k((i10 & i11) | ((~i11) & N2));
    }

    public void b(int i10) {
        this.B = i10;
    }

    public void b0(boolean z10) {
        a0(z10 ? 16 : 0, 16);
    }

    public void c() {
    }

    public void c0(boolean z10) {
        a0(z10 ? 2 : 0, 2);
    }

    public void d(boolean z10) {
        this.C = z10;
    }

    public void d0(boolean z10) {
        a0(z10 ? 8 : 0, 8);
    }

    public void e() {
        if (!this.E) {
            this.E = true;
            U0(true);
        }
    }

    public void e0(boolean z10) {
        a0(z10 ? 1 : 0, 1);
    }

    public void f() {
        i iVar = this.H;
        if (iVar != null) {
            iVar.a();
            this.H = null;
        }
    }

    public void f0(float f10) {
        ViewCompat.N1(this.f483m, f10);
    }

    public void g(ActionBar.b bVar) {
        this.f496z.add(bVar);
    }

    public void g0(int i10) {
        if (i10 == 0 || this.f482l.w()) {
            this.f482l.setActionBarHideOffset(i10);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to set a non-zero hide offset");
    }

    public void h(ActionBar.d dVar) {
        k(dVar, this.f488r.isEmpty());
    }

    public void h0(boolean z10) {
        if (!z10 || this.f482l.w()) {
            this.J = z10;
            this.f482l.setHideOnContentScrollEnabled(z10);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    public void i(ActionBar.d dVar, int i10) {
        j(dVar, i10, this.f488r.isEmpty());
    }

    public void i0(int i10) {
        this.f484n.v(i10);
    }

    public void j(ActionBar.d dVar, int i10, boolean z10) {
        L0();
        this.f487q.a(dVar, i10, z10);
        I0(dVar, i10);
        if (z10) {
            S(dVar);
        }
    }

    public void j0(CharSequence charSequence) {
        this.f484n.l(charSequence);
    }

    public void k(ActionBar.d dVar, boolean z10) {
        L0();
        this.f487q.b(dVar, z10);
        I0(dVar, this.f488r.size());
        if (z10) {
            S(dVar);
        }
    }

    public void k0(int i10) {
        this.f484n.I(i10);
    }

    public void l0(Drawable drawable) {
        this.f484n.Q(drawable);
    }

    public boolean m() {
        b0 b0Var = this.f484n;
        if (b0Var == null || !b0Var.i()) {
            return false;
        }
        this.f484n.collapseActionView();
        return true;
    }

    public void m0(boolean z10) {
        this.f484n.t(z10);
    }

    public void n(boolean z10) {
        if (z10 != this.f495y) {
            this.f495y = z10;
            int size = this.f496z.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f496z.get(i10).a(z10);
            }
        }
    }

    public void n0(int i10) {
        this.f484n.setIcon(i10);
    }

    public View o() {
        return this.f484n.B();
    }

    public void o0(Drawable drawable) {
        this.f484n.setIcon(drawable);
    }

    public int p() {
        return this.f484n.N();
    }

    public void p0(SpinnerAdapter spinnerAdapter, ActionBar.c cVar) {
        this.f484n.K(spinnerAdapter, new q(cVar));
    }

    public float q() {
        return ViewCompat.R(this.f483m);
    }

    public void q0(int i10) {
        this.f484n.setLogo(i10);
    }

    public int r() {
        return this.f483m.getHeight();
    }

    public void r0(Drawable drawable) {
        this.f484n.D(drawable);
    }

    public int s() {
        return this.f482l.getActionBarHideOffset();
    }

    public void s0(int i10) {
        ActionBarOverlayLayout actionBarOverlayLayout;
        int p10 = this.f484n.p();
        if (p10 == 2) {
            this.f490t = v();
            S((ActionBar.d) null);
            this.f487q.setVisibility(8);
        }
        if (!(p10 == i10 || this.A || (actionBarOverlayLayout = this.f482l) == null)) {
            ViewCompat.v1(actionBarOverlayLayout);
        }
        this.f484n.r(i10);
        boolean z10 = false;
        if (i10 == 2) {
            L0();
            this.f487q.setVisibility(0);
            int i11 = this.f490t;
            if (i11 != -1) {
                t0(i11);
                this.f490t = -1;
            }
        }
        this.f484n.y(i10 == 2 && !this.A);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f482l;
        if (i10 == 2 && !this.A) {
            z10 = true;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z10);
    }

    public int t() {
        int p10 = this.f484n.p();
        if (p10 == 1) {
            return this.f484n.x();
        }
        if (p10 != 2) {
            return 0;
        }
        return this.f488r.size();
    }

    public void t0(int i10) {
        int p10 = this.f484n.p();
        if (p10 == 1) {
            this.f484n.n(i10);
        } else if (p10 == 2) {
            S(this.f488r.get(i10));
        } else {
            throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
        }
    }

    public int u() {
        return this.f484n.p();
    }

    public void u0(boolean z10) {
        i iVar;
        this.I = z10;
        if (!z10 && (iVar = this.H) != null) {
            iVar.a();
        }
    }

    public int v() {
        e eVar;
        int p10 = this.f484n.p();
        if (p10 == 1) {
            return this.f484n.u();
        }
        if (p10 == 2 && (eVar = this.f489s) != null) {
            return eVar.d();
        }
        return -1;
    }

    public void v0(Drawable drawable) {
    }

    public ActionBar.d w() {
        return this.f489s;
    }

    public void w0(Drawable drawable) {
        this.f483m.setStackedBackground(drawable);
    }

    public CharSequence x() {
        return this.f484n.M();
    }

    public void x0(int i10) {
        y0(this.f479i.getString(i10));
    }

    public ActionBar.d y(int i10) {
        return this.f488r.get(i10);
    }

    public void y0(CharSequence charSequence) {
        this.f484n.m(charSequence);
    }

    public int z() {
        return this.f488r.size();
    }

    public void z0(int i10) {
        A0(this.f479i.getString(i10));
    }
}
