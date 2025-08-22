package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.ImmersiveCoordinatorLayout;
import t1.c;
import t1.d;

public final class ad implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImmersiveCoordinatorLayout f80499a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f80500b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FragmentContainerView f80501c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f80502d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final FragmentContainerView f80503e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f80504f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final FragmentContainerView f80505g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f80506h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f80507i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final FragmentContainerView f80508j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final FragmentContainerView f80509k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final FragmentContainerView f80510l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final FragmentContainerView f80511m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final FragmentContainerView f80512n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final FragmentContainerView f80513o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final RecyclerView f80514p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPLoadingIndicator f80515q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final NestedScrollView f80516r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPRefreshLayout f80517s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final e8 f80518t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final FragmentContainerView f80519u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final FragmentContainerView f80520v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final FragmentContainerView f80521w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final FragmentContainerView f80522x;

    private ad(@NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull FragmentContainerView fragmentContainerView2, @NonNull LinearLayout linearLayout, @NonNull FragmentContainerView fragmentContainerView3, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull FragmentContainerView fragmentContainerView4, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull FragmentContainerView fragmentContainerView5, @NonNull FragmentContainerView fragmentContainerView6, @NonNull FragmentContainerView fragmentContainerView7, @NonNull FragmentContainerView fragmentContainerView8, @NonNull FragmentContainerView fragmentContainerView9, @NonNull FragmentContainerView fragmentContainerView10, @NonNull RecyclerView recyclerView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull NestedScrollView nestedScrollView, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull e8 e8Var, @NonNull FragmentContainerView fragmentContainerView11, @NonNull FragmentContainerView fragmentContainerView12, @NonNull FragmentContainerView fragmentContainerView13, @NonNull FragmentContainerView fragmentContainerView14) {
        this.f80499a = immersiveCoordinatorLayout;
        this.f80500b = fragmentContainerView;
        this.f80501c = fragmentContainerView2;
        this.f80502d = linearLayout;
        this.f80503e = fragmentContainerView3;
        this.f80504f = tPConstraintCardView;
        this.f80505g = fragmentContainerView4;
        this.f80506h = tPConstraintCardView2;
        this.f80507i = textView;
        this.f80508j = fragmentContainerView5;
        this.f80509k = fragmentContainerView6;
        this.f80510l = fragmentContainerView7;
        this.f80511m = fragmentContainerView8;
        this.f80512n = fragmentContainerView9;
        this.f80513o = fragmentContainerView10;
        this.f80514p = recyclerView;
        this.f80515q = tPLoadingIndicator;
        this.f80516r = nestedScrollView;
        this.f80517s = tPRefreshLayout;
        this.f80518t = e8Var;
        this.f80519u = fragmentContainerView11;
        this.f80520v = fragmentContainerView12;
        this.f80521w = fragmentContainerView13;
        this.f80522x = fragmentContainerView14;
    }

    @NonNull
    public static ad a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.ab_test_fcv;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view2, R.id.ab_test_fcv);
        if (fragmentContainerView != null) {
            i10 = R.id.antivirus_fcv;
            FragmentContainerView fragmentContainerView2 = (FragmentContainerView) d.a(view2, R.id.antivirus_fcv);
            if (fragmentContainerView2 != null) {
                i10 = R.id.antivirus_unsubscribe_divider;
                LinearLayout linearLayout = (LinearLayout) d.a(view2, R.id.antivirus_unsubscribe_divider);
                if (linearLayout != null) {
                    i10 = R.id.antivirus_unsubscribe_fcv;
                    FragmentContainerView fragmentContainerView3 = (FragmentContainerView) d.a(view2, R.id.antivirus_unsubscribe_fcv);
                    if (fragmentContainerView3 != null) {
                        i10 = R.id.banner_container_fl;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.banner_container_fl);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.call_log_fcv;
                            FragmentContainerView fragmentContainerView4 = (FragmentContainerView) d.a(view2, R.id.call_log_fcv);
                            if (fragmentContainerView4 != null) {
                                i10 = R.id.change_network_cv;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.change_network_cv);
                                if (tPConstraintCardView2 != null) {
                                    i10 = R.id.change_network_tv;
                                    TextView textView = (TextView) d.a(view2, R.id.change_network_tv);
                                    if (textView != null) {
                                        i10 = R.id.clients_fcv;
                                        FragmentContainerView fragmentContainerView5 = (FragmentContainerView) d.a(view2, R.id.clients_fcv);
                                        if (fragmentContainerView5 != null) {
                                            i10 = R.id.device_fcv;
                                            FragmentContainerView fragmentContainerView6 = (FragmentContainerView) d.a(view2, R.id.device_fcv);
                                            if (fragmentContainerView6 != null) {
                                                i10 = R.id.device_status_fcv;
                                                FragmentContainerView fragmentContainerView7 = (FragmentContainerView) d.a(view2, R.id.device_status_fcv);
                                                if (fragmentContainerView7 != null) {
                                                    i10 = R.id.easy_mesh_agent_fcv;
                                                    FragmentContainerView fragmentContainerView8 = (FragmentContainerView) d.a(view2, R.id.easy_mesh_agent_fcv);
                                                    if (fragmentContainerView8 != null) {
                                                        i10 = R.id.eco_mode_advanced_fcv;
                                                        FragmentContainerView fragmentContainerView9 = (FragmentContainerView) d.a(view2, R.id.eco_mode_advanced_fcv);
                                                        if (fragmentContainerView9 != null) {
                                                            i10 = R.id.eco_mode_fcv;
                                                            FragmentContainerView fragmentContainerView10 = (FragmentContainerView) d.a(view2, R.id.eco_mode_fcv);
                                                            if (fragmentContainerView10 != null) {
                                                                i10 = R.id.entry_card_rv;
                                                                RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.entry_card_rv);
                                                                if (recyclerView != null) {
                                                                    i10 = R.id.loading_indicator;
                                                                    TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, R.id.loading_indicator);
                                                                    if (tPLoadingIndicator != null) {
                                                                        i10 = R.id.network_nsv;
                                                                        NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.network_nsv);
                                                                        if (nestedScrollView != null) {
                                                                            i10 = R.id.network_refresh_layout;
                                                                            TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view2, R.id.network_refresh_layout);
                                                                            if (tPRefreshLayout != null) {
                                                                                i10 = R.id.network_top_bar;
                                                                                View a10 = d.a(view2, R.id.network_top_bar);
                                                                                if (a10 != null) {
                                                                                    e8 a11 = e8.a(a10);
                                                                                    i10 = R.id.qos_fcv;
                                                                                    FragmentContainerView fragmentContainerView11 = (FragmentContainerView) d.a(view2, R.id.qos_fcv);
                                                                                    if (fragmentContainerView11 != null) {
                                                                                        i10 = R.id.smart_client_fcv;
                                                                                        FragmentContainerView fragmentContainerView12 = (FragmentContainerView) d.a(view2, R.id.smart_client_fcv);
                                                                                        if (fragmentContainerView12 != null) {
                                                                                            i10 = R.id.smart_guide_fcv;
                                                                                            FragmentContainerView fragmentContainerView13 = (FragmentContainerView) d.a(view2, R.id.smart_guide_fcv);
                                                                                            if (fragmentContainerView13 != null) {
                                                                                                i10 = R.id.voice_mail_fcv;
                                                                                                FragmentContainerView fragmentContainerView14 = (FragmentContainerView) d.a(view2, R.id.voice_mail_fcv);
                                                                                                if (fragmentContainerView14 != null) {
                                                                                                    return new ad((ImmersiveCoordinatorLayout) view2, fragmentContainerView, fragmentContainerView2, linearLayout, fragmentContainerView3, tPConstraintCardView, fragmentContainerView4, tPConstraintCardView2, textView, fragmentContainerView5, fragmentContainerView6, fragmentContainerView7, fragmentContainerView8, fragmentContainerView9, fragmentContainerView10, recyclerView, tPLoadingIndicator, nestedScrollView, tPRefreshLayout, a11, fragmentContainerView11, fragmentContainerView12, fragmentContainerView13, fragmentContainerView14);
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
    public static ad c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ad d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_network_scaffold, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ImmersiveCoordinatorLayout getRoot() {
        return this.f80499a;
    }
}
