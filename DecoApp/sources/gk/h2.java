package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.view.DeviceDetailTopologyView;
import com.tplink.tpm5.widget.ImmersiveCoordinatorLayout;
import t1.c;
import t1.d;

public final class h2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImmersiveCoordinatorLayout f82261a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f82262b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f82263c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final View f82264d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f82265e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final View f82266f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f82267g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final DeviceDetailTopologyView f82268h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final FrameLayout f82269i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final FrameLayout f82270j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final FrameLayout f82271k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageButton f82272l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f82273m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f82274n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f82275o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPLoadingIndicator f82276p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPConstraintCardView f82277q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final RecyclerView f82278r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f82279s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f82280t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f82281u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPRefreshLayout f82282v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final NestedScrollView f82283w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f82284x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPMaterialToolBar f82285y;

    private h2(@NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull View view, @NonNull ConstraintLayout constraintLayout, @NonNull View view2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull DeviceDetailTopologyView deviceDetailTopologyView, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3, @NonNull ImageButton imageButton, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView6, @NonNull TPMaterialToolBar tPMaterialToolBar) {
        this.f82261a = immersiveCoordinatorLayout;
        this.f82262b = appBarLayout;
        this.f82263c = tPCollapsingToolbarLayout;
        this.f82264d = view;
        this.f82265e = constraintLayout;
        this.f82266f = view2;
        this.f82267g = tPTwoLineItemView;
        this.f82268h = deviceDetailTopologyView;
        this.f82269i = frameLayout;
        this.f82270j = frameLayout2;
        this.f82271k = frameLayout3;
        this.f82272l = imageButton;
        this.f82273m = tPConstraintCardView;
        this.f82274n = textView;
        this.f82275o = textView2;
        this.f82276p = tPLoadingIndicator;
        this.f82277q = tPConstraintCardView2;
        this.f82278r = recyclerView;
        this.f82279s = textView3;
        this.f82280t = textView4;
        this.f82281u = textView5;
        this.f82282v = tPRefreshLayout;
        this.f82283w = nestedScrollView;
        this.f82284x = textView6;
        this.f82285y = tPMaterialToolBar;
    }

    @NonNull
    public static h2 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, R.id.appbar);
        if (appBarLayout != null) {
            i10 = R.id.collapse_tl;
            TPCollapsingToolbarLayout tPCollapsingToolbarLayout = (TPCollapsingToolbarLayout) d.a(view2, R.id.collapse_tl);
            if (tPCollapsingToolbarLayout != null) {
                i10 = R.id.device_bg_iv;
                View a10 = d.a(view2, R.id.device_bg_iv);
                if (a10 != null) {
                    i10 = R.id.device_cv;
                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.device_cv);
                    if (constraintLayout != null) {
                        i10 = R.id.device_info_view;
                        View a11 = d.a(view2, R.id.device_info_view);
                        if (a11 != null) {
                            i10 = R.id.device_offline_lv;
                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.device_offline_lv);
                            if (tPTwoLineItemView != null) {
                                i10 = R.id.device_topology_v;
                                DeviceDetailTopologyView deviceDetailTopologyView = (DeviceDetailTopologyView) d.a(view2, R.id.device_topology_v);
                                if (deviceDetailTopologyView != null) {
                                    i10 = R.id.fragment_device_status_content;
                                    FrameLayout frameLayout = (FrameLayout) d.a(view2, R.id.fragment_device_status_content);
                                    if (frameLayout != null) {
                                        i10 = R.id.fragment_device_status_content2;
                                        FrameLayout frameLayout2 = (FrameLayout) d.a(view2, R.id.fragment_device_status_content2);
                                        if (frameLayout2 != null) {
                                            i10 = R.id.fragment_wifi_schedule_content;
                                            FrameLayout frameLayout3 = (FrameLayout) d.a(view2, R.id.fragment_wifi_schedule_content);
                                            if (frameLayout3 != null) {
                                                i10 = R.id.full_screen_iv;
                                                ImageButton imageButton = (ImageButton) d.a(view2, R.id.full_screen_iv);
                                                if (imageButton != null) {
                                                    i10 = R.id.internet_backup_card;
                                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.internet_backup_card);
                                                    if (tPConstraintCardView != null) {
                                                        i10 = R.id.internet_backup_tip1;
                                                        TextView textView = (TextView) d.a(view2, R.id.internet_backup_tip1);
                                                        if (textView != null) {
                                                            i10 = R.id.internet_backup_tip2;
                                                            TextView textView2 = (TextView) d.a(view2, R.id.internet_backup_tip2);
                                                            if (textView2 != null) {
                                                                i10 = R.id.loading_indicator;
                                                                TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, R.id.loading_indicator);
                                                                if (tPLoadingIndicator != null) {
                                                                    i10 = R.id.network_device_ccv;
                                                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.network_device_ccv);
                                                                    if (tPConstraintCardView2 != null) {
                                                                        i10 = R.id.network_device_rv;
                                                                        RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.network_device_rv);
                                                                        if (recyclerView != null) {
                                                                            i10 = R.id.network_status1_title_tv;
                                                                            TextView textView3 = (TextView) d.a(view2, R.id.network_status1_title_tv);
                                                                            if (textView3 != null) {
                                                                                i10 = R.id.network_status2_title_tv;
                                                                                TextView textView4 = (TextView) d.a(view2, R.id.network_status2_title_tv);
                                                                                if (textView4 != null) {
                                                                                    i10 = R.id.network_status_tv;
                                                                                    TextView textView5 = (TextView) d.a(view2, R.id.network_status_tv);
                                                                                    if (textView5 != null) {
                                                                                        i10 = R.id.refresh_layout;
                                                                                        TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view2, R.id.refresh_layout);
                                                                                        if (tPRefreshLayout != null) {
                                                                                            i10 = R.id.scroll_view;
                                                                                            NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.scroll_view);
                                                                                            if (nestedScrollView != null) {
                                                                                                i10 = R.id.show_list_tv;
                                                                                                TextView textView6 = (TextView) d.a(view2, R.id.show_list_tv);
                                                                                                if (textView6 != null) {
                                                                                                    i10 = R.id.toolbar;
                                                                                                    TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, R.id.toolbar);
                                                                                                    if (tPMaterialToolBar != null) {
                                                                                                        return new h2((ImmersiveCoordinatorLayout) view2, appBarLayout, tPCollapsingToolbarLayout, a10, constraintLayout, a11, tPTwoLineItemView, deviceDetailTopologyView, frameLayout, frameLayout2, frameLayout3, imageButton, tPConstraintCardView, textView, textView2, tPLoadingIndicator, tPConstraintCardView2, recyclerView, textView3, textView4, textView5, tPRefreshLayout, nestedScrollView, textView6, tPMaterialToolBar);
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
    public static h2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_device_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ImmersiveCoordinatorLayout getRoot() {
        return this.f82261a;
    }
}
