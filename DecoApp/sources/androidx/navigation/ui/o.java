package androidx.navigation.ui;

import android.view.MenuItem;
import androidx.navigation.NavController;
import com.google.android.material.navigation.NavigationBarView;

public final /* synthetic */ class o implements NavigationBarView.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NavController f12771a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f12772b;

    public /* synthetic */ o(NavController navController, boolean z10) {
        this.f12771a = navController;
        this.f12772b = z10;
    }

    public final boolean a(MenuItem menuItem) {
        return p.I(this.f12771a, this.f12772b, menuItem);
    }
}
