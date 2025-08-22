package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ViewTreeOnBackPressedDispatcherOwner;
import androidx.annotation.CallSuper;
import androidx.annotation.ContentView;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.a;
import androidx.appcompat.view.b;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.o1;
import androidx.core.app.a5;
import androidx.core.app.y;
import androidx.core.os.m;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c1;
import androidx.lifecycle.e1;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import androidx.savedstate.c;

public class AppCompatActivity extends FragmentActivity implements d, a5.b, a.c {
    private static final String C = "androidx:appcompat";
    private AppCompatDelegate A;
    private Resources B;

    class a implements c.C0137c {
        a() {
        }

        @NonNull
        public Bundle a() {
            Bundle bundle = new Bundle();
            AppCompatActivity.this.V0().Q(bundle);
            return bundle;
        }
    }

    class b implements androidx.activity.contextaware.c {
        b() {
        }

        public void a(@NonNull Context context) {
            AppCompatDelegate V0 = AppCompatActivity.this.V0();
            V0.E();
            V0.M(AppCompatActivity.this.getSavedStateRegistry().b(AppCompatActivity.C));
        }
    }

    public AppCompatActivity() {
        X0();
    }

    @ContentView
    public AppCompatActivity(@LayoutRes int i10) {
        super(i10);
        X0();
    }

    private void X0() {
        getSavedStateRegistry().j(C, new a());
        B(new b());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0026, code lost:
        r0 = getWindow();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean e1(android.view.KeyEvent r3) {
        /*
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 >= r1) goto L_0x003e
            boolean r0 = r3.isCtrlPressed()
            if (r0 != 0) goto L_0x003e
            int r0 = r3.getMetaState()
            boolean r0 = android.view.KeyEvent.metaStateHasNoModifiers(r0)
            if (r0 != 0) goto L_0x003e
            int r0 = r3.getRepeatCount()
            if (r0 != 0) goto L_0x003e
            int r0 = r3.getKeyCode()
            boolean r0 = android.view.KeyEvent.isModifierKey(r0)
            if (r0 != 0) goto L_0x003e
            android.view.Window r0 = r2.getWindow()
            if (r0 == 0) goto L_0x003e
            android.view.View r1 = r0.getDecorView()
            if (r1 == 0) goto L_0x003e
            android.view.View r0 = r0.getDecorView()
            boolean r3 = r0.dispatchKeyShortcutEvent(r3)
            if (r3 == 0) goto L_0x003e
            r3 = 1
            return r3
        L_0x003e:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatActivity.e1(android.view.KeyEvent):boolean");
    }

    private void s0() {
        c1.b(getWindow().getDecorView(), this);
        e1.b(getWindow().getDecorView(), this);
        ViewTreeSavedStateRegistryOwner.b(getWindow().getDecorView(), this);
        ViewTreeOnBackPressedDispatcherOwner.b(getWindow().getDecorView(), this);
    }

    @CallSuper
    public void M(@NonNull androidx.appcompat.view.b bVar) {
    }

    @CallSuper
    public void O(@NonNull androidx.appcompat.view.b bVar) {
    }

    public void S0() {
        V0().F();
    }

    @NonNull
    public AppCompatDelegate V0() {
        if (this.A == null) {
            this.A = AppCompatDelegate.n(this, this);
        }
        return this.A;
    }

    @Nullable
    public ActionBar W0() {
        return V0().C();
    }

    @Nullable
    public androidx.appcompat.view.b Y(@NonNull b.a aVar) {
        return null;
    }

    public void Y0(@NonNull a5 a5Var) {
        a5Var.d(this);
    }

    /* access modifiers changed from: protected */
    public void Z0(@NonNull m mVar) {
    }

    @Nullable
    public a.b a() {
        return V0().w();
    }

    /* access modifiers changed from: protected */
    public void a1(int i10) {
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        s0();
        V0().f(view, layoutParams);
    }

    /* access modifiers changed from: protected */
    public void attachBaseContext(Context context) {
        super.attachBaseContext(V0().m(context));
    }

    public void b1(@NonNull a5 a5Var) {
    }

    @Deprecated
    public void c1() {
    }

    public void closeOptionsMenu() {
        ActionBar W0 = W0();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (W0 == null || !W0.l()) {
            super.closeOptionsMenu();
        }
    }

    public boolean d1() {
        Intent p10 = p();
        if (p10 == null) {
            return false;
        }
        if (n1(p10)) {
            a5 k10 = a5.k(this);
            Y0(k10);
            b1(k10);
            k10.v();
            try {
                androidx.core.app.b.b(this);
                return true;
            } catch (IllegalStateException unused) {
                finish();
                return true;
            }
        } else {
            l1(p10);
            return true;
        }
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ActionBar W0 = W0();
        if (keyCode != 82 || W0 == null || !W0.L(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    public void f1(@Nullable Toolbar toolbar) {
        V0().h0(toolbar);
    }

    public <T extends View> T findViewById(@IdRes int i10) {
        return V0().s(i10);
    }

    @Deprecated
    public void g1(int i10) {
    }

    @NonNull
    public MenuInflater getMenuInflater() {
        return V0().z();
    }

    public Resources getResources() {
        if (this.B == null && o1.d()) {
            this.B = new o1(this, super.getResources());
        }
        Resources resources = this.B;
        return resources == null ? super.getResources() : resources;
    }

    @Deprecated
    public void h1(boolean z10) {
    }

    @Deprecated
    public void i1(boolean z10) {
    }

    public void invalidateOptionsMenu() {
        V0().F();
    }

    @Deprecated
    public void j1(boolean z10) {
    }

    @Nullable
    public androidx.appcompat.view.b k1(@NonNull b.a aVar) {
        return V0().k0(aVar);
    }

    public void l1(@NonNull Intent intent) {
        y.g(this, intent);
    }

    public boolean m1(int i10) {
        return V0().V(i10);
    }

    public boolean n1(@NonNull Intent intent) {
        return y.h(this, intent);
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        V0().L(configuration);
        if (this.B != null) {
            this.B.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    public void onContentChanged() {
        c1();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        V0().N();
    }

    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (e1(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    public final boolean onMenuItemSelected(int i10, @NonNull MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        ActionBar W0 = W0();
        if (menuItem.getItemId() != 16908332 || W0 == null || (W0.p() & 4) == 0) {
            return false;
        }
        return d1();
    }

    public boolean onMenuOpened(int i10, Menu menu) {
        return super.onMenuOpened(i10, menu);
    }

    public void onPanelClosed(int i10, @NonNull Menu menu) {
        super.onPanelClosed(i10, menu);
    }

    /* access modifiers changed from: protected */
    public void onPostCreate(@Nullable Bundle bundle) {
        super.onPostCreate(bundle);
        V0().O(bundle);
    }

    /* access modifiers changed from: protected */
    public void onPostResume() {
        super.onPostResume();
        V0().P();
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        V0().R();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        V0().S();
    }

    /* access modifiers changed from: protected */
    public void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        V0().j0(charSequence);
    }

    public void openOptionsMenu() {
        ActionBar W0 = W0();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (W0 == null || !W0.M()) {
            super.openOptionsMenu();
        }
    }

    @Nullable
    public Intent p() {
        return y.a(this);
    }

    public void setContentView(@LayoutRes int i10) {
        s0();
        V0().Z(i10);
    }

    public void setContentView(View view) {
        s0();
        V0().a0(view);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        s0();
        V0().b0(view, layoutParams);
    }

    public void setTheme(@StyleRes int i10) {
        super.setTheme(i10);
        V0().i0(i10);
    }
}
