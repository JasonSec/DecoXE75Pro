package androidx.navigation.ui;

import android.view.MenuItem;
import androidx.navigation.NavController;
import com.google.android.material.navigation.NavigationView;

public final /* synthetic */ class j implements NavigationView.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NavController f12761a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f12762b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ NavigationView f12763c;

    public /* synthetic */ j(NavController navController, boolean z10, NavigationView navigationView) {
        this.f12761a = navController;
        this.f12762b = z10;
        this.f12763c = navigationView;
    }

    public final boolean a(MenuItem menuItem) {
        return p.G(this.f12761a, this.f12762b, this.f12763c, menuItem);
    }
}
