package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class z4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f86831a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f86832b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f86833c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final zk f86834d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPMaterialToolBar f86835e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f86836f;

    private z4(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull TPBlankView tPBlankView, @NonNull zk zkVar, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull RecyclerView recyclerView) {
        this.f86831a = coordinatorLayout;
        this.f86832b = appBarLayout;
        this.f86833c = tPBlankView;
        this.f86834d = zkVar;
        this.f86835e = tPMaterialToolBar;
        this.f86836f = recyclerView;
    }

    @NonNull
    public static z4 a(@NonNull View view) {
        int i10 = R.id.app_bar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view, R.id.app_bar);
        if (appBarLayout != null) {
            i10 = R.id.blank_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.blank_view);
            if (tPBlankView != null) {
                i10 = R.id.date_layout;
                View a10 = d.a(view, R.id.date_layout);
                if (a10 != null) {
                    zk a11 = zk.a(a10);
                    i10 = R.id.toolbar;
                    TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view, R.id.toolbar);
                    if (tPMaterialToolBar != null) {
                        i10 = R.id.top_visited_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.top_visited_rv);
                        if (recyclerView != null) {
                            return new z4((CoordinatorLayout) view, appBarLayout, tPBlankView, a11, tPMaterialToolBar, recyclerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_parent_control_insights_history, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f86831a;
    }
}
