package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.speedTest.view.SpeedTestShowView;
import com.tplink.lib.networktoolsbox.ui.speedTest.view.game.view.GameView;
import t1.c;
import t1.d;

public final class p implements c {
    @NonNull
    public final TextView A;
    @NonNull
    public final TextView B;
    @NonNull
    public final TextView C;
    @NonNull
    public final TextView D;
    @NonNull
    public final TextView E;
    @NonNull
    public final TextView F;
    @NonNull
    public final TextView G;
    @NonNull
    public final TextView H;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66626a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f66627b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f66628c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final GameView f66629d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f66630e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f66631f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f66632g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f66633h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f66634i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ConstraintLayout f66635j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f66636k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Group f66637l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final LinearLayout f66638m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ProgressBar f66639n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final SpeedTestShowView f66640o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Group f66641p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final LottieAnimationView f66642q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final MaterialToolbar f66643r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f66644s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f66645t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f66646u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f66647v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f66648w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f66649x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f66650y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f66651z;

    private p(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Group group, @NonNull GameView gameView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull ImageView imageView5, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull Group group2, @NonNull LinearLayout linearLayout, @NonNull ProgressBar progressBar, @NonNull SpeedTestShowView speedTestShowView, @NonNull Group group3, @NonNull LottieAnimationView lottieAnimationView, @NonNull MaterialToolbar materialToolbar, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull TextView textView15, @NonNull TextView textView16, @NonNull TextView textView17) {
        this.f66626a = constraintLayout;
        this.f66627b = textView;
        this.f66628c = group;
        this.f66629d = gameView;
        this.f66630e = imageView;
        this.f66631f = imageView2;
        this.f66632g = imageView3;
        this.f66633h = imageView4;
        this.f66634i = imageView5;
        this.f66635j = constraintLayout2;
        this.f66636k = constraintLayout3;
        this.f66637l = group2;
        this.f66638m = linearLayout;
        this.f66639n = progressBar;
        this.f66640o = speedTestShowView;
        this.f66641p = group3;
        this.f66642q = lottieAnimationView;
        this.f66643r = materialToolbar;
        this.f66644s = textView2;
        this.f66645t = textView3;
        this.f66646u = textView4;
        this.f66647v = textView5;
        this.f66648w = textView6;
        this.f66649x = textView7;
        this.f66650y = textView8;
        this.f66651z = textView9;
        this.A = textView10;
        this.B = textView11;
        this.C = textView12;
        this.D = textView13;
        this.E = textView14;
        this.F = textView15;
        this.G = textView16;
        this.H = textView17;
    }

    @NonNull
    public static p a(@NonNull View view) {
        View view2 = view;
        int i10 = c.i.btn_go;
        TextView textView = (TextView) d.a(view2, i10);
        if (textView != null) {
            i10 = c.i.dashboard_group;
            Group group = (Group) d.a(view2, i10);
            if (group != null) {
                i10 = c.i.game_view;
                GameView gameView = (GameView) d.a(view2, i10);
                if (gameView != null) {
                    i10 = c.i.iv_dashboard;
                    ImageView imageView = (ImageView) d.a(view2, i10);
                    if (imageView != null) {
                        i10 = c.i.iv_dashboard_pointer;
                        ImageView imageView2 = (ImageView) d.a(view2, i10);
                        if (imageView2 != null) {
                            i10 = c.i.iv_next;
                            ImageView imageView3 = (ImageView) d.a(view2, i10);
                            if (imageView3 != null) {
                                i10 = c.i.iv_no_network;
                                ImageView imageView4 = (ImageView) d.a(view2, i10);
                                if (imageView4 != null) {
                                    i10 = c.i.iv_speed_ometer_bg;
                                    ImageView imageView5 = (ImageView) d.a(view2, i10);
                                    if (imageView5 != null) {
                                        i10 = c.i.no_network_cl;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                                        if (constraintLayout != null) {
                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) view2;
                                            i10 = c.i.score_group;
                                            Group group2 = (Group) d.a(view2, i10);
                                            if (group2 != null) {
                                                i10 = c.i.score_ly;
                                                LinearLayout linearLayout = (LinearLayout) d.a(view2, i10);
                                                if (linearLayout != null) {
                                                    i10 = c.i.server_scanning_pb;
                                                    ProgressBar progressBar = (ProgressBar) d.a(view2, i10);
                                                    if (progressBar != null) {
                                                        i10 = c.i.show_view;
                                                        SpeedTestShowView speedTestShowView = (SpeedTestShowView) d.a(view2, i10);
                                                        if (speedTestShowView != null) {
                                                            i10 = c.i.show_view_group;
                                                            Group group3 = (Group) d.a(view2, i10);
                                                            if (group3 != null) {
                                                                i10 = c.i.speed_start_gesture_anim;
                                                                LottieAnimationView lottieAnimationView = (LottieAnimationView) d.a(view2, i10);
                                                                if (lottieAnimationView != null) {
                                                                    i10 = c.i.toolbar;
                                                                    MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view2, i10);
                                                                    if (materialToolbar != null) {
                                                                        i10 = c.i.tv_best_score;
                                                                        TextView textView2 = (TextView) d.a(view2, i10);
                                                                        if (textView2 != null) {
                                                                            i10 = c.i.tv_current_score;
                                                                            TextView textView3 = (TextView) d.a(view2, i10);
                                                                            if (textView3 != null) {
                                                                                i10 = c.i.tv_download_speed;
                                                                                TextView textView4 = (TextView) d.a(view2, i10);
                                                                                if (textView4 != null) {
                                                                                    i10 = c.i.tv_download_speed_unit;
                                                                                    TextView textView5 = (TextView) d.a(view2, i10);
                                                                                    if (textView5 != null) {
                                                                                        i10 = c.i.tv_no_network_tips;
                                                                                        TextView textView6 = (TextView) d.a(view2, i10);
                                                                                        if (textView6 != null) {
                                                                                            i10 = c.i.tv_ping_delay;
                                                                                            TextView textView7 = (TextView) d.a(view2, i10);
                                                                                            if (textView7 != null) {
                                                                                                i10 = c.i.tv_server;
                                                                                                TextView textView8 = (TextView) d.a(view2, i10);
                                                                                                if (textView8 != null) {
                                                                                                    i10 = c.i.tv_server_detail;
                                                                                                    TextView textView9 = (TextView) d.a(view2, i10);
                                                                                                    if (textView9 != null) {
                                                                                                        i10 = c.i.tv_server_link;
                                                                                                        TextView textView10 = (TextView) d.a(view2, i10);
                                                                                                        if (textView10 != null) {
                                                                                                            i10 = c.i.tv_speed_unit;
                                                                                                            TextView textView11 = (TextView) d.a(view2, i10);
                                                                                                            if (textView11 != null) {
                                                                                                                i10 = c.i.tv_speed_value;
                                                                                                                TextView textView12 = (TextView) d.a(view2, i10);
                                                                                                                if (textView12 != null) {
                                                                                                                    i10 = c.i.tv_test_name;
                                                                                                                    TextView textView13 = (TextView) d.a(view2, i10);
                                                                                                                    if (textView13 != null) {
                                                                                                                        i10 = c.i.tv_tips;
                                                                                                                        TextView textView14 = (TextView) d.a(view2, i10);
                                                                                                                        if (textView14 != null) {
                                                                                                                            i10 = c.i.tv_upload_speed;
                                                                                                                            TextView textView15 = (TextView) d.a(view2, i10);
                                                                                                                            if (textView15 != null) {
                                                                                                                                i10 = c.i.tv_upload_speed_unit;
                                                                                                                                TextView textView16 = (TextView) d.a(view2, i10);
                                                                                                                                if (textView16 != null) {
                                                                                                                                    i10 = c.i.tv_wifi_name;
                                                                                                                                    TextView textView17 = (TextView) d.a(view2, i10);
                                                                                                                                    if (textView17 != null) {
                                                                                                                                        return new p(constraintLayout2, textView, group, gameView, imageView, imageView2, imageView3, imageView4, imageView5, constraintLayout, constraintLayout2, group2, linearLayout, progressBar, speedTestShowView, group3, lottieAnimationView, materialToolbar, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17);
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
    public static p c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_speed_test, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66626a;
    }
}
