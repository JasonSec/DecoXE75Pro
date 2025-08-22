package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.ImmersiveCoordinatorLayout;
import t1.c;
import t1.d;

public final class vc implements c {
    @NonNull
    public final ImageView A;
    @NonNull
    public final TPConstraintCardView B;
    @NonNull
    public final TextView C;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImmersiveCoordinatorLayout f85929a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f85930b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f85931c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ek f85932d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final View f85933e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f85934f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f85935g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f85936h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f85937i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f85938j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f85939k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final RecyclerView f85940l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f85941m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTwoLineItemView f85942n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ConstraintLayout f85943o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPConstraintCardView f85944p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final NestedScrollView f85945q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Button f85946r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ImageView f85947s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final ImageView f85948t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f85949u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f85950v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f85951w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPMaterialToolBar f85952x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPUnderlineButton f85953y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f85954z;

    private vc(@NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull ek ekVar, @NonNull View view, @NonNull Button button, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull RecyclerView recyclerView, @NonNull ImageView imageView4, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull NestedScrollView nestedScrollView, @NonNull Button button2, @NonNull ImageView imageView5, @NonNull ImageView imageView6, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView5, @NonNull ImageView imageView7, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView6) {
        this.f85929a = immersiveCoordinatorLayout;
        this.f85930b = appBarLayout;
        this.f85931c = tPCollapsingToolbarLayout;
        this.f85932d = ekVar;
        this.f85933e = view;
        this.f85934f = button;
        this.f85935g = constraintLayout;
        this.f85936h = imageView;
        this.f85937i = textView;
        this.f85938j = imageView2;
        this.f85939k = imageView3;
        this.f85940l = recyclerView;
        this.f85941m = imageView4;
        this.f85942n = tPTwoLineItemView;
        this.f85943o = constraintLayout2;
        this.f85944p = tPConstraintCardView;
        this.f85945q = nestedScrollView;
        this.f85946r = button2;
        this.f85947s = imageView5;
        this.f85948t = imageView6;
        this.f85949u = textView2;
        this.f85950v = textView3;
        this.f85951w = textView4;
        this.f85952x = tPMaterialToolBar;
        this.f85953y = tPUnderlineButton;
        this.f85954z = textView5;
        this.A = imageView7;
        this.B = tPConstraintCardView2;
        this.C = textView6;
    }

    @NonNull
    public static vc a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, R.id.appbar);
        if (appBarLayout != null) {
            i10 = R.id.collapsing_toolbar;
            TPCollapsingToolbarLayout tPCollapsingToolbarLayout = (TPCollapsingToolbarLayout) d.a(view2, R.id.collapsing_toolbar);
            if (tPCollapsingToolbarLayout != null) {
                i10 = R.id.manager_tip_layout;
                View a10 = d.a(view2, R.id.manager_tip_layout);
                if (a10 != null) {
                    ek a11 = ek.a(a10);
                    i10 = R.id.network_optimization_detail_bg;
                    View a12 = d.a(view2, R.id.network_optimization_detail_bg);
                    if (a12 != null) {
                        i10 = R.id.network_scan_again_btn;
                        Button button = (Button) d.a(view2, R.id.network_scan_again_btn);
                        if (button != null) {
                            i10 = R.id.network_scan_fail_cl;
                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.network_scan_fail_cl);
                            if (constraintLayout != null) {
                                i10 = R.id.network_scan_fail_iv;
                                ImageView imageView = (ImageView) d.a(view2, R.id.network_scan_fail_iv);
                                if (imageView != null) {
                                    i10 = R.id.network_scan_fail_tip;
                                    TextView textView = (TextView) d.a(view2, R.id.network_scan_fail_tip);
                                    if (textView != null) {
                                        i10 = R.id.network_scan_fail_toolbar;
                                        ImageView imageView2 = (ImageView) d.a(view2, R.id.network_scan_fail_toolbar);
                                        if (imageView2 != null) {
                                            i10 = R.id.optimize_detail_center_bg;
                                            ImageView imageView3 = (ImageView) d.a(view2, R.id.optimize_detail_center_bg);
                                            if (imageView3 != null) {
                                                i10 = R.id.optimize_detail_channel_rv;
                                                RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.optimize_detail_channel_rv);
                                                if (recyclerView != null) {
                                                    i10 = R.id.optimize_detail_circle_iv;
                                                    ImageView imageView4 = (ImageView) d.a(view2, R.id.optimize_detail_circle_iv);
                                                    if (imageView4 != null) {
                                                        i10 = R.id.optimize_detail_congestion_item;
                                                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.optimize_detail_congestion_item);
                                                        if (tPTwoLineItemView != null) {
                                                            i10 = R.id.optimize_detail_content_cl;
                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.optimize_detail_content_cl);
                                                            if (constraintLayout2 != null) {
                                                                i10 = R.id.optimize_detail_cv;
                                                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.optimize_detail_cv);
                                                                if (tPConstraintCardView != null) {
                                                                    i10 = R.id.optimize_detail_root;
                                                                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.optimize_detail_root);
                                                                    if (nestedScrollView != null) {
                                                                        i10 = R.id.optimize_detail_scan_button;
                                                                        Button button2 = (Button) d.a(view2, R.id.optimize_detail_scan_button);
                                                                        if (button2 != null) {
                                                                            i10 = R.id.optimize_detail_scan_iv;
                                                                            ImageView imageView5 = (ImageView) d.a(view2, R.id.optimize_detail_scan_iv);
                                                                            if (imageView5 != null) {
                                                                                i10 = R.id.optimize_detail_scan_state_iv;
                                                                                ImageView imageView6 = (ImageView) d.a(view2, R.id.optimize_detail_scan_state_iv);
                                                                                if (imageView6 != null) {
                                                                                    i10 = R.id.optimize_tip_tv;
                                                                                    TextView textView2 = (TextView) d.a(view2, R.id.optimize_tip_tv);
                                                                                    if (textView2 != null) {
                                                                                        i10 = R.id.scan_status_to_optimize;
                                                                                        TextView textView3 = (TextView) d.a(view2, R.id.scan_status_to_optimize);
                                                                                        if (textView3 != null) {
                                                                                            i10 = R.id.scan_status_tv;
                                                                                            TextView textView4 = (TextView) d.a(view2, R.id.scan_status_tv);
                                                                                            if (textView4 != null) {
                                                                                                i10 = R.id.toolbar;
                                                                                                TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, R.id.toolbar);
                                                                                                if (tPMaterialToolBar != null) {
                                                                                                    i10 = R.id.wireless_network_action;
                                                                                                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.wireless_network_action);
                                                                                                    if (tPUnderlineButton != null) {
                                                                                                        i10 = R.id.wireless_network_content;
                                                                                                        TextView textView5 = (TextView) d.a(view2, R.id.wireless_network_content);
                                                                                                        if (textView5 != null) {
                                                                                                            i10 = R.id.wireless_network_iv;
                                                                                                            ImageView imageView7 = (ImageView) d.a(view2, R.id.wireless_network_iv);
                                                                                                            if (imageView7 != null) {
                                                                                                                i10 = R.id.wireless_network_switch_card;
                                                                                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.wireless_network_switch_card);
                                                                                                                if (tPConstraintCardView2 != null) {
                                                                                                                    i10 = R.id.wireless_network_title;
                                                                                                                    TextView textView6 = (TextView) d.a(view2, R.id.wireless_network_title);
                                                                                                                    if (textView6 != null) {
                                                                                                                        return new vc((ImmersiveCoordinatorLayout) view2, appBarLayout, tPCollapsingToolbarLayout, a11, a12, button, constraintLayout, imageView, textView, imageView2, imageView3, recyclerView, imageView4, tPTwoLineItemView, constraintLayout2, tPConstraintCardView, nestedScrollView, button2, imageView5, imageView6, textView2, textView3, textView4, tPMaterialToolBar, tPUnderlineButton, textView5, imageView7, tPConstraintCardView2, textView6);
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
    public static vc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_network_performance_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ImmersiveCoordinatorLayout getRoot() {
        return this.f85929a;
    }
}
