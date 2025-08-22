package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.layout.TPImmersiveCoordinatorLayout;
import com.tplink.design.layout.TPView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPMaterialToolBar;
import t1.c;
import t1.d;

public final class e implements c {
    @NonNull
    public final TPTextView A;
    @NonNull
    public final TPTextView B;
    @NonNull
    public final ImageView C;
    @NonNull
    public final ImageView D;
    @NonNull
    public final ImageView E;
    @NonNull
    public final ImageView F;
    @NonNull
    public final TPTwoLineItemView G;
    @NonNull
    public final TPTwoLineItemView H;
    @NonNull
    public final TPTwoLineItemView I;
    @NonNull
    public final TPTwoLineItemView J;
    @NonNull
    public final TPSingleLineItemView K;
    @NonNull
    public final TPMaterialToolBar L;
    @NonNull
    public final TPUnderlineButton M;
    @NonNull
    public final ViewStub P;
    @NonNull
    public final ViewStub Q;
    @NonNull
    public final ViewStub S;
    @NonNull
    public final TPTwoLineItemView W;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPImmersiveCoordinatorLayout f49300a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f49301b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPView f49302c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f49303d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final AppBarLayout f49304e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f49305f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Layer f49306g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final CollapsingToolbarLayout f49307h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final NestedScrollView f49308i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f49309j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ViewStub f49310k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ViewStub f49311l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ViewStub f49312m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ViewStub f49313n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final BarChart f49314o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Barrier f49315p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPBlankView f49316q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ConstraintLayout f49317r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f49318s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final ConstraintLayout f49319t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final Layer f49320u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f49321v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f49322w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f49323x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f49324y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final Button f49325z;

    private e(@NonNull TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPView tPView, @NonNull ConstraintLayout constraintLayout, @NonNull AppBarLayout appBarLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Layer layer, @NonNull CollapsingToolbarLayout collapsingToolbarLayout, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull ViewStub viewStub, @NonNull ViewStub viewStub2, @NonNull ViewStub viewStub3, @NonNull ViewStub viewStub4, @NonNull BarChart barChart, @NonNull Barrier barrier, @NonNull TPBlankView tPBlankView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout3, @NonNull Layer layer2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull Button button, @NonNull TPTextView tPTextView, @NonNull TPTextView tPTextView2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ViewStub viewStub5, @NonNull ViewStub viewStub6, @NonNull ViewStub viewStub7, @NonNull TPTwoLineItemView tPTwoLineItemView6) {
        this.f49300a = tPImmersiveCoordinatorLayout;
        this.f49301b = tPTwoLineItemView;
        this.f49302c = tPView;
        this.f49303d = constraintLayout;
        this.f49304e = appBarLayout;
        this.f49305f = tPConstraintCardView;
        this.f49306g = layer;
        this.f49307h = collapsingToolbarLayout;
        this.f49308i = nestedScrollView;
        this.f49309j = textView;
        this.f49310k = viewStub;
        this.f49311l = viewStub2;
        this.f49312m = viewStub3;
        this.f49313n = viewStub4;
        this.f49314o = barChart;
        this.f49315p = barrier;
        this.f49316q = tPBlankView;
        this.f49317r = constraintLayout2;
        this.f49318s = textView2;
        this.f49319t = constraintLayout3;
        this.f49320u = layer2;
        this.f49321v = textView3;
        this.f49322w = textView4;
        this.f49323x = textView5;
        this.f49324y = textView6;
        this.f49325z = button;
        this.A = tPTextView;
        this.B = tPTextView2;
        this.C = imageView;
        this.D = imageView2;
        this.E = imageView3;
        this.F = imageView4;
        this.G = tPTwoLineItemView2;
        this.H = tPTwoLineItemView3;
        this.I = tPTwoLineItemView4;
        this.J = tPTwoLineItemView5;
        this.K = tPSingleLineItemView;
        this.L = tPMaterialToolBar;
        this.M = tPUnderlineButton;
        this.P = viewStub5;
        this.Q = viewStub6;
        this.S = viewStub7;
        this.W = tPTwoLineItemView6;
    }

    @NonNull
    public static e a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0341c.access_control_bottom_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
        if (tPTwoLineItemView != null) {
            i10 = c.C0341c.antivirus_bg_iv;
            TPView tPView = (TPView) d.a(view2, i10);
            if (tPView != null) {
                i10 = c.C0341c.antivirus_shield_cl;
                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                if (constraintLayout != null) {
                    i10 = c.C0341c.appbar;
                    AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, i10);
                    if (appBarLayout != null) {
                        i10 = c.C0341c.banner_container_fl;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                        if (tPConstraintCardView != null) {
                            i10 = c.C0341c.cl_scan_result;
                            Layer layer = (Layer) d.a(view2, i10);
                            if (layer != null) {
                                i10 = c.C0341c.collapsing_toolbar;
                                CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) d.a(view2, i10);
                                if (collapsingToolbarLayout != null) {
                                    i10 = c.C0341c.content_nsv;
                                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, i10);
                                    if (nestedScrollView != null) {
                                        i10 = c.C0341c.expired_tv;
                                        TextView textView = (TextView) d.a(view2, i10);
                                        if (textView != null) {
                                            i10 = c.C0341c.intrusion_prevention_effective_vs;
                                            ViewStub viewStub = (ViewStub) d.a(view2, i10);
                                            if (viewStub != null) {
                                                i10 = c.C0341c.intrusion_prevention_no_effective_vs;
                                                ViewStub viewStub2 = (ViewStub) d.a(view2, i10);
                                                if (viewStub2 != null) {
                                                    i10 = c.C0341c.iot_protection_effective_vs;
                                                    ViewStub viewStub3 = (ViewStub) d.a(view2, i10);
                                                    if (viewStub3 != null) {
                                                        i10 = c.C0341c.iot_protection_no_effective_vs;
                                                        ViewStub viewStub4 = (ViewStub) d.a(view2, i10);
                                                        if (viewStub4 != null) {
                                                            i10 = c.C0341c.last_week_time_chart;
                                                            BarChart barChart = (BarChart) d.a(view2, i10);
                                                            if (barChart != null) {
                                                                i10 = c.C0341c.last_week_time_chart_barrier;
                                                                Barrier barrier = (Barrier) d.a(view2, i10);
                                                                if (barrier != null) {
                                                                    i10 = c.C0341c.last_week_time_chart_blank;
                                                                    TPBlankView tPBlankView = (TPBlankView) d.a(view2, i10);
                                                                    if (tPBlankView != null) {
                                                                        i10 = c.C0341c.protect_time_default_focus_cl;
                                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, i10);
                                                                        if (constraintLayout2 != null) {
                                                                            i10 = c.C0341c.protected_time_tv;
                                                                            TextView textView2 = (TextView) d.a(view2, i10);
                                                                            if (textView2 != null) {
                                                                                i10 = c.C0341c.protection_effective_cl;
                                                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) d.a(view2, i10);
                                                                                if (constraintLayout3 != null) {
                                                                                    i10 = c.C0341c.protection_last_week_cl;
                                                                                    Layer layer2 = (Layer) d.a(view2, i10);
                                                                                    if (layer2 != null) {
                                                                                        i10 = c.C0341c.protection_last_week_times_tv;
                                                                                        TextView textView3 = (TextView) d.a(view2, i10);
                                                                                        if (textView3 != null) {
                                                                                            i10 = c.C0341c.protection_last_week_tv;
                                                                                            TextView textView4 = (TextView) d.a(view2, i10);
                                                                                            if (textView4 != null) {
                                                                                                i10 = c.C0341c.protection_last_week_unit;
                                                                                                TextView textView5 = (TextView) d.a(view2, i10);
                                                                                                if (textView5 != null) {
                                                                                                    i10 = c.C0341c.protection_times_divider;
                                                                                                    TextView textView6 = (TextView) d.a(view2, i10);
                                                                                                    if (textView6 != null) {
                                                                                                        i10 = c.C0341c.scan_again_btn;
                                                                                                        Button button = (Button) d.a(view2, i10);
                                                                                                        if (button != null) {
                                                                                                            i10 = c.C0341c.scan_result_risk_tips_tv;
                                                                                                            TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                                                                                            if (tPTextView != null) {
                                                                                                                i10 = c.C0341c.scan_result_risk_tv;
                                                                                                                TPTextView tPTextView2 = (TPTextView) d.a(view2, i10);
                                                                                                                if (tPTextView2 != null) {
                                                                                                                    i10 = c.C0341c.scan_shield_iv;
                                                                                                                    ImageView imageView = (ImageView) d.a(view2, i10);
                                                                                                                    if (imageView != null) {
                                                                                                                        i10 = c.C0341c.scan_state_iv;
                                                                                                                        ImageView imageView2 = (ImageView) d.a(view2, i10);
                                                                                                                        if (imageView2 != null) {
                                                                                                                            i10 = c.C0341c.scan_state_pro_iv;
                                                                                                                            ImageView imageView3 = (ImageView) d.a(view2, i10);
                                                                                                                            if (imageView3 != null) {
                                                                                                                                i10 = c.C0341c.scan_view;
                                                                                                                                ImageView imageView4 = (ImageView) d.a(view2, i10);
                                                                                                                                if (imageView4 != null) {
                                                                                                                                    i10 = c.C0341c.security_camera_security_bottom_item;
                                                                                                                                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                                                                    if (tPTwoLineItemView2 != null) {
                                                                                                                                        i10 = c.C0341c.security_camera_security_item;
                                                                                                                                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                                                                        if (tPTwoLineItemView3 != null) {
                                                                                                                                            i10 = c.C0341c.security_device_isolation_bottom_item;
                                                                                                                                            TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                                                                            if (tPTwoLineItemView4 != null) {
                                                                                                                                                i10 = c.C0341c.security_device_isolation_item;
                                                                                                                                                TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                                                                                if (tPTwoLineItemView5 != null) {
                                                                                                                                                    i10 = c.C0341c.security_scan_result_item;
                                                                                                                                                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, i10);
                                                                                                                                                    if (tPSingleLineItemView != null) {
                                                                                                                                                        i10 = c.C0341c.toolbar;
                                                                                                                                                        TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, i10);
                                                                                                                                                        if (tPMaterialToolBar != null) {
                                                                                                                                                            i10 = c.C0341c.trial_tips_btn;
                                                                                                                                                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, i10);
                                                                                                                                                            if (tPUnderlineButton != null) {
                                                                                                                                                                i10 = c.C0341c.unsubscribe_vs;
                                                                                                                                                                ViewStub viewStub5 = (ViewStub) d.a(view2, i10);
                                                                                                                                                                if (viewStub5 != null) {
                                                                                                                                                                    i10 = c.C0341c.web_protection_effective_vs;
                                                                                                                                                                    ViewStub viewStub6 = (ViewStub) d.a(view2, i10);
                                                                                                                                                                    if (viewStub6 != null) {
                                                                                                                                                                        i10 = c.C0341c.web_protection_no_effective_vs;
                                                                                                                                                                        ViewStub viewStub7 = (ViewStub) d.a(view2, i10);
                                                                                                                                                                        if (viewStub7 != null) {
                                                                                                                                                                            i10 = c.C0341c.wifi_access_control_item;
                                                                                                                                                                            TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                                                                                                            if (tPTwoLineItemView6 != null) {
                                                                                                                                                                                return new e((TPImmersiveCoordinatorLayout) view2, tPTwoLineItemView, tPView, constraintLayout, appBarLayout, tPConstraintCardView, layer, collapsingToolbarLayout, nestedScrollView, textView, viewStub, viewStub2, viewStub3, viewStub4, barChart, barrier, tPBlankView, constraintLayout2, textView2, constraintLayout3, layer2, textView3, textView4, textView5, textView6, button, tPTextView, tPTextView2, imageView, imageView2, imageView3, imageView4, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPTwoLineItemView5, tPSingleLineItemView, tPMaterialToolBar, tPUnderlineButton, viewStub5, viewStub6, viewStub7, tPTwoLineItemView6);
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
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_antivirus_scan_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPImmersiveCoordinatorLayout getRoot() {
        return this.f49300a;
    }
}
