package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

public abstract class b {

    /* renamed from: d  reason: collision with root package name */
    private static final String f9772d = "ActionProvider(support)";

    /* renamed from: a  reason: collision with root package name */
    private final Context f9773a;

    /* renamed from: b  reason: collision with root package name */
    private a f9774b;

    /* renamed from: c  reason: collision with root package name */
    private C0079b f9775c;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface a {
        void a(boolean z10);
    }

    /* renamed from: androidx.core.view.b$b  reason: collision with other inner class name */
    public interface C0079b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public b(@NonNull Context context) {
        this.f9773a = context;
    }

    @NonNull
    public Context a() {
        return this.f9773a;
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return true;
    }

    @NonNull
    public abstract View d();

    @NonNull
    public View e(@NonNull MenuItem menuItem) {
        return d();
    }

    public boolean f() {
        return false;
    }

    public void g(@NonNull SubMenu subMenu) {
    }

    public boolean h() {
        return false;
    }

    public void i() {
        if (this.f9775c != null && h()) {
            this.f9775c.onActionProviderVisibilityChanged(c());
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void j() {
        this.f9775c = null;
        this.f9774b = null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void k(@Nullable a aVar) {
        this.f9774b = aVar;
    }

    public void l(@Nullable C0079b bVar) {
        if (!(this.f9775c == null || bVar == null)) {
            Log.w(f9772d, "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f9775c = bVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void m(boolean z10) {
        a aVar = this.f9774b;
        if (aVar != null) {
            aVar.a(z10);
        }
    }
}
