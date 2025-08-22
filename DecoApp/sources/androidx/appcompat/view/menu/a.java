package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.d;
import v.b;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class a implements b {
    private static final int F = 1;
    private static final int G = 2;
    private static final int H = 4;
    private static final int I = 8;
    private static final int J = 16;
    private ColorStateList A = null;
    private PorterDuff.Mode B = null;
    private boolean C = false;
    private boolean D = false;
    private int E = 16;

    /* renamed from: l  reason: collision with root package name */
    private final int f768l;

    /* renamed from: m  reason: collision with root package name */
    private final int f769m;

    /* renamed from: n  reason: collision with root package name */
    private final int f770n;

    /* renamed from: o  reason: collision with root package name */
    private CharSequence f771o;

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f772p;

    /* renamed from: q  reason: collision with root package name */
    private Intent f773q;

    /* renamed from: r  reason: collision with root package name */
    private char f774r;

    /* renamed from: s  reason: collision with root package name */
    private int f775s = 4096;

    /* renamed from: t  reason: collision with root package name */
    private char f776t;

    /* renamed from: u  reason: collision with root package name */
    private int f777u = 4096;

    /* renamed from: v  reason: collision with root package name */
    private Drawable f778v;

    /* renamed from: w  reason: collision with root package name */
    private Context f779w;

    /* renamed from: x  reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f780x;

    /* renamed from: y  reason: collision with root package name */
    private CharSequence f781y;

    /* renamed from: z  reason: collision with root package name */
    private CharSequence f782z;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f779w = context;
        this.f768l = i11;
        this.f769m = i10;
        this.f770n = i13;
        this.f771o = charSequence;
    }

    private void e() {
        Drawable drawable = this.f778v;
        if (drawable == null) {
            return;
        }
        if (this.C || this.D) {
            Drawable r10 = d.r(drawable);
            this.f778v = r10;
            Drawable mutate = r10.mutate();
            this.f778v = mutate;
            if (this.C) {
                d.o(mutate, this.A);
            }
            if (this.D) {
                d.p(this.f778v, this.B);
            }
        }
    }

    public androidx.core.view.b a() {
        return null;
    }

    public boolean b() {
        return true;
    }

    @NonNull
    public b c(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    public boolean collapseActionView() {
        return false;
    }

    public boolean d() {
        return false;
    }

    public boolean expandActionView() {
        return false;
    }

    public boolean f() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f780x;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        Intent intent = this.f773q;
        if (intent == null) {
            return false;
        }
        this.f779w.startActivity(intent);
        return true;
    }

    @NonNull
    /* renamed from: g */
    public b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    public View getActionView() {
        return null;
    }

    public int getAlphabeticModifiers() {
        return this.f777u;
    }

    public char getAlphabeticShortcut() {
        return this.f776t;
    }

    public CharSequence getContentDescription() {
        return this.f781y;
    }

    public int getGroupId() {
        return this.f769m;
    }

    public Drawable getIcon() {
        return this.f778v;
    }

    public ColorStateList getIconTintList() {
        return this.A;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.B;
    }

    public Intent getIntent() {
        return this.f773q;
    }

    public int getItemId() {
        return this.f768l;
    }

    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    public int getNumericModifiers() {
        return this.f775s;
    }

    public char getNumericShortcut() {
        return this.f774r;
    }

    public int getOrder() {
        return this.f770n;
    }

    public SubMenu getSubMenu() {
        return null;
    }

    public CharSequence getTitle() {
        return this.f771o;
    }

    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f772p;
        return charSequence != null ? charSequence : this.f771o;
    }

    public CharSequence getTooltipText() {
        return this.f782z;
    }

    @NonNull
    /* renamed from: h */
    public b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    public boolean hasSubMenu() {
        return false;
    }

    public a i(boolean z10) {
        this.E = (z10 ? 4 : 0) | (this.E & -5);
        return this;
    }

    public boolean isActionViewExpanded() {
        return false;
    }

    public boolean isCheckable() {
        return (this.E & 1) != 0;
    }

    public boolean isChecked() {
        return (this.E & 2) != 0;
    }

    public boolean isEnabled() {
        return (this.E & 16) != 0;
    }

    public boolean isVisible() {
        return (this.E & 8) == 0;
    }

    @NonNull
    /* renamed from: j */
    public b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    public MenuItem setAlphabeticShortcut(char c10) {
        this.f776t = Character.toLowerCase(c10);
        return this;
    }

    @NonNull
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f776t = Character.toLowerCase(c10);
        this.f777u = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    public MenuItem setCheckable(boolean z10) {
        this.E = z10 | (this.E & true) ? 1 : 0;
        return this;
    }

    public MenuItem setChecked(boolean z10) {
        this.E = (z10 ? 2 : 0) | (this.E & -3);
        return this;
    }

    @NonNull
    public b setContentDescription(CharSequence charSequence) {
        this.f781y = charSequence;
        return this;
    }

    public MenuItem setEnabled(boolean z10) {
        this.E = (z10 ? 16 : 0) | (this.E & -17);
        return this;
    }

    public MenuItem setIcon(int i10) {
        this.f778v = ContextCompat.getDrawable(this.f779w, i10);
        e();
        return this;
    }

    public MenuItem setIcon(Drawable drawable) {
        this.f778v = drawable;
        e();
        return this;
    }

    @NonNull
    public MenuItem setIconTintList(@Nullable ColorStateList colorStateList) {
        this.A = colorStateList;
        this.C = true;
        e();
        return this;
    }

    @NonNull
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.B = mode;
        this.D = true;
        e();
        return this;
    }

    public MenuItem setIntent(Intent intent) {
        this.f773q = intent;
        return this;
    }

    public MenuItem setNumericShortcut(char c10) {
        this.f774r = c10;
        return this;
    }

    @NonNull
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f774r = c10;
        this.f775s = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f780x = onMenuItemClickListener;
        return this;
    }

    public MenuItem setShortcut(char c10, char c11) {
        this.f774r = c10;
        this.f776t = Character.toLowerCase(c11);
        return this;
    }

    @NonNull
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f774r = c10;
        this.f775s = KeyEvent.normalizeMetaState(i10);
        this.f776t = Character.toLowerCase(c11);
        this.f777u = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    public void setShowAsAction(int i10) {
    }

    public MenuItem setTitle(int i10) {
        this.f771o = this.f779w.getResources().getString(i10);
        return this;
    }

    public MenuItem setTitle(CharSequence charSequence) {
        this.f771o = charSequence;
        return this;
    }

    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f772p = charSequence;
        return this;
    }

    @NonNull
    public b setTooltipText(CharSequence charSequence) {
        this.f782z = charSequence;
        return this;
    }

    public MenuItem setVisible(boolean z10) {
        int i10 = 8;
        int i11 = this.E & 8;
        if (z10) {
            i10 = 0;
        }
        this.E = i11 | i10;
        return this;
    }
}
