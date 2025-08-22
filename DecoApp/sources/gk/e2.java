package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.extentions.WindowInsetsConstraintLayout;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.ImmersiveCoordinatorLayout;
import t1.c;
import t1.d;

public final class e2 implements c {
    @NonNull
    public final ConstraintLayout A;
    @NonNull
    public final TextView B;
    @NonNull
    public final TPRefreshLayout C;
    @NonNull
    public final TPMaterialToolBar D;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final WindowInsetsConstraintLayout f81495a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f81496b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f81497c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f81498d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81499e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81500f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f81501g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final View f81502h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImmersiveCoordinatorLayout f81503i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f81504j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Barrier f81505k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final View f81506l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f81507m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f81508n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f81509o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Barrier f81510p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Barrier f81511q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Layer f81512r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f81513s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final ImageView f81514t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final ImageView f81515u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final FrameLayout f81516v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final FrameLayout f81517w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPConstraintCardView f81518x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f81519y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TPLoadingIndicator f81520z;

    private e2(@NonNull WindowInsetsConstraintLayout windowInsetsConstraintLayout, @NonNull AppBarLayout appBarLayout, @NonNull RecyclerView recyclerView, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout, @NonNull ImageView imageView, @NonNull Barrier barrier, @NonNull View view2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull Barrier barrier2, @NonNull Barrier barrier3, @NonNull Layer layer, @NonNull TextView textView6, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView7, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView8, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull TPMaterialToolBar tPMaterialToolBar) {
        this.f81495a = windowInsetsConstraintLayout;
        this.f81496b = appBarLayout;
        this.f81497c = recyclerView;
        this.f81498d = tPCollapsingToolbarLayout;
        this.f81499e = textView;
        this.f81500f = textView2;
        this.f81501g = constraintLayout;
        this.f81502h = view;
        this.f81503i = immersiveCoordinatorLayout;
        this.f81504j = imageView;
        this.f81505k = barrier;
        this.f81506l = view2;
        this.f81507m = textView3;
        this.f81508n = textView4;
        this.f81509o = textView5;
        this.f81510p = barrier2;
        this.f81511q = barrier3;
        this.f81512r = layer;
        this.f81513s = textView6;
        this.f81514t = imageView2;
        this.f81515u = imageView3;
        this.f81516v = frameLayout;
        this.f81517w = frameLayout2;
        this.f81518x = tPConstraintCardView;
        this.f81519y = textView7;
        this.f81520z = tPLoadingIndicator;
        this.A = constraintLayout2;
        this.B = textView8;
        this.C = tPRefreshLayout;
        this.D = tPMaterialToolBar;
    }

    @NonNull
    public static e2 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, R.id.appbar);
        if (appBarLayout != null) {
            i10 = R.id.client_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.client_rv);
            if (recyclerView != null) {
                i10 = R.id.collapse_tl;
                TPCollapsingToolbarLayout tPCollapsingToolbarLayout = (TPCollapsingToolbarLayout) d.a(view2, R.id.collapse_tl);
                if (tPCollapsingToolbarLayout != null) {
                    i10 = R.id.device_bind;
                    TextView textView = (TextView) d.a(view2, R.id.device_bind);
                    if (textView != null) {
                        i10 = R.id.device_connection;
                        TextView textView2 = (TextView) d.a(view2, R.id.device_connection);
                        if (textView2 != null) {
                            i10 = R.id.device_cv;
                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.device_cv);
                            if (constraintLayout != null) {
                                i10 = R.id.device_detail_bg_iv;
                                View a10 = d.a(view2, R.id.device_detail_bg_iv);
                                if (a10 != null) {
                                    i10 = R.id.device_detail_cl;
                                    ImmersiveCoordinatorLayout immersiveCoordinatorLayout = (ImmersiveCoordinatorLayout) d.a(view2, R.id.device_detail_cl);
                                    if (immersiveCoordinatorLayout != null) {
                                        i10 = R.id.device_icon;
                                        ImageView imageView = (ImageView) d.a(view2, R.id.device_icon);
                                        if (imageView != null) {
                                            i10 = R.id.device_info_barrier;
                                            Barrier barrier = (Barrier) d.a(view2, R.id.device_info_barrier);
                                            if (barrier != null) {
                                                i10 = R.id.device_info_view;
                                                View a11 = d.a(view2, R.id.device_info_view);
                                                if (a11 != null) {
                                                    i10 = R.id.device_ip_tv;
                                                    TextView textView3 = (TextView) d.a(view2, R.id.device_ip_tv);
                                                    if (textView3 != null) {
                                                        i10 = R.id.device_label;
                                                        TextView textView4 = (TextView) d.a(view2, R.id.device_label);
                                                        if (textView4 != null) {
                                                            i10 = R.id.device_mac_tv;
                                                            TextView textView5 = (TextView) d.a(view2, R.id.device_mac_tv);
                                                            if (textView5 != null) {
                                                                i10 = R.id.device_name_barrier;
                                                                Barrier barrier2 = (Barrier) d.a(view2, R.id.device_name_barrier);
                                                                if (barrier2 != null) {
                                                                    i10 = R.id.device_name_barrier_bottom;
                                                                    Barrier barrier3 = (Barrier) d.a(view2, R.id.device_name_barrier_bottom);
                                                                    if (barrier3 != null) {
                                                                        i10 = R.id.device_name_layer;
                                                                        Layer layer = (Layer) d.a(view2, R.id.device_name_layer);
                                                                        if (layer != null) {
                                                                            i10 = R.id.device_name_tv;
                                                                            TextView textView6 = (TextView) d.a(view2, R.id.device_name_tv);
                                                                            if (textView6 != null) {
                                                                                i10 = R.id.device_wifi_off_iv;
                                                                                ImageView imageView2 = (ImageView) d.a(view2, R.id.device_wifi_off_iv);
                                                                                if (imageView2 != null) {
                                                                                    i10 = R.id.edit_icon_iv;
                                                                                    ImageView imageView3 = (ImageView) d.a(view2, R.id.edit_icon_iv);
                                                                                    if (imageView3 != null) {
                                                                                        i10 = R.id.fragment_device_status_content;
                                                                                        FrameLayout frameLayout = (FrameLayout) d.a(view2, R.id.fragment_device_status_content);
                                                                                        if (frameLayout != null) {
                                                                                            i10 = R.id.fragment_speed_diagnose;
                                                                                            FrameLayout frameLayout2 = (FrameLayout) d.a(view2, R.id.fragment_speed_diagnose);
                                                                                            if (frameLayout2 != null) {
                                                                                                i10 = R.id.internet_backup_card;
                                                                                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.internet_backup_card);
                                                                                                if (tPConstraintCardView != null) {
                                                                                                    i10 = R.id.internet_backup_tip1;
                                                                                                    TextView textView7 = (TextView) d.a(view2, R.id.internet_backup_tip1);
                                                                                                    if (textView7 != null) {
                                                                                                        i10 = R.id.loading_indicator;
                                                                                                        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, R.id.loading_indicator);
                                                                                                        if (tPLoadingIndicator != null) {
                                                                                                            i10 = R.id.more_info;
                                                                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.more_info);
                                                                                                            if (constraintLayout2 != null) {
                                                                                                                i10 = R.id.more_info_tv;
                                                                                                                TextView textView8 = (TextView) d.a(view2, R.id.more_info_tv);
                                                                                                                if (textView8 != null) {
                                                                                                                    i10 = R.id.refresh_layout;
                                                                                                                    TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view2, R.id.refresh_layout);
                                                                                                                    if (tPRefreshLayout != null) {
                                                                                                                        i10 = R.id.toolbar;
                                                                                                                        TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, R.id.toolbar);
                                                                                                                        if (tPMaterialToolBar != null) {
                                                                                                                            return new e2((WindowInsetsConstraintLayout) view2, appBarLayout, recyclerView, tPCollapsingToolbarLayout, textView, textView2, constraintLayout, a10, immersiveCoordinatorLayout, imageView, barrier, a11, textView3, textView4, textView5, barrier2, barrier3, layer, textView6, imageView2, imageView3, frameLayout, frameLayout2, tPConstraintCardView, textView7, tPLoadingIndicator, constraintLayout2, textView8, tPRefreshLayout, tPMaterialToolBar);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_device_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public WindowInsetsConstraintLayout getRoot() {
        return this.f81495a;
    }
}
