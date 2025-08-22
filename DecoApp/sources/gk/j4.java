package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.layout.TPView;
import com.tplink.design.tablayout.TPTabLayout;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class j4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f82824a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f82825b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f82826c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPView f82827d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f82828e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f82829f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final FrameLayout f82830g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final FrameLayout f82831h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final FrameLayout f82832i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPBlankView f82833j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f82834k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f82835l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f82836m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f82837n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final CoordinatorLayout f82838o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final NestedScrollView f82839p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTabLayout f82840q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPMaterialToolBar f82841r;

    private j4(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull ConstraintLayout constraintLayout, @NonNull TPView tPView, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3, @NonNull TPBlankView tPBlankView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull NestedScrollView nestedScrollView, @NonNull TPTabLayout tPTabLayout, @NonNull TPMaterialToolBar tPMaterialToolBar) {
        this.f82824a = coordinatorLayout;
        this.f82825b = appBarLayout;
        this.f82826c = constraintLayout;
        this.f82827d = tPView;
        this.f82828e = tPCollapsingToolbarLayout;
        this.f82829f = constraintLayout2;
        this.f82830g = frameLayout;
        this.f82831h = frameLayout2;
        this.f82832i = frameLayout3;
        this.f82833j = tPBlankView;
        this.f82834k = textView;
        this.f82835l = textView2;
        this.f82836m = textView3;
        this.f82837n = tPConstraintCardView;
        this.f82838o = coordinatorLayout2;
        this.f82839p = nestedScrollView;
        this.f82840q = tPTabLayout;
        this.f82841r = tPMaterialToolBar;
    }

    @NonNull
    public static j4 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, R.id.appbar);
        if (appBarLayout != null) {
            i10 = R.id.cl_content;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.cl_content);
            if (constraintLayout != null) {
                i10 = R.id.collapsing_bg_iv;
                TPView tPView = (TPView) d.a(view2, R.id.collapsing_bg_iv);
                if (tPView != null) {
                    i10 = R.id.collapsing_layout;
                    TPCollapsingToolbarLayout tPCollapsingToolbarLayout = (TPCollapsingToolbarLayout) d.a(view2, R.id.collapsing_layout);
                    if (tPCollapsingToolbarLayout != null) {
                        i10 = R.id.date_layout;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.date_layout);
                        if (constraintLayout2 != null) {
                            i10 = R.id.fragment_parent_control;
                            FrameLayout frameLayout = (FrameLayout) d.a(view2, R.id.fragment_parent_control);
                            if (frameLayout != null) {
                                i10 = R.id.fragment_protection;
                                FrameLayout frameLayout2 = (FrameLayout) d.a(view2, R.id.fragment_protection);
                                if (frameLayout2 != null) {
                                    i10 = R.id.fragment_smart;
                                    FrameLayout frameLayout3 = (FrameLayout) d.a(view2, R.id.fragment_smart);
                                    if (frameLayout3 != null) {
                                        i10 = R.id.layout_report_empty;
                                        TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.layout_report_empty);
                                        if (tPBlankView != null) {
                                            i10 = R.id.monthly_period_select;
                                            TextView textView = (TextView) d.a(view2, R.id.monthly_period_select);
                                            if (textView != null) {
                                                i10 = R.id.monthly_period_select_top;
                                                TextView textView2 = (TextView) d.a(view2, R.id.monthly_period_select_top);
                                                if (textView2 != null) {
                                                    i10 = R.id.monthly_year_tv;
                                                    TextView textView3 = (TextView) d.a(view2, R.id.monthly_year_tv);
                                                    if (textView3 != null) {
                                                        i10 = R.id.rating_container;
                                                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.rating_container);
                                                        if (tPConstraintCardView != null) {
                                                            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view2;
                                                            i10 = R.id.scroll_view;
                                                            NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.scroll_view);
                                                            if (nestedScrollView != null) {
                                                                i10 = R.id.tab;
                                                                TPTabLayout tPTabLayout = (TPTabLayout) d.a(view2, R.id.tab);
                                                                if (tPTabLayout != null) {
                                                                    i10 = R.id.toolbar;
                                                                    TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, R.id.toolbar);
                                                                    if (tPMaterialToolBar != null) {
                                                                        return new j4(coordinatorLayout, appBarLayout, constraintLayout, tPView, tPCollapsingToolbarLayout, constraintLayout2, frameLayout, frameLayout2, frameLayout3, tPBlankView, textView, textView2, textView3, tPConstraintCardView, coordinatorLayout, nestedScrollView, tPTabLayout, tPMaterialToolBar);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_monthly_report_tm, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f82824a;
    }
}
