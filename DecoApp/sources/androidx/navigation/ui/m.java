package androidx.navigation.ui;

import android.view.MenuItem;
import androidx.navigation.NavController;
import com.google.android.material.navigation.NavigationView;

public final /* synthetic */ class m implements NavigationView.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NavController f12767a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NavigationView f12768b;

    public /* synthetic */ m(NavController navController, NavigationView navigationView) {
        this.f12767a = navController;
        this.f12768b = navigationView;
    }

    public final boolean a(MenuItem menuItem) {
        return p.F(this.f12767a, this.f12768b, menuItem);
    }
}
