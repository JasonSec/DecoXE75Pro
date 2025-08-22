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
import com.google.android.material.button.MaterialButton;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.lib.networktoolsbox.c;
import t1.d;

public final class c implements t1.c {
    @NonNull
    public final TPTextView A;
    @NonNull
    public final TPTextView B;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f66280a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f66281b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialButton f66282c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f66283d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f66284e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final CoordinatorLayout f66285f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f66286g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f66287h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f66288i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f66289j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f66290k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f66291l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final LottieAnimationView f66292m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ProgressBar f66293n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPMaterialToolBar f66294o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f66295p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f66296q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Layer f66297r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f66298s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f66299t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final Layer f66300u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f66301v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f66302w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f66303x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f66304y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TPTextView f66305z;

    private c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull MaterialButton materialButton, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull LottieAnimationView lottieAnimationView, @NonNull ProgressBar progressBar, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Layer layer, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull Layer layer2, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TPTextView tPTextView, @NonNull TPTextView tPTextView2, @NonNull TPTextView tPTextView3) {
        this.f66280a = coordinatorLayout;
        this.f66281b = appBarLayout;
        this.f66282c = materialButton;
        this.f66283d = recyclerView;
        this.f66284e = constraintLayout;
        this.f66285f = coordinatorLayout2;
        this.f66286g = constraintLayout2;
        this.f66287h = constraintLayout3;
        this.f66288i = tPCollapsingToolbarLayout;
        this.f66289j = imageView;
        this.f66290k = imageView2;
        this.f66291l = imageView3;
        this.f66292m = lottieAnimationView;
        this.f66293n = progressBar;
        this.f66294o = tPMaterialToolBar;
        this.f66295p = textView;
        this.f66296q = textView2;
        this.f66297r = layer;
        this.f66298s = textView3;
        this.f66299t = textView4;
        this.f66300u = layer2;
        this.f66301v = textView5;
        this.f66302w = textView6;
        this.f66303x = textView7;
        this.f66304y = textView8;
        this.f66305z = tPTextView;
        this.A = tPTextView2;
        this.B = tPTextView3;
    }

    @NonNull
    public static c a(@NonNull View view) {
        View view2 = view;
        int i10 = c.i.appbar_layout;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, i10);
        if (appBarLayout != null) {
            i10 = c.i.btn_detect_manually;
            MaterialButton materialButton = (MaterialButton) d.a(view2, i10);
            if (materialButton != null) {
                i10 = c.i.camera_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view2, i10);
                if (recyclerView != null) {
                    i10 = c.i.cl_no_network;
                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                    if (constraintLayout != null) {
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view2;
                        i10 = c.i.cl_scan_header;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, i10);
                        if (constraintLayout2 != null) {
                            i10 = c.i.cl_scan_radar;
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) d.a(view2, i10);
                            if (constraintLayout3 != null) {
                                i10 = c.i.collapsing_layout;
                                TPCollapsingToolbarLayout tPCollapsingToolbarLayout = (TPCollapsingToolbarLayout) d.a(view2, i10);
                                if (tPCollapsingToolbarLayout != null) {
                                    i10 = c.i.iv_back;
                                    ImageView imageView = (ImageView) d.a(view2, i10);
                                    if (imageView != null) {
                                        i10 = c.i.iv_no_result;
                                        ImageView imageView2 = (ImageView) d.a(view2, i10);
                                        if (imageView2 != null) {
                                            i10 = c.i.iv_retry;
                                            ImageView imageView3 = (ImageView) d.a(view2, i10);
                                            if (imageView3 != null) {
                                                i10 = c.i.lottie_anim_view;
                                                LottieAnimationView lottieAnimationView = (LottieAnimationView) d.a(view2, i10);
                                                if (lottieAnimationView != null) {
                                                    i10 = c.i.progess_bar_header;
                                                    ProgressBar progressBar = (ProgressBar) d.a(view2, i10);
                                                    if (progressBar != null) {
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
                                                                                                    i10 = c.i.tv_ssid_anim;
                                                                                                    TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                                                                                    if (tPTextView != null) {
                                                                                                        i10 = c.i.tv_ssid_header;
                                                                                                        TPTextView tPTextView2 = (TPTextView) d.a(view2, i10);
                                                                                                        if (tPTextView2 != null) {
                                                                                                            i10 = c.i.tv_ssid_radar;
                                                                                                            TPTextView tPTextView3 = (TPTextView) d.a(view2, i10);
                                                                                                            if (tPTextView3 != null) {
                                                                                                                return new c(coordinatorLayout, appBarLayout, materialButton, recyclerView, constraintLayout, coordinatorLayout, constraintLayout2, constraintLayout3, tPCollapsingToolbarLayout, imageView, imageView2, imageView3, lottieAnimationView, progressBar, tPMaterialToolBar, textView, textView2, layer, textView3, textView4, layer2, textView5, textView6, textView7, textView8, tPTextView, tPTextView2, tPTextView3);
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
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_camera_detection, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f66280a;
    }
}
