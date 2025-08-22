package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class q implements c {
    @NonNull
    public final TPTextView A;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f66668a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f66669b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f66670c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f66671d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f66672e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LottieAnimationView f66673f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f66674g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ProgressBar f66675h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final CoordinatorLayout f66676i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RecyclerView f66677j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final AppBarLayout f66678k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f66679l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPMaterialToolBar f66680m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f66681n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f66682o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Layer f66683p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f66684q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f66685r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final Layer f66686s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f66687t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f66688u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f66689v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f66690w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f66691x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPTextView f66692y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TPTextView f66693z;

    private q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull LottieAnimationView lottieAnimationView, @NonNull ConstraintLayout constraintLayout3, @NonNull ProgressBar progressBar, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull RecyclerView recyclerView, @NonNull AppBarLayout appBarLayout, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Layer layer, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull Layer layer2, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TPTextView tPTextView, @NonNull TPTextView tPTextView2, @NonNull TPTextView tPTextView3) {
        this.f66668a = coordinatorLayout;
        this.f66669b = constraintLayout;
        this.f66670c = constraintLayout2;
        this.f66671d = imageView;
        this.f66672e = imageView2;
        this.f66673f = lottieAnimationView;
        this.f66674g = constraintLayout3;
        this.f66675h = progressBar;
        this.f66676i = coordinatorLayout2;
        this.f66677j = recyclerView;
        this.f66678k = appBarLayout;
        this.f66679l = tPCollapsingToolbarLayout;
        this.f66680m = tPMaterialToolBar;
        this.f66681n = textView;
        this.f66682o = textView2;
        this.f66683p = layer;
        this.f66684q = textView3;
        this.f66685r = textView4;
        this.f66686s = layer2;
        this.f66687t = textView5;
        this.f66688u = textView6;
        this.f66689v = textView7;
        this.f66690w = textView8;
        this.f66691x = textView9;
        this.f66692y = tPTextView;
        this.f66693z = tPTextView2;
        this.A = tPTextView3;
    }

    @NonNull
    public static q a(@NonNull View view) {
        View view2 = view;
        int i10 = c.i.cl_scan_header;
        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
        if (constraintLayout != null) {
            i10 = c.i.cl_scan_radar;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, i10);
            if (constraintLayout2 != null) {
                i10 = c.i.iv_no_result;
                ImageView imageView = (ImageView) d.a(view2, i10);
                if (imageView != null) {
                    i10 = c.i.iv_retry;
                    ImageView imageView2 = (ImageView) d.a(view2, i10);
                    if (imageView2 != null) {
                        i10 = c.i.lottie_anim_view;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) d.a(view2, i10);
                        if (lottieAnimationView != null) {
                            i10 = c.i.no_network_cl;
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) d.a(view2, i10);
                            if (constraintLayout3 != null) {
                                i10 = c.i.progess_bar_header;
                                ProgressBar progressBar = (ProgressBar) d.a(view2, i10);
                                if (progressBar != null) {
                                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view2;
                                    i10 = c.i.scan_result_rv;
                                    RecyclerView recyclerView = (RecyclerView) d.a(view2, i10);
                                    if (recyclerView != null) {
                                        i10 = c.i.scanner_appbar_layout;
                                        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, i10);
                                        if (appBarLayout != null) {
                                            i10 = c.i.scanner_collapsing_layout;
                                            TPCollapsingToolbarLayout tPCollapsingToolbarLayout = (TPCollapsingToolbarLayout) d.a(view2, i10);
                                            if (tPCollapsingToolbarLayout != null) {
                                                i10 = c.i.toolbar;
                                                TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, i10);
                                                if (tPMaterialToolBar != null) {
                                                    i10 = c.i.tv_device_found_header;
                                                    TextView textView = (TextView) d.a(view2, i10);
                                                    if (textView != null) {
                                                        i10 = c.i.tv_device_found_radar;
                                                        TextView textView2 = (TextView) d.a(view2, i10);
                                                        if (textView2 != null) {
                                                            i10 = c.i.tv_header_percent_ly;
                                                            Layer layer = (Layer) d.a(view2, i10);
                                                            if (layer != null) {
                                                                i10 = c.i.tv_percent_anim;
                                                                TextView textView3 = (TextView) d.a(view2, i10);
                                                                if (textView3 != null) {
                                                                    i10 = c.i.tv_percent_header;
                                                                    TextView textView4 = (TextView) d.a(view2, i10);
                                                                    if (textView4 != null) {
                                                                        i10 = c.i.tv_percent_ly;
                                                                        Layer layer2 = (Layer) d.a(view2, i10);
                                                                        if (layer2 != null) {
                                                                            i10 = c.i.tv_percent_radar;
                                                                            TextView textView5 = (TextView) d.a(view2, i10);
                                                                            if (textView5 != null) {
                                                                                i10 = c.i.tv_progress_anim;
                                                                                TextView textView6 = (TextView) d.a(view2, i10);
                                                                                if (textView6 != null) {
                                                                                    i10 = c.i.tv_progress_header;
                                                                                    TextView textView7 = (TextView) d.a(view2, i10);
                                                                                    if (textView7 != null) {
                                                                                        i10 = c.i.tv_progress_radar;
                                                                                        TextView textView8 = (TextView) d.a(view2, i10);
                                                                                        if (textView8 != null) {
                                                                                            i10 = c.i.tv_scan_camera_tip;
                                                                                            TextView textView9 = (TextView) d.a(view2, i10);
                                                                                            if (textView9 != null) {
                                                                                                i10 = c.i.tv_ssid_anim;
                                                                                                TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                                                                                if (tPTextView != null) {
                                                                                                    i10 = c.i.tv_ssid_header;
                                                                                                    TPTextView tPTextView2 = (TPTextView) d.a(view2, i10);
                                                                                                    if (tPTextView2 != null) {
                                                                                                        i10 = c.i.tv_ssid_radar;
                                                                                                        TPTextView tPTextView3 = (TPTextView) d.a(view2, i10);
                                                                                                        if (tPTextView3 != null) {
                                                                                                            return new q(coordinatorLayout, constraintLayout, constraintLayout2, imageView, imageView2, lottieAnimationView, constraintLayout3, progressBar, coordinatorLayout, recyclerView, appBarLayout, tPCollapsingToolbarLayout, tPMaterialToolBar, textView, textView2, layer, textView3, textView4, layer2, textView5, textView6, textView7, textView8, textView9, tPTextView, tPTextView2, tPTextView3);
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
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_terminal_search, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f66668a;
    }
}
