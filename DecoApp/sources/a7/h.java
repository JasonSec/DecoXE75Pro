package a7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.design.c;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.topbar.TPMaterialToolBar;
import t1.c;
import t1.d;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final AppBarLayout f22379a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f22380b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f22381c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPMaterialToolBar f22382d;

    private h(@NonNull AppBarLayout appBarLayout, @NonNull AppBarLayout appBarLayout2, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull TPMaterialToolBar tPMaterialToolBar) {
        this.f22379a = appBarLayout;
        this.f22380b = appBarLayout2;
        this.f22381c = tPCollapsingToolbarLayout;
        this.f22382d = tPMaterialToolBar;
    }

    @NonNull
    public static h a(@NonNull View view) {
        AppBarLayout appBarLayout = (AppBarLayout) view;
        int i10 = c.g.collapsing_toolbar;
        TPCollapsingToolbarLayout tPCollapsingToolbarLayout = (TPCollapsingToolbarLayout) d.a(view, i10);
        if (tPCollapsingToolbarLayout != null) {
            i10 = c.g.toolbar;
            TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view, i10);
            if (tPMaterialToolBar != null) {
                return new h(appBarLayout, appBarLayout, tPCollapsingToolbarLayout, tPMaterialToolBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.h.mp_toolbar_collapsing, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public AppBarLayout getRoot() {
        return this.f22379a;
    }
}
