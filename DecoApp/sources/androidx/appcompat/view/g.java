package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.o;
import androidx.collection.l;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class g extends ActionMode {

    /* renamed from: a  reason: collision with root package name */
    final Context f641a;

    /* renamed from: b  reason: collision with root package name */
    final b f642b;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static class a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final ActionMode.Callback f643a;

        /* renamed from: b  reason: collision with root package name */
        final Context f644b;

        /* renamed from: c  reason: collision with root package name */
        final ArrayList<g> f645c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        final l<Menu, Menu> f646d = new l<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f644b = context;
            this.f643a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = this.f646d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            o oVar = new o(this.f644b, (v.a) menu);
            this.f646d.put(menu, oVar);
            return oVar;
        }

        public void a(b bVar) {
            this.f643a.onDestroyActionMode(e(bVar));
        }

        public boolean b(b bVar, Menu menu) {
            return this.f643a.onCreateActionMode(e(bVar), f(menu));
        }

        public boolean c(b bVar, MenuItem menuItem) {
            return this.f643a.onActionItemClicked(e(bVar), new j(this.f644b, (v.b) menuItem));
        }

        public boolean d(b bVar, Menu menu) {
            return this.f643a.onPrepareActionMode(e(bVar), f(menu));
        }

        public ActionMode e(b bVar) {
            int size = this.f645c.size();
            for (int i10 = 0; i10 < size; i10++) {
                g gVar = this.f645c.get(i10);
                if (gVar != null && gVar.f642b == bVar) {
                    return gVar;
                }
            }
            g gVar2 = new g(this.f644b, bVar);
            this.f645c.add(gVar2);
            return gVar2;
        }
    }

    public g(Context context, b bVar) {
        this.f641a = context;
        this.f642b = bVar;
    }

    public void finish() {
        this.f642b.c();
    }

    public View getCustomView() {
        return this.f642b.d();
    }

    public Menu getMenu() {
        return new o(this.f641a, (v.a) this.f642b.e());
    }

    public MenuInflater getMenuInflater() {
        return this.f642b.f();
    }

    public CharSequence getSubtitle() {
        return this.f642b.g();
    }

    public Object getTag() {
        return this.f642b.h();
    }

    public CharSequence getTitle() {
        return this.f642b.i();
    }

    public boolean getTitleOptionalHint() {
        return this.f642b.j();
    }

    public void invalidate() {
        this.f642b.k();
    }

    public boolean isTitleOptional() {
        return this.f642b.l();
    }

    public void setCustomView(View view) {
        this.f642b.n(view);
    }

    public void setSubtitle(int i10) {
        this.f642b.o(i10);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f642b.p(charSequence);
    }

    public void setTag(Object obj) {
        this.f642b.q(obj);
    }

    public void setTitle(int i10) {
        this.f642b.r(i10);
    }

    public void setTitle(CharSequence charSequence) {
        this.f642b.s(charSequence);
    }

    public void setTitleOptionalHint(boolean z10) {
        this.f642b.t(z10);
    }
}
