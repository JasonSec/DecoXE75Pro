package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.RestrictTo;
import v.c;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
class s extends o implements SubMenu {

    /* renamed from: p  reason: collision with root package name */
    private final c f902p;

    s(Context context, c cVar) {
        super(context, cVar);
        this.f902p = cVar;
    }

    public void clearHeader() {
        this.f902p.clearHeader();
    }

    public MenuItem getItem() {
        return e(this.f902p.getItem());
    }

    public SubMenu setHeaderIcon(int i10) {
        this.f902p.setHeaderIcon(i10);
        return this;
    }

    public SubMenu setHeaderIcon(Drawable drawable) {
        this.f902p.setHeaderIcon(drawable);
        return this;
    }

    public SubMenu setHeaderTitle(int i10) {
        this.f902p.setHeaderTitle(i10);
        return this;
    }

    public SubMenu setHeaderTitle(CharSequence charSequence) {
        this.f902p.setHeaderTitle(charSequence);
        return this;
    }

    public SubMenu setHeaderView(View view) {
        this.f902p.setHeaderView(view);
        return this;
    }

    public SubMenu setIcon(int i10) {
        this.f902p.setIcon(i10);
        return this;
    }

    public SubMenu setIcon(Drawable drawable) {
        this.f902p.setIcon(drawable);
        return this;
    }
}
