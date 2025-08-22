package gk;

import a7.h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.speedtest.view.FlowChart;
import t1.c;
import t1.d;

public final class j6 implements c {
    @NonNull
    public final ImageView A;
    @NonNull
    public final TPUnderlineButton B;
    @NonNull
    public final Barrier C;
    @NonNull
    public final TPConstraintCardView D;
    @NonNull
    public final TextView E;
    @NonNull
    public final TPConstraintCardView F;
    @NonNull
    public final FragmentContainerView G;
    @NonNull
    public final ImageView H;
    @NonNull
    public final RecyclerView I;
    @NonNull
    public final Layer J;
    @NonNull
    public final Button K;
    @NonNull
    public final TextView L;
    @NonNull
    public final h M;
    @NonNull
    public final ImageView P;
    @NonNull
    public final TextView Q;
    @NonNull
    public final TextView S;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f82847a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f82848b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82849c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82850d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final NestedScrollView f82851e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f82852f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f82853g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f82854h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final FlowChart f82855i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Guideline f82856j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Group f82857k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f82858l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f82859m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f82860n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f82861o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f82862p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f82863q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Group f82864r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ek f82865s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPConstraintCardView f82866t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f82867u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f82868v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final ConstraintLayout f82869w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPUnderlineButton f82870x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPIndeterminateProgressButton f82871y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TPUnderlineButton f82872z;

    private j6(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull NestedScrollView nestedScrollView, @NonNull ImageView imageView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull FlowChart flowChart, @NonNull Guideline guideline, @NonNull Group group, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull Group group2, @NonNull ek ekVar, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull ConstraintLayout constraintLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPUnderlineButton tPUnderlineButton2, @NonNull ImageView imageView3, @NonNull TPUnderlineButton tPUnderlineButton3, @NonNull Barrier barrier, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView12, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull FragmentContainerView fragmentContainerView, @NonNull ImageView imageView4, @NonNull RecyclerView recyclerView, @NonNull Layer layer, @NonNull Button button, @NonNull TextView textView13, @NonNull h hVar, @NonNull ImageView imageView5, @NonNull TextView textView14, @NonNull TextView textView15) {
        this.f82847a = coordinatorLayout;
        this.f82848b = imageView;
        this.f82849c = textView;
        this.f82850d = textView2;
        this.f82851e = nestedScrollView;
        this.f82852f = imageView2;
        this.f82853g = textView3;
        this.f82854h = textView4;
        this.f82855i = flowChart;
        this.f82856j = guideline;
        this.f82857k = group;
        this.f82858l = textView5;
        this.f82859m = textView6;
        this.f82860n = textView7;
        this.f82861o = tPConstraintCardView;
        this.f82862p = textView8;
        this.f82863q = textView9;
        this.f82864r = group2;
        this.f82865s = ekVar;
        this.f82866t = tPConstraintCardView2;
        this.f82867u = textView10;
        this.f82868v = textView11;
        this.f82869w = constraintLayout;
        this.f82870x = tPUnderlineButton;
        this.f82871y = tPIndeterminateProgressButton;
        this.f82872z = tPUnderlineButton2;
        this.A = imageView3;
        this.B = tPUnderlineButton3;
        this.C = barrier;
        this.D = tPConstraintCardView3;
        this.E = textView12;
        this.F = tPConstraintCardView4;
        this.G = fragmentContainerView;
        this.H = imageView4;
        this.I = recyclerView;
        this.J = layer;
        this.K = button;
        this.L = textView13;
        this.M = hVar;
        this.P = imageView5;
        this.Q = textView14;
        this.S = textView15;
    }

    @NonNull
    public static j6 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.bandwidth_cancel;
        ImageView imageView = (ImageView) d.a(view2, R.id.bandwidth_cancel);
        if (imageView != null) {
            i10 = R.id.bandwidth_larger_tip;
            TextView textView = (TextView) d.a(view2, R.id.bandwidth_larger_tip);
            if (textView != null) {
                i10 = R.id.bottom_tip;
                TextView textView2 = (TextView) d.a(view2, R.id.bottom_tip);
                if (textView2 != null) {
                    i10 = R.id.content_layout;
                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.content_layout);
                    if (nestedScrollView != null) {
                        i10 = R.id.download_icon;
                        ImageView imageView2 = (ImageView) d.a(view2, R.id.download_icon);
                        if (imageView2 != null) {
                            i10 = R.id.download_speed_tv;
                            TextView textView3 = (TextView) d.a(view2, R.id.download_speed_tv);
                            if (textView3 != null) {
                                i10 = R.id.download_speed_unit;
                                TextView textView4 = (TextView) d.a(view2, R.id.download_speed_unit);
                                if (textView4 != null) {
                                    i10 = R.id.flow_chart_card;
                                    FlowChart flowChart = (FlowChart) d.a(view2, R.id.flow_chart_card);
                                    if (flowChart != null) {
                                        i10 = R.id.guide_line_center;
                                        Guideline guideline = (Guideline) d.a(view2, R.id.guide_line_center);
                                        if (guideline != null) {
                                            i10 = R.id.history_group;
                                            Group group = (Group) d.a(view2, R.id.history_group);
                                            if (group != null) {
                                                i10 = R.id.history_tv;
                                                TextView textView5 = (TextView) d.a(view2, R.id.history_tv);
                                                if (textView5 != null) {
                                                    i10 = R.id.internet_disconnect_tip_tv;
                                                    TextView textView6 = (TextView) d.a(view2, R.id.internet_disconnect_tip_tv);
                                                    if (textView6 != null) {
                                                        i10 = R.id.internet_disconnect_tv;
                                                        TextView textView7 = (TextView) d.a(view2, R.id.internet_disconnect_tv);
                                                        if (textView7 != null) {
                                                            i10 = R.id.jitter_card;
                                                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.jitter_card);
                                                            if (tPConstraintCardView != null) {
                                                                i10 = R.id.jitter_tv;
                                                                TextView textView8 = (TextView) d.a(view2, R.id.jitter_tv);
                                                                if (textView8 != null) {
                                                                    i10 = R.id.jitterr_title_tv;
                                                                    TextView textView9 = (TextView) d.a(view2, R.id.jitterr_title_tv);
                                                                    if (textView9 != null) {
                                                                        i10 = R.id.last_test_data_group;
                                                                        Group group2 = (Group) d.a(view2, R.id.last_test_data_group);
                                                                        if (group2 != null) {
                                                                            i10 = R.id.manager_note_layout;
                                                                            View a10 = d.a(view2, R.id.manager_note_layout);
                                                                            if (a10 != null) {
                                                                                ek a11 = ek.a(a10);
                                                                                i10 = R.id.ping_card;
                                                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.ping_card);
                                                                                if (tPConstraintCardView2 != null) {
                                                                                    i10 = R.id.ping_title_tv;
                                                                                    TextView textView10 = (TextView) d.a(view2, R.id.ping_title_tv);
                                                                                    if (textView10 != null) {
                                                                                        i10 = R.id.ping_tv;
                                                                                        TextView textView11 = (TextView) d.a(view2, R.id.ping_tv);
                                                                                        if (textView11 != null) {
                                                                                            i10 = R.id.qos_bandwidth_tip_cl;
                                                                                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.qos_bandwidth_tip_cl);
                                                                                            if (constraintLayout != null) {
                                                                                                i10 = R.id.refresh_obtain_btn;
                                                                                                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.refresh_obtain_btn);
                                                                                                if (tPUnderlineButton != null) {
                                                                                                    i10 = R.id.run_speed_test_btn;
                                                                                                    TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, R.id.run_speed_test_btn);
                                                                                                    if (tPIndeterminateProgressButton != null) {
                                                                                                        i10 = R.id.set_bandwidth_tv;
                                                                                                        TPUnderlineButton tPUnderlineButton2 = (TPUnderlineButton) d.a(view2, R.id.set_bandwidth_tv);
                                                                                                        if (tPUnderlineButton2 != null) {
                                                                                                            i10 = R.id.share_btn;
                                                                                                            ImageView imageView3 = (ImageView) d.a(view2, R.id.share_btn);
                                                                                                            if (imageView3 != null) {
                                                                                                                i10 = R.id.show_more_history_btn;
                                                                                                                TPUnderlineButton tPUnderlineButton3 = (TPUnderlineButton) d.a(view2, R.id.show_more_history_btn);
                                                                                                                if (tPUnderlineButton3 != null) {
                                                                                                                    i10 = R.id.speed_barrier;
                                                                                                                    Barrier barrier = (Barrier) d.a(view2, R.id.speed_barrier);
                                                                                                                    if (barrier != null) {
                                                                                                                        i10 = R.id.speed_card;
                                                                                                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.speed_card);
                                                                                                                        if (tPConstraintCardView3 != null) {
                                                                                                                            i10 = R.id.speed_result_tv;
                                                                                                                            TextView textView12 = (TextView) d.a(view2, R.id.speed_result_tv);
                                                                                                                            if (textView12 != null) {
                                                                                                                                i10 = R.id.speed_test_info_card;
                                                                                                                                TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.speed_test_info_card);
                                                                                                                                if (tPConstraintCardView4 != null) {
                                                                                                                                    i10 = R.id.speed_test_main_container;
                                                                                                                                    FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view2, R.id.speed_test_main_container);
                                                                                                                                    if (fragmentContainerView != null) {
                                                                                                                                        i10 = R.id.speed_test_powered;
                                                                                                                                        ImageView imageView4 = (ImageView) d.a(view2, R.id.speed_test_powered);
                                                                                                                                        if (imageView4 != null) {
                                                                                                                                            i10 = R.id.speed_test_result_list_rv;
                                                                                                                                            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.speed_test_result_list_rv);
                                                                                                                                            if (recyclerView != null) {
                                                                                                                                                i10 = R.id.test_result_cl;
                                                                                                                                                Layer layer = (Layer) d.a(view2, R.id.test_result_cl);
                                                                                                                                                if (layer != null) {
                                                                                                                                                    i10 = R.id.test_server_btn;
                                                                                                                                                    Button button = (Button) d.a(view2, R.id.test_server_btn);
                                                                                                                                                    if (button != null) {
                                                                                                                                                        i10 = R.id.test_time_tv;
                                                                                                                                                        TextView textView13 = (TextView) d.a(view2, R.id.test_time_tv);
                                                                                                                                                        if (textView13 != null) {
                                                                                                                                                            i10 = R.id.top_bar;
                                                                                                                                                            View a12 = d.a(view2, R.id.top_bar);
                                                                                                                                                            if (a12 != null) {
                                                                                                                                                                h a13 = h.a(a12);
                                                                                                                                                                i10 = R.id.upload_icon;
                                                                                                                                                                ImageView imageView5 = (ImageView) d.a(view2, R.id.upload_icon);
                                                                                                                                                                if (imageView5 != null) {
                                                                                                                                                                    i10 = R.id.upload_speed_tv;
                                                                                                                                                                    TextView textView14 = (TextView) d.a(view2, R.id.upload_speed_tv);
                                                                                                                                                                    if (textView14 != null) {
                                                                                                                                                                        i10 = R.id.upload_speed_unit;
                                                                                                                                                                        TextView textView15 = (TextView) d.a(view2, R.id.upload_speed_unit);
                                                                                                                                                                        if (textView15 != null) {
                                                                                                                                                                            return new j6((CoordinatorLayout) view2, imageView, textView, textView2, nestedScrollView, imageView2, textView3, textView4, flowChart, guideline, group, textView5, textView6, textView7, tPConstraintCardView, textView8, textView9, group2, a11, tPConstraintCardView2, textView10, textView11, constraintLayout, tPUnderlineButton, tPIndeterminateProgressButton, tPUnderlineButton2, imageView3, tPUnderlineButton3, barrier, tPConstraintCardView3, textView12, tPConstraintCardView4, fragmentContainerView, imageView4, recyclerView, layer, button, textView13, a13, imageView5, textView14, textView15);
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
    public static j6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_speed_test, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f82847a;
    }
}
