package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import com.tplink.design.extentions.WindowInsetsFrameLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class x1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final DrawerLayout f86325a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final WindowInsetsFrameLayout f86326b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final DrawerLayout f86327c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final NavigationView f86328d;

    private x1(@NonNull DrawerLayout drawerLayout, @NonNull WindowInsetsFrameLayout windowInsetsFrameLayout, @NonNull DrawerLayout drawerLayout2, @NonNull NavigationView navigationView) {
        this.f86325a = drawerLayout;
        this.f86326b = windowInsetsFrameLayout;
        this.f86327c = drawerLayout2;
        this.f86328d = navigationView;
    }

    @NonNull
    public static x1 a(@NonNull View view) {
        int i10 = R.id.dashboard_content;
        WindowInsetsFrameLayout windowInsetsFrameLayout = (WindowInsetsFrameLayout) d.a(view, R.id.dashboard_content);
        if (windowInsetsFrameLayout != null) {
            DrawerLayout drawerLayout = (DrawerLayout) view;
            NavigationView navigationView = (NavigationView) d.a(view, R.id.dashboard_sidebar);
            if (navigationView != null) {
                return new x1(drawerLayout, windowInsetsFrameLayout, drawerLayout, navigationView);
            }
            i10 = R.id.dashboard_sidebar;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_dashboard, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public DrawerLayout getRoot() {
        return this.f86325a;
    }
}
