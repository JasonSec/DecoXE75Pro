package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.r;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class f extends b implements f.a {

    /* renamed from: c  reason: collision with root package name */
    private Context f634c;

    /* renamed from: d  reason: collision with root package name */
    private ActionBarContextView f635d;

    /* renamed from: e  reason: collision with root package name */
    private b.a f636e;

    /* renamed from: f  reason: collision with root package name */
    private WeakReference<View> f637f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f638g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f639h;

    /* renamed from: i  reason: collision with root package name */
    private androidx.appcompat.view.menu.f f640i;

    public f(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f634c = context;
        this.f635d = actionBarContextView;
        this.f636e = aVar;
        androidx.appcompat.view.menu.f Z = new androidx.appcompat.view.menu.f(actionBarContextView.getContext()).Z(1);
        this.f640i = Z;
        Z.X(this);
        this.f639h = z10;
    }

    public boolean a(@NonNull androidx.appcompat.view.menu.f fVar, @NonNull MenuItem menuItem) {
        return this.f636e.c(this, menuItem);
    }

    public void b(@NonNull androidx.appcompat.view.menu.f fVar) {
        k();
        this.f635d.o();
    }

    public void c() {
        if (!this.f638g) {
            this.f638g = true;
            this.f636e.a(this);
        }
    }

    public View d() {
        WeakReference<View> weakReference = this.f637f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public Menu e() {
        return this.f640i;
    }

    public MenuInflater f() {
        return new h(this.f635d.getContext());
    }

    public CharSequence g() {
        return this.f635d.getSubtitle();
    }

    public CharSequence i() {
        return this.f635d.getTitle();
    }

    public void k() {
        this.f636e.d(this, this.f640i);
    }

    public boolean l() {
        return this.f635d.s();
    }

    public boolean m() {
        return this.f639h;
    }

    public void n(View view) {
        this.f635d.setCustomView(view);
        this.f637f = view != null ? new WeakReference<>(view) : null;
    }

    public void o(int i10) {
        p(this.f634c.getString(i10));
    }

    public void p(CharSequence charSequence) {
        this.f635d.setSubtitle(charSequence);
    }

    public void r(int i10) {
        s(this.f634c.getString(i10));
    }

    public void s(CharSequence charSequence) {
        this.f635d.setTitle(charSequence);
    }

    public void t(boolean z10) {
        super.t(z10);
        this.f635d.setTitleOptional(z10);
    }

    public void u(androidx.appcompat.view.menu.f fVar, boolean z10) {
    }

    public void v(r rVar) {
    }

    public boolean w(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return true;
        }
        new l(this.f635d.getContext(), rVar).l();
        return true;
    }
}
