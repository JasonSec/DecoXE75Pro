package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.b;
import java.lang.reflect.Method;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class j extends c implements MenuItem {

    /* renamed from: q  reason: collision with root package name */
    static final String f851q = "MenuItemWrapper";

    /* renamed from: o  reason: collision with root package name */
    private final v.b f852o;

    /* renamed from: p  reason: collision with root package name */
    private Method f853p;

    private class a extends androidx.core.view.b {

        /* renamed from: e  reason: collision with root package name */
        final ActionProvider f854e;

        a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f854e = actionProvider;
        }

        public boolean b() {
            return this.f854e.hasSubMenu();
        }

        public View d() {
            return this.f854e.onCreateActionView();
        }

        public boolean f() {
            return this.f854e.onPerformDefaultAction();
        }

        public void g(SubMenu subMenu) {
            this.f854e.onPrepareSubMenu(j.this.f(subMenu));
        }
    }

    @RequiresApi(16)
    private class b extends a implements ActionProvider.VisibilityListener {

        /* renamed from: g  reason: collision with root package name */
        private b.C0079b f856g;

        b(Context context, ActionProvider actionProvider) {
            super(context, actionProvider);
        }

        public boolean c() {
            return this.f854e.isVisible();
        }

        public View e(MenuItem menuItem) {
            return this.f854e.onCreateActionView(menuItem);
        }

        public boolean h() {
            return this.f854e.overridesItemVisibility();
        }

        public void i() {
            this.f854e.refreshVisibility();
        }

        public void l(b.C0079b bVar) {
            this.f856g = bVar;
            this.f854e.setVisibilityListener(bVar != null ? this : null);
        }

        public void onActionProviderVisibilityChanged(boolean z10) {
            b.C0079b bVar = this.f856g;
            if (bVar != null) {
                bVar.onActionProviderVisibilityChanged(z10);
            }
        }
    }

    static class c extends FrameLayout implements androidx.appcompat.view.c {

        /* renamed from: a  reason: collision with root package name */
        final CollapsibleActionView f858a;

        c(View view) {
            super(view.getContext());
            this.f858a = (CollapsibleActionView) view;
            addView(view);
        }

        /* access modifiers changed from: package-private */
        public View a() {
            return (View) this.f858a;
        }

        public void b() {
            this.f858a.onActionViewExpanded();
        }

        public void e() {
            this.f858a.onActionViewCollapsed();
        }
    }

    private class d implements MenuItem.OnActionExpandListener {

        /* renamed from: a  reason: collision with root package name */
        private final MenuItem.OnActionExpandListener f859a;

        d(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f859a = onActionExpandListener;
        }

        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f859a.onMenuItemActionCollapse(j.this.e(menuItem));
        }

        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f859a.onMenuItemActionExpand(j.this.e(menuItem));
        }
    }

    private class e implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a  reason: collision with root package name */
        private final MenuItem.OnMenuItemClickListener f861a;

        e(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f861a = onMenuItemClickListener;
        }

        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f861a.onMenuItemClick(j.this.e(menuItem));
        }
    }

    public j(Context context, v.b bVar) {
        super(context);
        if (bVar != null) {
            this.f852o = bVar;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    public boolean collapseActionView() {
        return this.f852o.collapseActionView();
    }

    public boolean expandActionView() {
        return this.f852o.expandActionView();
    }

    public ActionProvider getActionProvider() {
        androidx.core.view.b a10 = this.f852o.a();
        if (a10 instanceof a) {
            return ((a) a10).f854e;
        }
        return null;
    }

    public View getActionView() {
        View actionView = this.f852o.getActionView();
        return actionView instanceof c ? ((c) actionView).a() : actionView;
    }

    public int getAlphabeticModifiers() {
        return this.f852o.getAlphabeticModifiers();
    }

    public char getAlphabeticShortcut() {
        return this.f852o.getAlphabeticShortcut();
    }

    public CharSequence getContentDescription() {
        return this.f852o.getContentDescription();
    }

    public int getGroupId() {
        return this.f852o.getGroupId();
    }

    public Drawable getIcon() {
        return this.f852o.getIcon();
    }

    public ColorStateList getIconTintList() {
        return this.f852o.getIconTintList();
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f852o.getIconTintMode();
    }

    public Intent getIntent() {
        return this.f852o.getIntent();
    }

    public int getItemId() {
        return this.f852o.getItemId();
    }

    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f852o.getMenuInfo();
    }

    public int getNumericModifiers() {
        return this.f852o.getNumericModifiers();
    }

    public char getNumericShortcut() {
        return this.f852o.getNumericShortcut();
    }

    public int getOrder() {
        return this.f852o.getOrder();
    }

    public SubMenu getSubMenu() {
        return f(this.f852o.getSubMenu());
    }

    public CharSequence getTitle() {
        return this.f852o.getTitle();
    }

    public CharSequence getTitleCondensed() {
        return this.f852o.getTitleCondensed();
    }

    public CharSequence getTooltipText() {
        return this.f852o.getTooltipText();
    }

    public boolean hasSubMenu() {
        return this.f852o.hasSubMenu();
    }

    public boolean isActionViewExpanded() {
        return this.f852o.isActionViewExpanded();
    }

    public boolean isCheckable() {
        return this.f852o.isCheckable();
    }

    public boolean isChecked() {
        return this.f852o.isChecked();
    }

    public boolean isEnabled() {
        return this.f852o.isEnabled();
    }

    public boolean isVisible() {
        return this.f852o.isVisible();
    }

    public void j(boolean z10) {
        try {
            if (this.f853p == null) {
                this.f853p = this.f852o.getClass().getDeclaredMethod("setExclusiveCheckable", new Class[]{Boolean.TYPE});
            }
            this.f853p.invoke(this.f852o, new Object[]{Boolean.valueOf(z10)});
        } catch (Exception e10) {
            Log.w(f851q, "Error while calling setExclusiveCheckable", e10);
        }
    }

    public MenuItem setActionProvider(ActionProvider actionProvider) {
        b bVar = new b(this.f793l, actionProvider);
        v.b bVar2 = this.f852o;
        if (actionProvider == null) {
            bVar = null;
        }
        bVar2.c(bVar);
        return this;
    }

    public MenuItem setActionView(int i10) {
        this.f852o.setActionView(i10);
        View actionView = this.f852o.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f852o.setActionView((View) new c(actionView));
        }
        return this;
    }

    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new c(view);
        }
        this.f852o.setActionView(view);
        return this;
    }

    public MenuItem setAlphabeticShortcut(char c10) {
        this.f852o.setAlphabeticShortcut(c10);
        return this;
    }

    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f852o.setAlphabeticShortcut(c10, i10);
        return this;
    }

    public MenuItem setCheckable(boolean z10) {
        this.f852o.setCheckable(z10);
        return this;
    }

    public MenuItem setChecked(boolean z10) {
        this.f852o.setChecked(z10);
        return this;
    }

    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f852o.setContentDescription(charSequence);
        return this;
    }

    public MenuItem setEnabled(boolean z10) {
        this.f852o.setEnabled(z10);
        return this;
    }

    public MenuItem setIcon(int i10) {
        this.f852o.setIcon(i10);
        return this;
    }

    public MenuItem setIcon(Drawable drawable) {
        this.f852o.setIcon(drawable);
        return this;
    }

    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f852o.setIconTintList(colorStateList);
        return this;
    }

    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f852o.setIconTintMode(mode);
        return this;
    }

    public MenuItem setIntent(Intent intent) {
        this.f852o.setIntent(intent);
        return this;
    }

    public MenuItem setNumericShortcut(char c10) {
        this.f852o.setNumericShortcut(c10);
        return this;
    }

    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f852o.setNumericShortcut(c10, i10);
        return this;
    }

    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f852o.setOnActionExpandListener(onActionExpandListener != null ? new d(onActionExpandListener) : null);
        return this;
    }

    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f852o.setOnMenuItemClickListener(onMenuItemClickListener != null ? new e(onMenuItemClickListener) : null);
        return this;
    }

    public MenuItem setShortcut(char c10, char c11) {
        this.f852o.setShortcut(c10, c11);
        return this;
    }

    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f852o.setShortcut(c10, c11, i10, i11);
        return this;
    }

    public void setShowAsAction(int i10) {
        this.f852o.setShowAsAction(i10);
    }

    public MenuItem setShowAsActionFlags(int i10) {
        this.f852o.setShowAsActionFlags(i10);
        return this;
    }

    public MenuItem setTitle(int i10) {
        this.f852o.setTitle(i10);
        return this;
    }

    public MenuItem setTitle(CharSequence charSequence) {
        this.f852o.setTitle(charSequence);
        return this;
    }

    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f852o.setTitleCondensed(charSequence);
        return this;
    }

    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f852o.setTooltipText(charSequence);
        return this;
    }

    public MenuItem setVisible(boolean z10) {
        return this.f852o.setVisible(z10);
    }
}
