package k8;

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
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.layout.TPView;
import com.tplink.design.topbar.TPMaterialToolBar;
import t1.c;
import t1.d;

public final class j implements c {
    @NonNull
    public final TPConstraintCardView A;
    @NonNull
    public final TextView B;
    @NonNull
    public final TextView C;
    @NonNull
    public final ImageView D;
    @NonNull
    public final ImageView E;
    @NonNull
    public final ImageView F;
    @NonNull
    public final ConstraintLayout G;
    @NonNull
    public final TPLoadingIndicator H;
    @NonNull
    public final TPConstraintCardView I;
    @NonNull
    public final TextView J;
    @NonNull
    public final TextView K;
    @NonNull
    public final TextView L;
    @NonNull
    public final TextView M;
    @NonNull
    public final TPView P;
    @NonNull
    public final ConstraintLayout Q;
    @NonNull
    public final TPRefreshLayout S;
    @NonNull
    public final NestedScrollView V1;
    @NonNull
    public final CoordinatorLayout W;
    @NonNull
    public final TextView X;
    @NonNull
    public final TextView Y;
    @NonNull
    public final TPConstraintCardView Z;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f48482a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f48483b;
    @NonNull

    /* renamed from: b1  reason: collision with root package name */
    public final TextView f48484b1;
    @NonNull

    /* renamed from: b2  reason: collision with root package name */
    public final TPMaterialToolBar f48485b2;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f48486c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48487d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48488e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final AppBarLayout f48489f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f48490g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f48491h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Barrier f48492i;
    @NonNull

    /* renamed from: i1  reason: collision with root package name */
    public final TPConstraintCardView f48493i1;
    @NonNull

    /* renamed from: i2  reason: collision with root package name */
    public final ImageView f48494i2;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Button f48495j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f48496k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f48497l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f48498m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f48499n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f48500o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f48501p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPConstraintCardView f48502q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final RecyclerView f48503r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f48504s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPConstraintCardView f48505t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f48506u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final CollapsingToolbarLayout f48507v;
    @NonNull

    /* renamed from: v1  reason: collision with root package name */
    public final RecyclerView f48508v1;
    @NonNull

    /* renamed from: v2  reason: collision with root package name */
    public final TextView f48509v2;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final ImageView f48510w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f48511x;
    @NonNull

    /* renamed from: x1  reason: collision with root package name */
    public final ImageView f48512x1;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final GridLayout f48513y;
    @NonNull

    /* renamed from: y1  reason: collision with root package name */
    public final TextView f48514y1;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final Guideline f48515z;

    private j(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull AppBarLayout appBarLayout, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView3, @NonNull Barrier barrier, @NonNull Button button, @NonNull Button button2, @NonNull Button button3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView6, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull RecyclerView recyclerView2, @NonNull TextView textView7, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TextView textView8, @NonNull CollapsingToolbarLayout collapsingToolbarLayout, @NonNull ImageView imageView, @NonNull TextView textView9, @NonNull GridLayout gridLayout, @NonNull Guideline guideline, @NonNull TPConstraintCardView tPConstraintCardView6, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull ConstraintLayout constraintLayout, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPConstraintCardView tPConstraintCardView7, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull TextView textView15, @NonNull TPView tPView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull TextView textView16, @NonNull TextView textView17, @NonNull TPConstraintCardView tPConstraintCardView8, @NonNull TextView textView18, @NonNull TPConstraintCardView tPConstraintCardView9, @NonNull RecyclerView recyclerView3, @NonNull ImageView imageView5, @NonNull TextView textView19, @NonNull NestedScrollView nestedScrollView, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull ImageView imageView6, @NonNull TextView textView20) {
        this.f48482a = coordinatorLayout;
        this.f48483b = tPConstraintCardView;
        this.f48486c = recyclerView;
        this.f48487d = textView;
        this.f48488e = textView2;
        this.f48489f = appBarLayout;
        this.f48490g = tPConstraintCardView2;
        this.f48491h = textView3;
        this.f48492i = barrier;
        this.f48495j = button;
        this.f48496k = button2;
        this.f48497l = button3;
        this.f48498m = textView4;
        this.f48499n = textView5;
        this.f48500o = tPConstraintCardView3;
        this.f48501p = textView6;
        this.f48502q = tPConstraintCardView4;
        this.f48503r = recyclerView2;
        this.f48504s = textView7;
        this.f48505t = tPConstraintCardView5;
        this.f48506u = textView8;
        this.f48507v = collapsingToolbarLayout;
        this.f48510w = imageView;
        this.f48511x = textView9;
        this.f48513y = gridLayout;
        this.f48515z = guideline;
        this.A = tPConstraintCardView6;
        this.B = textView10;
        this.C = textView11;
        this.D = imageView2;
        this.E = imageView3;
        this.F = imageView4;
        this.G = constraintLayout;
        this.H = tPLoadingIndicator;
        this.I = tPConstraintCardView7;
        this.J = textView12;
        this.K = textView13;
        this.L = textView14;
        this.M = textView15;
        this.P = tPView;
        this.Q = constraintLayout2;
        this.S = tPRefreshLayout;
        this.W = coordinatorLayout2;
        this.X = textView16;
        this.Y = textView17;
        this.Z = tPConstraintCardView8;
        this.f48484b1 = textView18;
        this.f48493i1 = tPConstraintCardView9;
        this.f48508v1 = recyclerView3;
        this.f48512x1 = imageView5;
        this.f48514y1 = textView19;
        this.V1 = nestedScrollView;
        this.f48485b2 = tPMaterialToolBar;
        this.f48494i2 = imageView6;
        this.f48509v2 = textView20;
    }

    @NonNull
    public static j a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0337c.accelerate_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
        if (tPConstraintCardView != null) {
            i10 = c.C0337c.accelerate_card_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view2, i10);
            if (recyclerView != null) {
                i10 = c.C0337c.accelerate_card_title;
                TextView textView = (TextView) d.a(view2, i10);
                if (textView != null) {
                    i10 = c.C0337c.accelerate_scene_tv;
                    TextView textView2 = (TextView) d.a(view2, i10);
                    if (textView2 != null) {
                        i10 = c.C0337c.appbar;
                        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, i10);
                        if (appBarLayout != null) {
                            i10 = c.C0337c.bandwidth_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                            if (tPConstraintCardView2 != null) {
                                i10 = c.C0337c.bandwidth_subtitle;
                                TextView textView3 = (TextView) d.a(view2, i10);
                                if (textView3 != null) {
                                    i10 = c.C0337c.barrier;
                                    Barrier barrier = (Barrier) d.a(view2, i10);
                                    if (barrier != null) {
                                        i10 = c.C0337c.btn_client_acceleration_enable;
                                        Button button = (Button) d.a(view2, i10);
                                        if (button != null) {
                                            i10 = c.C0337c.btn_scene_acceleration_enable;
                                            Button button2 = (Button) d.a(view2, i10);
                                            if (button2 != null) {
                                                i10 = c.C0337c.btn_turn_off;
                                                Button button3 = (Button) d.a(view2, i10);
                                                if (button3 != null) {
                                                    i10 = c.C0337c.client_acceleration_content;
                                                    TextView textView4 = (TextView) d.a(view2, i10);
                                                    if (textView4 != null) {
                                                        i10 = c.C0337c.client_acceleration_subtitle;
                                                        TextView textView5 = (TextView) d.a(view2, i10);
                                                        if (textView5 != null) {
                                                            i10 = c.C0337c.client_card;
                                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                                                            if (tPConstraintCardView3 != null) {
                                                                i10 = c.C0337c.client_card_omit_tv;
                                                                TextView textView6 = (TextView) d.a(view2, i10);
                                                                if (textView6 != null) {
                                                                    i10 = c.C0337c.client_enable_card;
                                                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, i10);
                                                                    if (tPConstraintCardView4 != null) {
                                                                        i10 = c.C0337c.client_icon_rv;
                                                                        RecyclerView recyclerView2 = (RecyclerView) d.a(view2, i10);
                                                                        if (recyclerView2 != null) {
                                                                            i10 = c.C0337c.client_subtitle;
                                                                            TextView textView7 = (TextView) d.a(view2, i10);
                                                                            if (textView7 != null) {
                                                                                i10 = c.C0337c.client_support_priority_card;
                                                                                TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, i10);
                                                                                if (tPConstraintCardView5 != null) {
                                                                                    i10 = c.C0337c.client_support_priority_subtitle;
                                                                                    TextView textView8 = (TextView) d.a(view2, i10);
                                                                                    if (textView8 != null) {
                                                                                        i10 = c.C0337c.collapsing_toolbar;
                                                                                        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) d.a(view2, i10);
                                                                                        if (collapsingToolbarLayout != null) {
                                                                                            i10 = c.C0337c.download_icon;
                                                                                            ImageView imageView = (ImageView) d.a(view2, i10);
                                                                                            if (imageView != null) {
                                                                                                i10 = c.C0337c.download_speed_tv;
                                                                                                TextView textView9 = (TextView) d.a(view2, i10);
                                                                                                if (textView9 != null) {
                                                                                                    i10 = c.C0337c.gl_bandwidth;
                                                                                                    GridLayout gridLayout = (GridLayout) d.a(view2, i10);
                                                                                                    if (gridLayout != null) {
                                                                                                        i10 = c.C0337c.guide_line;
                                                                                                        Guideline guideline = (Guideline) d.a(view2, i10);
                                                                                                        if (guideline != null) {
                                                                                                            i10 = c.C0337c.high_priority_cv;
                                                                                                            TPConstraintCardView tPConstraintCardView6 = (TPConstraintCardView) d.a(view2, i10);
                                                                                                            if (tPConstraintCardView6 != null) {
                                                                                                                i10 = c.C0337c.high_priority_data_tv;
                                                                                                                TextView textView10 = (TextView) d.a(view2, i10);
                                                                                                                if (textView10 != null) {
                                                                                                                    i10 = c.C0337c.high_priority_tv;
                                                                                                                    TextView textView11 = (TextView) d.a(view2, i10);
                                                                                                                    if (textView11 != null) {
                                                                                                                        i10 = c.C0337c.image_client_acceleration;
                                                                                                                        ImageView imageView2 = (ImageView) d.a(view2, i10);
                                                                                                                        if (imageView2 != null) {
                                                                                                                            i10 = c.C0337c.image_rocket;
                                                                                                                            ImageView imageView3 = (ImageView) d.a(view2, i10);
                                                                                                                            if (imageView3 != null) {
                                                                                                                                i10 = c.C0337c.image_scene_acceleration;
                                                                                                                                ImageView imageView4 = (ImageView) d.a(view2, i10);
                                                                                                                                if (imageView4 != null) {
                                                                                                                                    i10 = c.C0337c.info_layout;
                                                                                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                                                                                                                                    if (constraintLayout != null) {
                                                                                                                                        i10 = c.C0337c.loading_indicator;
                                                                                                                                        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, i10);
                                                                                                                                        if (tPLoadingIndicator != null) {
                                                                                                                                            i10 = c.C0337c.low_priority_cv;
                                                                                                                                            TPConstraintCardView tPConstraintCardView7 = (TPConstraintCardView) d.a(view2, i10);
                                                                                                                                            if (tPConstraintCardView7 != null) {
                                                                                                                                                i10 = c.C0337c.low_priority_data_tv;
                                                                                                                                                TextView textView12 = (TextView) d.a(view2, i10);
                                                                                                                                                if (textView12 != null) {
                                                                                                                                                    i10 = c.C0337c.low_priority_tv;
                                                                                                                                                    TextView textView13 = (TextView) d.a(view2, i10);
                                                                                                                                                    if (textView13 != null) {
                                                                                                                                                        i10 = c.C0337c.manager_tip_tv;
                                                                                                                                                        TextView textView14 = (TextView) d.a(view2, i10);
                                                                                                                                                        if (textView14 != null) {
                                                                                                                                                            i10 = c.C0337c.omit_tv;
                                                                                                                                                            TextView textView15 = (TextView) d.a(view2, i10);
                                                                                                                                                            if (textView15 != null) {
                                                                                                                                                                i10 = c.C0337c.qos_bg_iv;
                                                                                                                                                                TPView tPView = (TPView) d.a(view2, i10);
                                                                                                                                                                if (tPView != null) {
                                                                                                                                                                    i10 = c.C0337c.qos_overview_cl;
                                                                                                                                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, i10);
                                                                                                                                                                    if (constraintLayout2 != null) {
                                                                                                                                                                        i10 = c.C0337c.refresh_lv;
                                                                                                                                                                        TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view2, i10);
                                                                                                                                                                        if (tPRefreshLayout != null) {
                                                                                                                                                                            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view2;
                                                                                                                                                                            i10 = c.C0337c.scene_acceleration_content;
                                                                                                                                                                            TextView textView16 = (TextView) d.a(view2, i10);
                                                                                                                                                                            if (textView16 != null) {
                                                                                                                                                                                i10 = c.C0337c.scene_acceleration_subtitle;
                                                                                                                                                                                TextView textView17 = (TextView) d.a(view2, i10);
                                                                                                                                                                                if (textView17 != null) {
                                                                                                                                                                                    i10 = c.C0337c.scene_card;
                                                                                                                                                                                    TPConstraintCardView tPConstraintCardView8 = (TPConstraintCardView) d.a(view2, i10);
                                                                                                                                                                                    if (tPConstraintCardView8 != null) {
                                                                                                                                                                                        i10 = c.C0337c.scene_card_omit_tv;
                                                                                                                                                                                        TextView textView18 = (TextView) d.a(view2, i10);
                                                                                                                                                                                        if (textView18 != null) {
                                                                                                                                                                                            i10 = c.C0337c.scene_enable_card;
                                                                                                                                                                                            TPConstraintCardView tPConstraintCardView9 = (TPConstraintCardView) d.a(view2, i10);
                                                                                                                                                                                            if (tPConstraintCardView9 != null) {
                                                                                                                                                                                                i10 = c.C0337c.scene_icon_rv;
                                                                                                                                                                                                RecyclerView recyclerView3 = (RecyclerView) d.a(view2, i10);
                                                                                                                                                                                                if (recyclerView3 != null) {
                                                                                                                                                                                                    i10 = c.C0337c.scene_icon_view;
                                                                                                                                                                                                    ImageView imageView5 = (ImageView) d.a(view2, i10);
                                                                                                                                                                                                    if (imageView5 != null) {
                                                                                                                                                                                                        i10 = c.C0337c.scene_subtitle;
                                                                                                                                                                                                        TextView textView19 = (TextView) d.a(view2, i10);
                                                                                                                                                                                                        if (textView19 != null) {
                                                                                                                                                                                                            i10 = c.C0337c.scroll_view;
                                                                                                                                                                                                            NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, i10);
                                                                                                                                                                                                            if (nestedScrollView != null) {
                                                                                                                                                                                                                i10 = c.C0337c.toolbar;
                                                                                                                                                                                                                TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, i10);
                                                                                                                                                                                                                if (tPMaterialToolBar != null) {
                                                                                                                                                                                                                    i10 = c.C0337c.upload_icon;
                                                                                                                                                                                                                    ImageView imageView6 = (ImageView) d.a(view2, i10);
                                                                                                                                                                                                                    if (imageView6 != null) {
                                                                                                                                                                                                                        i10 = c.C0337c.upload_speed_tv;
                                                                                                                                                                                                                        TextView textView20 = (TextView) d.a(view2, i10);
                                                                                                                                                                                                                        if (textView20 != null) {
                                                                                                                                                                                                                            return new j(coordinatorLayout, tPConstraintCardView, recyclerView, textView, textView2, appBarLayout, tPConstraintCardView2, textView3, barrier, button, button2, button3, textView4, textView5, tPConstraintCardView3, textView6, tPConstraintCardView4, recyclerView2, textView7, tPConstraintCardView5, textView8, collapsingToolbarLayout, imageView, textView9, gridLayout, guideline, tPConstraintCardView6, textView10, textView11, imageView2, imageView3, imageView4, constraintLayout, tPLoadingIndicator, tPConstraintCardView7, textView12, textView13, textView14, textView15, tPView, constraintLayout2, tPRefreshLayout, coordinatorLayout, textView16, textView17, tPConstraintCardView8, textView18, tPConstraintCardView9, recyclerView3, imageView5, textView19, nestedScrollView, tPMaterialToolBar, imageView6, textView20);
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
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_dpi_qos_overview, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f48482a;
    }
}
