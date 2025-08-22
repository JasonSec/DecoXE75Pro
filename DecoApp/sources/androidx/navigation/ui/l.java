package androidx.navigation.ui;

import android.view.MenuItem;
import androidx.navigation.NavController;
import com.google.android.material.navigation.NavigationBarView;

public final /* synthetic */ class l implements NavigationBarView.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NavController f12766a;

    public /* synthetic */ l(NavController navController) {
        this.f12766a = navController;
    }

    public final boolean a(MenuItem menuItem) {
        return p.H(this.f12766a, menuItem);
    }
}
