package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class r extends f implements SubMenu {
    private f Q;
    private i R;

    public r(Context context, f fVar, i iVar) {
        super(context);
        this.Q = fVar;
        this.R = iVar;
    }

    public f G() {
        return this.Q.G();
    }

    public boolean I() {
        return this.Q.I();
    }

    public boolean J() {
        return this.Q.J();
    }

    public boolean K() {
        return this.Q.K();
    }

    public void X(f.a aVar) {
        this.Q.X(aVar);
    }

    public boolean g(i iVar) {
        return this.Q.g(iVar);
    }

    public MenuItem getItem() {
        return this.R;
    }

    /* access modifiers changed from: package-private */
    public boolean i(@NonNull f fVar, @NonNull MenuItem menuItem) {
        return super.i(fVar, menuItem) || this.Q.i(fVar, menuItem);
    }

    public void j0(boolean z10) {
        this.Q.j0(z10);
    }

    public boolean n(i iVar) {
        return this.Q.n(iVar);
    }

    public Menu n0() {
        return this.Q;
    }

    public void setGroupDividerEnabled(boolean z10) {
        this.Q.setGroupDividerEnabled(z10);
    }

    public SubMenu setHeaderIcon(int i10) {
        return (SubMenu) super.b0(i10);
    }

    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.c0(drawable);
    }

    public SubMenu setHeaderTitle(int i10) {
        return (SubMenu) super.e0(i10);
    }

    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.f0(charSequence);
    }

    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.g0(view);
    }

    public SubMenu setIcon(int i10) {
        this.R.setIcon(i10);
        return this;
    }

    public SubMenu setIcon(Drawable drawable) {
        this.R.setIcon(drawable);
        return this;
    }

    public void setQwertyMode(boolean z10) {
        this.Q.setQwertyMode(z10);
    }

    public String w() {
        i iVar = this.R;
        int itemId = iVar != null ? iVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.w() + ":" + itemId;
    }
}
