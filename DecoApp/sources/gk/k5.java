package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.layout.TPView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class k5 implements c {
    @NonNull
    public final ImageView A;
    @NonNull
    public final ek B;
    @NonNull
    public final ek C;
    @NonNull
    public final TextView D;
    @NonNull
    public final TextView E;
    @NonNull
    public final TPConstraintCardView F;
    @NonNull
    public final TextView G;
    @NonNull
    public final TextView H;
    @NonNull
    public final Button I;
    @NonNull
    public final TPConstraintCardView J;
    @NonNull
    public final RecyclerView K;
    @NonNull
    public final TextView L;
    @NonNull
    public final TextView M;
    @NonNull
    public final TPView P;
    @NonNull
    public final Button Q;
    @NonNull
    public final Group S;
    @NonNull
    public final TextView W;
    @NonNull
    public final ConstraintLayout X;
    @NonNull
    public final NestedScrollView Y;
    @NonNull
    public final TPMaterialToolBar Z;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f83105a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83106b;
    @NonNull

    /* renamed from: b1  reason: collision with root package name */
    public final ImageView f83107b1;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f83108c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83109d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f83110e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final AppBarLayout f83111f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final CoordinatorLayout f83112g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f83113h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f83114i;
    @NonNull

    /* renamed from: i1  reason: collision with root package name */
    public final TextView f83115i1;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Barrier f83116j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f83117k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f83118l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f83119m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f83120n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f83121o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f83122p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPConstraintCardView f83123q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final RecyclerView f83124r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f83125s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f83126t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final ImageView f83127u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f83128v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final Group f83129w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final GridLayout f83130x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final ImageView f83131y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final ImageView f83132z;

    private k5(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull AppBarLayout appBarLayout, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView2, @NonNull Barrier barrier, @NonNull Button button, @NonNull Button button2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView5, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull RecyclerView recyclerView2, @NonNull TextView textView6, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull ImageView imageView, @NonNull TextView textView7, @NonNull Group group, @NonNull GridLayout gridLayout, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull ek ekVar, @NonNull ek ekVar2, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull Button button3, @NonNull TPConstraintCardView tPConstraintCardView6, @NonNull RecyclerView recyclerView3, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull TPView tPView, @NonNull Button button4, @NonNull Group group2, @NonNull TextView textView14, @NonNull ConstraintLayout constraintLayout, @NonNull NestedScrollView nestedScrollView, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull ImageView imageView5, @NonNull TextView textView15) {
        this.f83105a = coordinatorLayout;
        this.f83106b = tPConstraintCardView;
        this.f83108c = recyclerView;
        this.f83109d = textView;
        this.f83110e = tPTextView;
        this.f83111f = appBarLayout;
        this.f83112g = coordinatorLayout2;
        this.f83113h = tPConstraintCardView2;
        this.f83114i = textView2;
        this.f83116j = barrier;
        this.f83117k = button;
        this.f83118l = button2;
        this.f83119m = textView3;
        this.f83120n = textView4;
        this.f83121o = tPConstraintCardView3;
        this.f83122p = textView5;
        this.f83123q = tPConstraintCardView4;
        this.f83124r = recyclerView2;
        this.f83125s = textView6;
        this.f83126t = tPCollapsingToolbarLayout;
        this.f83127u = imageView;
        this.f83128v = textView7;
        this.f83129w = group;
        this.f83130x = gridLayout;
        this.f83131y = imageView2;
        this.f83132z = imageView3;
        this.A = imageView4;
        this.B = ekVar;
        this.C = ekVar2;
        this.D = textView8;
        this.E = textView9;
        this.F = tPConstraintCardView5;
        this.G = textView10;
        this.H = textView11;
        this.I = button3;
        this.J = tPConstraintCardView6;
        this.K = recyclerView3;
        this.L = textView12;
        this.M = textView13;
        this.P = tPView;
        this.Q = button4;
        this.S = group2;
        this.W = textView14;
        this.X = constraintLayout;
        this.Y = nestedScrollView;
        this.Z = tPMaterialToolBar;
        this.f83107b1 = imageView5;
        this.f83115i1 = textView15;
    }

    @NonNull
    public static k5 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.accelerate_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.accelerate_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.accelerate_card_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.accelerate_card_rv);
            if (recyclerView != null) {
                i10 = R.id.accelerate_card_title;
                TextView textView = (TextView) d.a(view2, R.id.accelerate_card_title);
                if (textView != null) {
                    i10 = R.id.accelerate_network_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view2, R.id.accelerate_network_tv);
                    if (tPTextView != null) {
                        i10 = R.id.appbar;
                        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, R.id.appbar);
                        if (appBarLayout != null) {
                            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view2;
                            i10 = R.id.bandwidth_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.bandwidth_card);
                            if (tPConstraintCardView2 != null) {
                                i10 = R.id.bandwidth_subtitle;
                                TextView textView2 = (TextView) d.a(view2, R.id.bandwidth_subtitle);
                                if (textView2 != null) {
                                    i10 = R.id.barrier;
                                    Barrier barrier = (Barrier) d.a(view2, R.id.barrier);
                                    if (barrier != null) {
                                        i10 = R.id.btn_client_acceleration_enable;
                                        Button button = (Button) d.a(view2, R.id.btn_client_acceleration_enable);
                                        if (button != null) {
                                            i10 = R.id.btn_turn_off;
                                            Button button2 = (Button) d.a(view2, R.id.btn_turn_off);
                                            if (button2 != null) {
                                                i10 = R.id.client_acceleration_content;
                                                TextView textView3 = (TextView) d.a(view2, R.id.client_acceleration_content);
                                                if (textView3 != null) {
                                                    i10 = R.id.client_acceleration_subtitle;
                                                    TextView textView4 = (TextView) d.a(view2, R.id.client_acceleration_subtitle);
                                                    if (textView4 != null) {
                                                        i10 = R.id.client_card;
                                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.client_card);
                                                        if (tPConstraintCardView3 != null) {
                                                            i10 = R.id.client_card_omit_tv;
                                                            TextView textView5 = (TextView) d.a(view2, R.id.client_card_omit_tv);
                                                            if (textView5 != null) {
                                                                i10 = R.id.client_enable_card;
                                                                TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.client_enable_card);
                                                                if (tPConstraintCardView4 != null) {
                                                                    i10 = R.id.client_icon_rv;
                                                                    RecyclerView recyclerView2 = (RecyclerView) d.a(view2, R.id.client_icon_rv);
                                                                    if (recyclerView2 != null) {
                                                                        i10 = R.id.client_subtitle;
                                                                        TextView textView6 = (TextView) d.a(view2, R.id.client_subtitle);
                                                                        if (textView6 != null) {
                                                                            i10 = R.id.collapsing_toolbar;
                                                                            TPCollapsingToolbarLayout tPCollapsingToolbarLayout = (TPCollapsingToolbarLayout) d.a(view2, R.id.collapsing_toolbar);
                                                                            if (tPCollapsingToolbarLayout != null) {
                                                                                i10 = R.id.download_icon;
                                                                                ImageView imageView = (ImageView) d.a(view2, R.id.download_icon);
                                                                                if (imageView != null) {
                                                                                    i10 = R.id.download_speed_tv;
                                                                                    TextView textView7 = (TextView) d.a(view2, R.id.download_speed_tv);
                                                                                    if (textView7 != null) {
                                                                                        i10 = R.id.enable_group;
                                                                                        Group group = (Group) d.a(view2, R.id.enable_group);
                                                                                        if (group != null) {
                                                                                            i10 = R.id.gl_bandwidth;
                                                                                            GridLayout gridLayout = (GridLayout) d.a(view2, R.id.gl_bandwidth);
                                                                                            if (gridLayout != null) {
                                                                                                i10 = R.id.image_client_acceleration;
                                                                                                ImageView imageView2 = (ImageView) d.a(view2, R.id.image_client_acceleration);
                                                                                                if (imageView2 != null) {
                                                                                                    i10 = R.id.image_network_acceleration;
                                                                                                    ImageView imageView3 = (ImageView) d.a(view2, R.id.image_network_acceleration);
                                                                                                    if (imageView3 != null) {
                                                                                                        i10 = R.id.image_rocket;
                                                                                                        ImageView imageView4 = (ImageView) d.a(view2, R.id.image_rocket);
                                                                                                        if (imageView4 != null) {
                                                                                                            i10 = R.id.manager_note_tip_layout;
                                                                                                            View a10 = d.a(view2, R.id.manager_note_tip_layout);
                                                                                                            if (a10 != null) {
                                                                                                                ek a11 = ek.a(a10);
                                                                                                                i10 = R.id.manager_tip_layout;
                                                                                                                View a12 = d.a(view2, R.id.manager_tip_layout);
                                                                                                                if (a12 != null) {
                                                                                                                    ek a13 = ek.a(a12);
                                                                                                                    i10 = R.id.network_acceleration_content;
                                                                                                                    TextView textView8 = (TextView) d.a(view2, R.id.network_acceleration_content);
                                                                                                                    if (textView8 != null) {
                                                                                                                        i10 = R.id.network_acceleration_subtitle;
                                                                                                                        TextView textView9 = (TextView) d.a(view2, R.id.network_acceleration_subtitle);
                                                                                                                        if (textView9 != null) {
                                                                                                                            i10 = R.id.network_card;
                                                                                                                            TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.network_card);
                                                                                                                            if (tPConstraintCardView5 != null) {
                                                                                                                                i10 = R.id.network_card_omit_tv;
                                                                                                                                TextView textView10 = (TextView) d.a(view2, R.id.network_card_omit_tv);
                                                                                                                                if (textView10 != null) {
                                                                                                                                    i10 = R.id.network_edit_tv;
                                                                                                                                    TextView textView11 = (TextView) d.a(view2, R.id.network_edit_tv);
                                                                                                                                    if (textView11 != null) {
                                                                                                                                        i10 = R.id.network_enable_btn;
                                                                                                                                        Button button3 = (Button) d.a(view2, R.id.network_enable_btn);
                                                                                                                                        if (button3 != null) {
                                                                                                                                            i10 = R.id.network_enable_card;
                                                                                                                                            TPConstraintCardView tPConstraintCardView6 = (TPConstraintCardView) d.a(view2, R.id.network_enable_card);
                                                                                                                                            if (tPConstraintCardView6 != null) {
                                                                                                                                                i10 = R.id.network_icon_rv;
                                                                                                                                                RecyclerView recyclerView3 = (RecyclerView) d.a(view2, R.id.network_icon_rv);
                                                                                                                                                if (recyclerView3 != null) {
                                                                                                                                                    i10 = R.id.network_subtitle;
                                                                                                                                                    TextView textView12 = (TextView) d.a(view2, R.id.network_subtitle);
                                                                                                                                                    if (textView12 != null) {
                                                                                                                                                        i10 = R.id.omit_tv;
                                                                                                                                                        TextView textView13 = (TextView) d.a(view2, R.id.omit_tv);
                                                                                                                                                        if (textView13 != null) {
                                                                                                                                                            i10 = R.id.qos_bg_iv;
                                                                                                                                                            TPView tPView = (TPView) d.a(view2, R.id.qos_bg_iv);
                                                                                                                                                            if (tPView != null) {
                                                                                                                                                                i10 = R.id.qos_enable_bt;
                                                                                                                                                                Button button4 = (Button) d.a(view2, R.id.qos_enable_bt);
                                                                                                                                                                if (button4 != null) {
                                                                                                                                                                    i10 = R.id.qos_enable_group;
                                                                                                                                                                    Group group2 = (Group) d.a(view2, R.id.qos_enable_group);
                                                                                                                                                                    if (group2 != null) {
                                                                                                                                                                        i10 = R.id.qos_illusion_tv;
                                                                                                                                                                        TextView textView14 = (TextView) d.a(view2, R.id.qos_illusion_tv);
                                                                                                                                                                        if (textView14 != null) {
                                                                                                                                                                            i10 = R.id.qos_overview_cl;
                                                                                                                                                                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.qos_overview_cl);
                                                                                                                                                                            if (constraintLayout != null) {
                                                                                                                                                                                i10 = R.id.scroll_view;
                                                                                                                                                                                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.scroll_view);
                                                                                                                                                                                if (nestedScrollView != null) {
                                                                                                                                                                                    i10 = R.id.toolbar;
                                                                                                                                                                                    TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, R.id.toolbar);
                                                                                                                                                                                    if (tPMaterialToolBar != null) {
                                                                                                                                                                                        i10 = R.id.upload_icon;
                                                                                                                                                                                        ImageView imageView5 = (ImageView) d.a(view2, R.id.upload_icon);
                                                                                                                                                                                        if (imageView5 != null) {
                                                                                                                                                                                            i10 = R.id.upload_speed_tv;
                                                                                                                                                                                            TextView textView15 = (TextView) d.a(view2, R.id.upload_speed_tv);
                                                                                                                                                                                            if (textView15 != null) {
                                                                                                                                                                                                return new k5(coordinatorLayout, tPConstraintCardView, recyclerView, textView, tPTextView, appBarLayout, coordinatorLayout, tPConstraintCardView2, textView2, barrier, button, button2, textView3, textView4, tPConstraintCardView3, textView5, tPConstraintCardView4, recyclerView2, textView6, tPCollapsingToolbarLayout, imageView, textView7, group, gridLayout, imageView2, imageView3, imageView4, a11, a13, textView8, textView9, tPConstraintCardView5, textView10, textView11, button3, tPConstraintCardView6, recyclerView3, textView12, textView13, tPView, button4, group2, textView14, constraintLayout, nestedScrollView, tPMaterialToolBar, imageView5, textView15);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_qos_avira, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f83105a;
    }
}
