package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.h;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.p;
import d.a;

public class q0 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1573a;

    /* renamed from: b  reason: collision with root package name */
    private final f f1574b;

    /* renamed from: c  reason: collision with root package name */
    private final View f1575c;

    /* renamed from: d  reason: collision with root package name */
    final l f1576d;

    /* renamed from: e  reason: collision with root package name */
    e f1577e;

    /* renamed from: f  reason: collision with root package name */
    d f1578f;

    /* renamed from: g  reason: collision with root package name */
    private View.OnTouchListener f1579g;

    class a implements f.a {
        a() {
        }

        public boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
            e eVar = q0.this.f1577e;
            if (eVar != null) {
                return eVar.onMenuItemClick(menuItem);
            }
            return false;
        }

        public void b(@NonNull f fVar) {
        }
    }

    class b implements PopupWindow.OnDismissListener {
        b() {
        }

        public void onDismiss() {
            q0 q0Var = q0.this;
            d dVar = q0Var.f1578f;
            if (dVar != null) {
                dVar.a(q0Var);
            }
        }
    }

    class c extends l0 {
        c(View view) {
            super(view);
        }

        public p b() {
            return q0.this.f1576d.e();
        }

        /* access modifiers changed from: protected */
        public boolean c() {
            q0.this.l();
            return true;
        }

        /* access modifiers changed from: protected */
        public boolean d() {
            q0.this.a();
            return true;
        }
    }

    public interface d {
        void a(q0 q0Var);
    }

    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public q0(@NonNull Context context, @NonNull View view) {
        this(context, view, 0);
    }

    public q0(@NonNull Context context, @NonNull View view, int i10) {
        this(context, view, i10, a.b.popupMenuStyle, 0);
    }

    public q0(@NonNull Context context, @NonNull View view, int i10, @AttrRes int i11, @StyleRes int i12) {
        this.f1573a = context;
        this.f1575c = view;
        f fVar = new f(context);
        this.f1574b = fVar;
        fVar.X(new a());
        l lVar = new l(context, fVar, view, false, i11, i12);
        this.f1576d = lVar;
        lVar.j(i10);
        lVar.k(new b());
    }

    public void a() {
        this.f1576d.dismiss();
    }

    @NonNull
    public View.OnTouchListener b() {
        if (this.f1579g == null) {
            this.f1579g = new c(this.f1575c);
        }
        return this.f1579g;
    }

    public int c() {
        return this.f1576d.c();
    }

    @NonNull
    public Menu d() {
        return this.f1574b;
    }

    @NonNull
    public MenuInflater e() {
        return new h(this.f1573a);
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ListView f() {
        if (!this.f1576d.f()) {
            return null;
        }
        return this.f1576d.d();
    }

    public void g(@MenuRes int i10) {
        e().inflate(i10, this.f1574b);
    }

    public void h(boolean z10) {
        this.f1576d.i(z10);
    }

    public void i(int i10) {
        this.f1576d.j(i10);
    }

    public void j(@Nullable d dVar) {
        this.f1578f = dVar;
    }

    public void k(@Nullable e eVar) {
        this.f1577e = eVar;
    }

    public void l() {
        this.f1576d.l();
    }
}
