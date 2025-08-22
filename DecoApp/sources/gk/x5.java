package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.layout.TPView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class x5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f86351a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f86352b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Layer f86353c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f86354d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final View f86355e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPLoadingIndicator f86356f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f86357g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPRefreshLayout f86358h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPView f86359i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final CoordinatorLayout f86360j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f86361k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f86362l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f86363m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Button f86364n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ConstraintLayout f86365o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPMaterialToolBar f86366p;

    private x5(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull Layer layer, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull View view, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull RecyclerView recyclerView, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull TPView tPView, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull Button button, @NonNull ConstraintLayout constraintLayout, @NonNull TPMaterialToolBar tPMaterialToolBar) {
        this.f86351a = coordinatorLayout;
        this.f86352b = appBarLayout;
        this.f86353c = layer;
        this.f86354d = tPCollapsingToolbarLayout;
        this.f86355e = view;
        this.f86356f = tPLoadingIndicator;
        this.f86357g = recyclerView;
        this.f86358h = tPRefreshLayout;
        this.f86359i = tPView;
        this.f86360j = coordinatorLayout2;
        this.f86361k = textView;
        this.f86362l = textView2;
        this.f86363m = imageView;
        this.f86364n = button;
        this.f86365o = constraintLayout;
        this.f86366p = tPMaterialToolBar;
    }

    @NonNull
    public static x5 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, R.id.appbar);
        if (appBarLayout != null) {
            i10 = R.id.cl_security_protected;
            Layer layer = (Layer) d.a(view2, R.id.cl_security_protected);
            if (layer != null) {
                i10 = R.id.collapse_tl;
                TPCollapsingToolbarLayout tPCollapsingToolbarLayout = (TPCollapsingToolbarLayout) d.a(view2, R.id.collapse_tl);
                if (tPCollapsingToolbarLayout != null) {
                    i10 = R.id.help_view;
                    View a10 = d.a(view2, R.id.help_view);
                    if (a10 != null) {
                        i10 = R.id.loading_indicator;
                        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, R.id.loading_indicator);
                        if (tPLoadingIndicator != null) {
                            i10 = R.id.recyclerView;
                            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.recyclerView);
                            if (recyclerView != null) {
                                i10 = R.id.refresh_lv;
                                TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view2, R.id.refresh_lv);
                                if (tPRefreshLayout != null) {
                                    i10 = R.id.security_bg_iv;
                                    TPView tPView = (TPView) d.a(view2, R.id.security_bg_iv);
                                    if (tPView != null) {
                                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view2;
                                        i10 = R.id.security_protected_tips_tv;
                                        TextView textView = (TextView) d.a(view2, R.id.security_protected_tips_tv);
                                        if (textView != null) {
                                            i10 = R.id.security_protected_tv;
                                            TextView textView2 = (TextView) d.a(view2, R.id.security_protected_tv);
                                            if (textView2 != null) {
                                                i10 = R.id.security_protection_iv;
                                                ImageView imageView = (ImageView) d.a(view2, R.id.security_protection_iv);
                                                if (imageView != null) {
                                                    i10 = R.id.security_service_start;
                                                    Button button = (Button) d.a(view2, R.id.security_service_start);
                                                    if (button != null) {
                                                        i10 = R.id.security_shield_cl;
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.security_shield_cl);
                                                        if (constraintLayout != null) {
                                                            i10 = R.id.toolbar;
                                                            TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, R.id.toolbar);
                                                            if (tPMaterialToolBar != null) {
                                                                return new x5(coordinatorLayout, appBarLayout, layer, tPCollapsingToolbarLayout, a10, tPLoadingIndicator, recyclerView, tPRefreshLayout, tPView, coordinatorLayout, textView, textView2, imageView, button, constraintLayout, tPMaterialToolBar);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_security_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f86351a;
    }
}
