package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.l;
import v.b;

abstract class c {

    /* renamed from: l  reason: collision with root package name */
    final Context f793l;

    /* renamed from: m  reason: collision with root package name */
    private l<b, MenuItem> f794m;

    /* renamed from: n  reason: collision with root package name */
    private l<v.c, SubMenu> f795n;

    c(Context context) {
        this.f793l = context;
    }

    /* access modifiers changed from: package-private */
    public final MenuItem e(MenuItem menuItem) {
        if (!(menuItem instanceof b)) {
            return menuItem;
        }
        b bVar = (b) menuItem;
        if (this.f794m == null) {
            this.f794m = new l<>();
        }
        MenuItem menuItem2 = this.f794m.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j jVar = new j(this.f793l, bVar);
        this.f794m.put(bVar, jVar);
        return jVar;
    }

    /* access modifiers changed from: package-private */
    public final SubMenu f(SubMenu subMenu) {
        if (!(subMenu instanceof v.c)) {
            return subMenu;
        }
        v.c cVar = (v.c) subMenu;
        if (this.f795n == null) {
            this.f795n = new l<>();
        }
        SubMenu subMenu2 = this.f795n.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        s sVar = new s(this.f793l, cVar);
        this.f795n.put(cVar, sVar);
        return sVar;
    }

    /* access modifiers changed from: package-private */
    public final void g() {
        l<b, MenuItem> lVar = this.f794m;
        if (lVar != null) {
            lVar.clear();
        }
        l<v.c, SubMenu> lVar2 = this.f795n;
        if (lVar2 != null) {
            lVar2.clear();
        }
    }

    /* access modifiers changed from: package-private */
    public final void h(int i10) {
        if (this.f794m != null) {
            int i11 = 0;
            while (i11 < this.f794m.size()) {
                if (this.f794m.l(i11).getGroupId() == i10) {
                    this.f794m.n(i11);
                    i11--;
                }
                i11++;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final void i(int i10) {
        if (this.f794m != null) {
            for (int i11 = 0; i11 < this.f794m.size(); i11++) {
                if (this.f794m.l(i11).getItemId() == i10) {
                    this.f794m.n(i11);
                    return;
                }
            }
        }
    }
}
