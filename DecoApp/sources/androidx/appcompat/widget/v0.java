package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.c;
import d.a;

public class v0 extends androidx.core.view.b {

    /* renamed from: k  reason: collision with root package name */
    private static final int f1632k = 4;

    /* renamed from: l  reason: collision with root package name */
    public static final String f1633l = "share_history.xml";

    /* renamed from: e  reason: collision with root package name */
    private int f1634e = 4;

    /* renamed from: f  reason: collision with root package name */
    private final c f1635f = new c();

    /* renamed from: g  reason: collision with root package name */
    final Context f1636g;

    /* renamed from: h  reason: collision with root package name */
    String f1637h = f1633l;

    /* renamed from: i  reason: collision with root package name */
    a f1638i;

    /* renamed from: j  reason: collision with root package name */
    private c.f f1639j;

    public interface a {
        boolean a(v0 v0Var, Intent intent);
    }

    private class b implements c.f {
        b() {
        }

        public boolean a(c cVar, Intent intent) {
            v0 v0Var = v0.this;
            a aVar = v0Var.f1638i;
            if (aVar == null) {
                return false;
            }
            aVar.a(v0Var, intent);
            return false;
        }
    }

    private class c implements MenuItem.OnMenuItemClickListener {
        c() {
        }

        public boolean onMenuItemClick(MenuItem menuItem) {
            v0 v0Var = v0.this;
            Intent b10 = c.d(v0Var.f1636g, v0Var.f1637h).b(menuItem.getItemId());
            if (b10 == null) {
                return true;
            }
            String action = b10.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                v0.this.r(b10);
            }
            v0.this.f1636g.startActivity(b10);
            return true;
        }
    }

    public v0(Context context) {
        super(context);
        this.f1636g = context;
    }

    private void n() {
        if (this.f1638i != null) {
            if (this.f1639j == null) {
                this.f1639j = new b();
            }
            c.d(this.f1636g, this.f1637h).u(this.f1639j);
        }
    }

    public boolean b() {
        return true;
    }

    public View d() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.f1636g);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.setActivityChooserModel(c.d(this.f1636g, this.f1637h));
        }
        TypedValue typedValue = new TypedValue();
        this.f1636g.getTheme().resolveAttribute(a.b.actionModeShareDrawable, typedValue, true);
        activityChooserView.setExpandActivityOverflowButtonDrawable(e.a.b(this.f1636g, typedValue.resourceId));
        activityChooserView.setProvider(this);
        activityChooserView.setDefaultActionButtonContentDescription(a.k.abc_shareactionprovider_share_with_application);
        activityChooserView.setExpandActivityOverflowButtonContentDescription(a.k.abc_shareactionprovider_share_with);
        return activityChooserView;
    }

    public void g(SubMenu subMenu) {
        subMenu.clear();
        c d10 = c.d(this.f1636g, this.f1637h);
        PackageManager packageManager = this.f1636g.getPackageManager();
        int f10 = d10.f();
        int min = Math.min(f10, this.f1634e);
        for (int i10 = 0; i10 < min; i10++) {
            ResolveInfo e10 = d10.e(i10);
            subMenu.add(0, i10, i10, e10.loadLabel(packageManager)).setIcon(e10.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1635f);
        }
        if (min < f10) {
            SubMenu addSubMenu = subMenu.addSubMenu(0, min, min, this.f1636g.getString(a.k.abc_activity_chooser_view_see_all));
            for (int i11 = 0; i11 < f10; i11++) {
                ResolveInfo e11 = d10.e(i11);
                addSubMenu.add(0, i11, i11, e11.loadLabel(packageManager)).setIcon(e11.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1635f);
            }
        }
    }

    public void o(a aVar) {
        this.f1638i = aVar;
        n();
    }

    public void p(String str) {
        this.f1637h = str;
        n();
    }

    public void q(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                r(intent);
            }
        }
        c.d(this.f1636g, this.f1637h).t(intent);
    }

    /* access modifiers changed from: package-private */
    public void r(Intent intent) {
        intent.addFlags(134742016);
    }
}
