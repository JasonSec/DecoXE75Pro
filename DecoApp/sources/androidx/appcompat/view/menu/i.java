package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.n;
import androidx.core.graphics.drawable.d;
import androidx.core.view.b;
import d.a;
import v.b;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class i implements b {
    private static final String Q = "MenuItemImpl";
    private static final int R = 3;
    private static final int S = 1;
    private static final int T = 2;
    private static final int U = 4;
    private static final int V = 8;
    private static final int W = 16;
    private static final int X = 32;
    static final int Y = 0;
    private Runnable A;
    private MenuItem.OnMenuItemClickListener B;
    private CharSequence C;
    private CharSequence D;
    private ColorStateList E = null;
    private PorterDuff.Mode F = null;
    private boolean G = false;
    private boolean H = false;
    private boolean I = false;
    private int J = 16;
    private int K;
    private View L;
    private androidx.core.view.b M;
    private MenuItem.OnActionExpandListener N;
    private boolean O = false;
    private ContextMenu.ContextMenuInfo P;

    /* renamed from: l  reason: collision with root package name */
    private final int f835l;

    /* renamed from: m  reason: collision with root package name */
    private final int f836m;

    /* renamed from: n  reason: collision with root package name */
    private final int f837n;

    /* renamed from: o  reason: collision with root package name */
    private final int f838o;

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f839p;

    /* renamed from: q  reason: collision with root package name */
    private CharSequence f840q;

    /* renamed from: r  reason: collision with root package name */
    private Intent f841r;

    /* renamed from: s  reason: collision with root package name */
    private char f842s;

    /* renamed from: t  reason: collision with root package name */
    private int f843t = 4096;

    /* renamed from: u  reason: collision with root package name */
    private char f844u;

    /* renamed from: v  reason: collision with root package name */
    private int f845v = 4096;

    /* renamed from: w  reason: collision with root package name */
    private Drawable f846w;

    /* renamed from: x  reason: collision with root package name */
    private int f847x = 0;

    /* renamed from: y  reason: collision with root package name */
    f f848y;

    /* renamed from: z  reason: collision with root package name */
    private r f849z;

    class a implements b.C0079b {
        a() {
        }

        public void onActionProviderVisibilityChanged(boolean z10) {
            i iVar = i.this;
            iVar.f848y.M(iVar);
        }
    }

    i(f fVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f848y = fVar;
        this.f835l = i11;
        this.f836m = i10;
        this.f837n = i12;
        this.f838o = i13;
        this.f839p = charSequence;
        this.K = i14;
    }

    private static void f(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    private Drawable g(Drawable drawable) {
        if (drawable != null && this.I && (this.G || this.H)) {
            drawable = d.r(drawable).mutate();
            if (this.G) {
                d.o(drawable, this.E);
            }
            if (this.H) {
                d.p(drawable, this.F);
            }
            this.I = false;
        }
        return drawable;
    }

    public void A(r rVar) {
        this.f849z = rVar;
        rVar.setHeaderTitle(getTitle());
    }

    /* access modifiers changed from: package-private */
    public boolean B(boolean z10) {
        int i10 = this.J;
        int i11 = (z10 ? 0 : 8) | (i10 & -9);
        this.J = i11;
        return i10 != i11;
    }

    public boolean C() {
        return this.f848y.D();
    }

    /* access modifiers changed from: package-private */
    public boolean D() {
        return this.f848y.K() && j() != 0;
    }

    public boolean E() {
        return (this.K & 4) == 4;
    }

    public androidx.core.view.b a() {
        return this.M;
    }

    public boolean b() {
        return (this.K & 2) == 2;
    }

    @NonNull
    public v.b c(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.M;
        if (bVar2 != null) {
            bVar2.j();
        }
        this.L = null;
        this.M = bVar;
        this.f848y.N(true);
        androidx.core.view.b bVar3 = this.M;
        if (bVar3 != null) {
            bVar3.l(new a());
        }
        return this;
    }

    public boolean collapseActionView() {
        if ((this.K & 8) == 0) {
            return false;
        }
        if (this.L == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.N;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f848y.g(this);
        }
        return false;
    }

    public boolean d() {
        return !b() && !q();
    }

    public void e() {
        this.f848y.L(this);
    }

    public boolean expandActionView() {
        if (!m()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.N;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f848y.n(this);
        }
        return false;
    }

    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    public View getActionView() {
        View view = this.L;
        if (view != null) {
            return view;
        }
        androidx.core.view.b bVar = this.M;
        if (bVar == null) {
            return null;
        }
        View e10 = bVar.e(this);
        this.L = e10;
        return e10;
    }

    public int getAlphabeticModifiers() {
        return this.f845v;
    }

    public char getAlphabeticShortcut() {
        return this.f844u;
    }

    public CharSequence getContentDescription() {
        return this.C;
    }

    public int getGroupId() {
        return this.f836m;
    }

    public Drawable getIcon() {
        Drawable drawable = this.f846w;
        if (drawable != null) {
            return g(drawable);
        }
        if (this.f847x == 0) {
            return null;
        }
        Drawable b10 = e.a.b(this.f848y.x(), this.f847x);
        this.f847x = 0;
        this.f846w = b10;
        return g(b10);
    }

    public ColorStateList getIconTintList() {
        return this.E;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.F;
    }

    public Intent getIntent() {
        return this.f841r;
    }

    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f835l;
    }

    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.P;
    }

    public int getNumericModifiers() {
        return this.f843t;
    }

    public char getNumericShortcut() {
        return this.f842s;
    }

    public int getOrder() {
        return this.f837n;
    }

    public SubMenu getSubMenu() {
        return this.f849z;
    }

    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f839p;
    }

    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f840q;
        return charSequence != null ? charSequence : this.f839p;
    }

    public CharSequence getTooltipText() {
        return this.D;
    }

    /* access modifiers changed from: package-private */
    public Runnable h() {
        return this.A;
    }

    public boolean hasSubMenu() {
        return this.f849z != null;
    }

    public int i() {
        return this.f838o;
    }

    public boolean isActionViewExpanded() {
        return this.O;
    }

    public boolean isCheckable() {
        return (this.J & 1) == 1;
    }

    public boolean isChecked() {
        return (this.J & 2) == 2;
    }

    public boolean isEnabled() {
        return (this.J & 16) != 0;
    }

    public boolean isVisible() {
        androidx.core.view.b bVar = this.M;
        return (bVar == null || !bVar.h()) ? (this.J & 8) == 0 : (this.J & 8) == 0 && this.M.c();
    }

    /* access modifiers changed from: package-private */
    public char j() {
        return this.f848y.J() ? this.f844u : this.f842s;
    }

    /* access modifiers changed from: package-private */
    public String k() {
        int i10;
        char j10 = j();
        if (j10 == 0) {
            return "";
        }
        Resources resources = this.f848y.x().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f848y.x()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(a.k.abc_prepend_shortcut_label));
        }
        int i11 = this.f848y.J() ? this.f845v : this.f843t;
        f(sb2, i11, 65536, resources.getString(a.k.abc_menu_meta_shortcut_label));
        f(sb2, i11, 4096, resources.getString(a.k.abc_menu_ctrl_shortcut_label));
        f(sb2, i11, 2, resources.getString(a.k.abc_menu_alt_shortcut_label));
        f(sb2, i11, 1, resources.getString(a.k.abc_menu_shift_shortcut_label));
        f(sb2, i11, 4, resources.getString(a.k.abc_menu_sym_shortcut_label));
        f(sb2, i11, 8, resources.getString(a.k.abc_menu_function_shortcut_label));
        if (j10 == 8) {
            i10 = a.k.abc_menu_delete_shortcut_label;
        } else if (j10 == 10) {
            i10 = a.k.abc_menu_enter_shortcut_label;
        } else if (j10 != ' ') {
            sb2.append(j10);
            return sb2.toString();
        } else {
            i10 = a.k.abc_menu_space_shortcut_label;
        }
        sb2.append(resources.getString(i10));
        return sb2.toString();
    }

    /* access modifiers changed from: package-private */
    public CharSequence l(n.a aVar) {
        return (aVar == null || !aVar.f()) ? getTitle() : getTitleCondensed();
    }

    public boolean m() {
        androidx.core.view.b bVar;
        if ((this.K & 8) == 0) {
            return false;
        }
        if (this.L == null && (bVar = this.M) != null) {
            this.L = bVar.e(this);
        }
        return this.L != null;
    }

    public boolean n() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.B;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        f fVar = this.f848y;
        if (fVar.i(fVar, this)) {
            return true;
        }
        Runnable runnable = this.A;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f841r != null) {
            try {
                this.f848y.x().startActivity(this.f841r);
                return true;
            } catch (ActivityNotFoundException e10) {
                Log.e(Q, "Can't find activity to handle intent; ignoring", e10);
            }
        }
        androidx.core.view.b bVar = this.M;
        return bVar != null && bVar.f();
    }

    public boolean o() {
        return (this.J & 32) == 32;
    }

    public boolean p() {
        return (this.J & 4) != 0;
    }

    public boolean q() {
        return (this.K & 1) == 1;
    }

    @NonNull
    /* renamed from: r */
    public v.b setActionView(int i10) {
        Context x10 = this.f848y.x();
        setActionView(LayoutInflater.from(x10).inflate(i10, new LinearLayout(x10), false));
        return this;
    }

    @NonNull
    /* renamed from: s */
    public v.b setActionView(View view) {
        int i10;
        this.L = view;
        this.M = null;
        if (view != null && view.getId() == -1 && (i10 = this.f835l) > 0) {
            view.setId(i10);
        }
        this.f848y.L(this);
        return this;
    }

    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f844u == c10) {
            return this;
        }
        this.f844u = Character.toLowerCase(c10);
        this.f848y.N(false);
        return this;
    }

    @NonNull
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f844u == c10 && this.f845v == i10) {
            return this;
        }
        this.f844u = Character.toLowerCase(c10);
        this.f845v = KeyEvent.normalizeMetaState(i10);
        this.f848y.N(false);
        return this;
    }

    public MenuItem setCheckable(boolean z10) {
        int i10 = this.J;
        boolean z11 = z10 | (i10 & true);
        this.J = z11 ? 1 : 0;
        if (i10 != z11) {
            this.f848y.N(false);
        }
        return this;
    }

    public MenuItem setChecked(boolean z10) {
        if ((this.J & 4) != 0) {
            this.f848y.a0(this);
        } else {
            v(z10);
        }
        return this;
    }

    @NonNull
    public v.b setContentDescription(CharSequence charSequence) {
        this.C = charSequence;
        this.f848y.N(false);
        return this;
    }

    public MenuItem setEnabled(boolean z10) {
        this.J = z10 ? this.J | 16 : this.J & -17;
        this.f848y.N(false);
        return this;
    }

    public MenuItem setIcon(int i10) {
        this.f846w = null;
        this.f847x = i10;
        this.I = true;
        this.f848y.N(false);
        return this;
    }

    public MenuItem setIcon(Drawable drawable) {
        this.f847x = 0;
        this.f846w = drawable;
        this.I = true;
        this.f848y.N(false);
        return this;
    }

    @NonNull
    public MenuItem setIconTintList(@Nullable ColorStateList colorStateList) {
        this.E = colorStateList;
        this.G = true;
        this.I = true;
        this.f848y.N(false);
        return this;
    }

    @NonNull
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.F = mode;
        this.H = true;
        this.I = true;
        this.f848y.N(false);
        return this;
    }

    public MenuItem setIntent(Intent intent) {
        this.f841r = intent;
        return this;
    }

    public MenuItem setNumericShortcut(char c10) {
        if (this.f842s == c10) {
            return this;
        }
        this.f842s = c10;
        this.f848y.N(false);
        return this;
    }

    @NonNull
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f842s == c10 && this.f843t == i10) {
            return this;
        }
        this.f842s = c10;
        this.f843t = KeyEvent.normalizeMetaState(i10);
        this.f848y.N(false);
        return this;
    }

    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.N = onActionExpandListener;
        return this;
    }

    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.B = onMenuItemClickListener;
        return this;
    }

    public MenuItem setShortcut(char c10, char c11) {
        this.f842s = c10;
        this.f844u = Character.toLowerCase(c11);
        this.f848y.N(false);
        return this;
    }

    @NonNull
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f842s = c10;
        this.f843t = KeyEvent.normalizeMetaState(i10);
        this.f844u = Character.toLowerCase(c11);
        this.f845v = KeyEvent.normalizeMetaState(i11);
        this.f848y.N(false);
        return this;
    }

    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 == 0 || i11 == 1 || i11 == 2) {
            this.K = i10;
            this.f848y.L(this);
            return;
        }
        throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
    }

    public MenuItem setTitle(int i10) {
        return setTitle((CharSequence) this.f848y.x().getString(i10));
    }

    public MenuItem setTitle(CharSequence charSequence) {
        this.f839p = charSequence;
        this.f848y.N(false);
        r rVar = this.f849z;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f840q = charSequence;
        this.f848y.N(false);
        return this;
    }

    @NonNull
    public v.b setTooltipText(CharSequence charSequence) {
        this.D = charSequence;
        this.f848y.N(false);
        return this;
    }

    public MenuItem setVisible(boolean z10) {
        if (B(z10)) {
            this.f848y.M(this);
        }
        return this;
    }

    public void t(boolean z10) {
        this.O = z10;
        this.f848y.N(false);
    }

    public String toString() {
        CharSequence charSequence = this.f839p;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public MenuItem u(Runnable runnable) {
        this.A = runnable;
        return this;
    }

    /* access modifiers changed from: package-private */
    public void v(boolean z10) {
        int i10 = this.J;
        int i11 = (z10 ? 2 : 0) | (i10 & -3);
        this.J = i11;
        if (i10 != i11) {
            this.f848y.N(false);
        }
    }

    public void w(boolean z10) {
        this.J = (z10 ? 4 : 0) | (this.J & -5);
    }

    public void x(boolean z10) {
        this.J = z10 ? this.J | 32 : this.J & -33;
    }

    /* access modifiers changed from: package-private */
    public void y(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.P = contextMenuInfo;
    }

    @NonNull
    /* renamed from: z */
    public v.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }
}
