package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.SpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.b0;
import androidx.appcompat.widget.h1;
import androidx.core.util.r;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

class u extends ActionBar {

    /* renamed from: i  reason: collision with root package name */
    final b0 f441i;

    /* renamed from: j  reason: collision with root package name */
    final Window.Callback f442j;

    /* renamed from: k  reason: collision with root package name */
    final AppCompatDelegateImpl.i f443k;

    /* renamed from: l  reason: collision with root package name */
    boolean f444l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f445m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f446n;

    /* renamed from: o  reason: collision with root package name */
    private ArrayList<ActionBar.b> f447o = new ArrayList<>();

    /* renamed from: p  reason: collision with root package name */
    private final Runnable f448p = new a();

    /* renamed from: q  reason: collision with root package name */
    private final Toolbar.h f449q;

    class a implements Runnable {
        a() {
        }

        public void run() {
            u.this.F0();
        }
    }

    class b implements Toolbar.h {
        b() {
        }

        public boolean onMenuItemClick(MenuItem menuItem) {
            return u.this.f442j.onMenuItemSelected(0, menuItem);
        }
    }

    private final class c implements m.a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f452a;

        c() {
        }

        public void b(@NonNull f fVar, boolean z10) {
            if (!this.f452a) {
                this.f452a = true;
                u.this.f441i.A();
                u.this.f442j.onPanelClosed(108, fVar);
                this.f452a = false;
            }
        }

        public boolean c(@NonNull f fVar) {
            u.this.f442j.onMenuOpened(108, fVar);
            return true;
        }
    }

    private final class d implements f.a {
        d() {
        }

        public boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
            return false;
        }

        public void b(@NonNull f fVar) {
            if (u.this.f441i.f()) {
                u.this.f442j.onPanelClosed(108, fVar);
            } else if (u.this.f442j.onPreparePanel(0, (View) null, fVar)) {
                u.this.f442j.onMenuOpened(108, fVar);
            }
        }
    }

    private class e implements AppCompatDelegateImpl.i {
        e() {
        }

        public boolean a(int i10) {
            if (i10 != 0) {
                return false;
            }
            u uVar = u.this;
            if (uVar.f444l) {
                return false;
            }
            uVar.f441i.setMenuPrepared();
            u.this.f444l = true;
            return false;
        }

        public View onCreatePanelView(int i10) {
            if (i10 == 0) {
                return new View(u.this.f441i.getContext());
            }
            return null;
        }
    }

    u(@NonNull Toolbar toolbar, @Nullable CharSequence charSequence, @NonNull Window.Callback callback) {
        b bVar = new b();
        this.f449q = bVar;
        r.l(toolbar);
        h1 h1Var = new h1(toolbar, false);
        this.f441i = h1Var;
        this.f442j = (Window.Callback) r.l(callback);
        h1Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        h1Var.setWindowTitle(charSequence);
        this.f443k = new e();
    }

    private Menu E0() {
        if (!this.f445m) {
            this.f441i.J(new c(), new d());
            this.f445m = true;
        }
        return this.f441i.o();
    }

    public Context A() {
        return this.f441i.getContext();
    }

    public void A0(CharSequence charSequence) {
        this.f441i.setTitle(charSequence);
    }

    public CharSequence B() {
        return this.f441i.getTitle();
    }

    public void B0(CharSequence charSequence) {
        this.f441i.setWindowTitle(charSequence);
    }

    public void C() {
        this.f441i.setVisibility(8);
    }

    public void C0() {
        this.f441i.setVisibility(0);
    }

    public boolean D() {
        this.f441i.s().removeCallbacks(this.f448p);
        ViewCompat.p1(this.f441i.s(), this.f448p);
        return true;
    }

    public boolean F() {
        return this.f441i.getVisibility() == 0;
    }

    /* access modifiers changed from: package-private */
    public void F0() {
        Menu E0 = E0();
        f fVar = E0 instanceof f ? (f) E0 : null;
        if (fVar != null) {
            fVar.m0();
        }
        try {
            E0.clear();
            if (!this.f442j.onCreatePanelMenu(0, E0) || !this.f442j.onPreparePanel(0, (View) null, E0)) {
                E0.clear();
            }
        } finally {
            if (fVar != null) {
                fVar.l0();
            }
        }
    }

    public boolean G() {
        return super.G();
    }

    public ActionBar.d H() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void I(Configuration configuration) {
        super.I(configuration);
    }

    /* access modifiers changed from: package-private */
    public void J() {
        this.f441i.s().removeCallbacks(this.f448p);
    }

    public boolean K(int i10, KeyEvent keyEvent) {
        Menu E0 = E0();
        if (E0 == null) {
            return false;
        }
        boolean z10 = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z10 = false;
        }
        E0.setQwertyMode(z10);
        return E0.performShortcut(i10, keyEvent, 0);
    }

    public boolean L(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            M();
        }
        return true;
    }

    public boolean M() {
        return this.f441i.e();
    }

    public void N() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void O(ActionBar.b bVar) {
        this.f447o.remove(bVar);
    }

    public void P(ActionBar.d dVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void Q(int i10) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public boolean R() {
        ViewGroup s10 = this.f441i.s();
        if (s10 == null || s10.hasFocus()) {
            return false;
        }
        s10.requestFocus();
        return true;
    }

    public void S(ActionBar.d dVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void T(@Nullable Drawable drawable) {
        this.f441i.b(drawable);
    }

    public void U(int i10) {
        V(LayoutInflater.from(this.f441i.getContext()).inflate(i10, this.f441i.s(), false));
    }

    public void V(View view) {
        W(view, new ActionBar.a(-2, -2));
    }

    public void W(View view, ActionBar.a aVar) {
        if (view != null) {
            view.setLayoutParams(aVar);
        }
        this.f441i.O(view);
    }

    public void X(boolean z10) {
    }

    public void Y(boolean z10) {
        a0(z10 ? 4 : 0, 4);
    }

    @SuppressLint({"WrongConstant"})
    public void Z(int i10) {
        a0(i10, -1);
    }

    public void a0(int i10, int i11) {
        this.f441i.k((i10 & i11) | ((~i11) & this.f441i.N()));
    }

    public void b0(boolean z10) {
        a0(z10 ? 16 : 0, 16);
    }

    public void c0(boolean z10) {
        a0(z10 ? 2 : 0, 2);
    }

    public void d0(boolean z10) {
        a0(z10 ? 8 : 0, 8);
    }

    public void e0(boolean z10) {
        a0(z10 ? 1 : 0, 1);
    }

    public void f0(float f10) {
        ViewCompat.N1(this.f441i.s(), f10);
    }

    public void g(ActionBar.b bVar) {
        this.f447o.add(bVar);
    }

    public void h(ActionBar.d dVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void i(ActionBar.d dVar, int i10) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void i0(int i10) {
        this.f441i.v(i10);
    }

    public void j(ActionBar.d dVar, int i10, boolean z10) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void j0(CharSequence charSequence) {
        this.f441i.l(charSequence);
    }

    public void k(ActionBar.d dVar, boolean z10) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void k0(int i10) {
        this.f441i.I(i10);
    }

    public boolean l() {
        return this.f441i.d();
    }

    public void l0(Drawable drawable) {
        this.f441i.Q(drawable);
    }

    public boolean m() {
        if (!this.f441i.i()) {
            return false;
        }
        this.f441i.collapseActionView();
        return true;
    }

    public void m0(boolean z10) {
    }

    public void n(boolean z10) {
        if (z10 != this.f446n) {
            this.f446n = z10;
            int size = this.f447o.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f447o.get(i10).a(z10);
            }
        }
    }

    public void n0(int i10) {
        this.f441i.setIcon(i10);
    }

    public View o() {
        return this.f441i.B();
    }

    public void o0(Drawable drawable) {
        this.f441i.setIcon(drawable);
    }

    public int p() {
        return this.f441i.N();
    }

    public void p0(SpinnerAdapter spinnerAdapter, ActionBar.c cVar) {
        this.f441i.K(spinnerAdapter, new q(cVar));
    }

    public float q() {
        return ViewCompat.R(this.f441i.s());
    }

    public void q0(int i10) {
        this.f441i.setLogo(i10);
    }

    public int r() {
        return this.f441i.getHeight();
    }

    public void r0(Drawable drawable) {
        this.f441i.D(drawable);
    }

    public void s0(int i10) {
        if (i10 != 2) {
            this.f441i.r(i10);
            return;
        }
        throw new IllegalArgumentException("Tabs not supported in this configuration");
    }

    public int t() {
        return 0;
    }

    public void t0(int i10) {
        if (this.f441i.p() == 1) {
            this.f441i.n(i10);
            return;
        }
        throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
    }

    public int u() {
        return 0;
    }

    public void u0(boolean z10) {
    }

    public int v() {
        return -1;
    }

    public void v0(Drawable drawable) {
    }

    public ActionBar.d w() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void w0(Drawable drawable) {
    }

    public CharSequence x() {
        return this.f441i.M();
    }

    public void x0(int i10) {
        b0 b0Var = this.f441i;
        b0Var.m(i10 != 0 ? b0Var.getContext().getText(i10) : null);
    }

    public ActionBar.d y(int i10) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void y0(CharSequence charSequence) {
        this.f441i.m(charSequence);
    }

    public int z() {
        return 0;
    }

    public void z0(int i10) {
        b0 b0Var = this.f441i;
        b0Var.setTitle(i10 != 0 ? b0Var.getContext().getText(i10) : null);
    }
}
