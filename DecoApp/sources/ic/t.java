package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.airbnb.lottie.LottieAnimationView;
import com.github.mikephil.charting.charts.LineChart;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.button.MaterialButton;
import com.skydoves.progressview.ProgressView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.ui.dashboardview.view.DashboardView;
import com.tplink.lib.networktoolsbox.common.widget.TPRatingBar;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.view.SpeedTestShowView;
import t1.c;

public final class t implements c {
    @NonNull
    public final LottieAnimationView A;
    @NonNull
    public final TextView Ad;
    @NonNull
    public final TextView B;
    @NonNull
    public final TPTextView Bd;
    @NonNull
    public final View C;
    @NonNull
    public final TPRatingBar Cd;
    @NonNull
    public final LottieAnimationView D;
    @NonNull
    public final TextView E;
    @NonNull
    public final SpeedTestShowView E3;
    @NonNull
    public final TextView E4;
    @NonNull
    public final Layer F;
    @NonNull
    public final TextView G;
    @NonNull
    public final MaterialDivider G5;
    @NonNull
    public final TextView G6;
    @NonNull
    public final ImageView H;
    @NonNull
    public final ConstraintLayout I;
    @NonNull
    public final ConstraintLayout J;
    @NonNull
    public final TPTextView K;
    @NonNull
    public final LottieAnimationView L;
    @NonNull
    public final TextView M;
    @NonNull
    public final TextView M3;
    @NonNull
    public final TextView M4;
    @NonNull
    public final SpeedTestShowView M5;
    @NonNull
    public final ConstraintLayout O2;
    @NonNull
    public final Layer P;
    @NonNull
    public final TextView P7;
    @NonNull
    public final LinearLayout P9;
    @NonNull
    public final TextView Q;
    @NonNull
    public final ProgressView S;
    @NonNull
    public final DashboardView S4;
    @NonNull
    public final ImageView S7;
    @NonNull
    public final ConstraintLayout V1;
    @NonNull
    public final TextView V2;
    @NonNull
    public final LinearLayout W;
    @NonNull
    public final ImageButton X;
    @NonNull
    public final LottieAnimationView Y;
    @NonNull
    public final TextView Z;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f66756a;
    @NonNull

    /* renamed from: ad  reason: collision with root package name */
    public final TextView f66757ad;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f66758b;
    @NonNull

    /* renamed from: b1  reason: collision with root package name */
    public final TextView f66759b1;
    @NonNull

    /* renamed from: b2  reason: collision with root package name */
    public final TPTextView f66760b2;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f66761c;
    @NonNull

    /* renamed from: cc  reason: collision with root package name */
    public final TextView f66762cc;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f66763d;
    @NonNull

    /* renamed from: dc  reason: collision with root package name */
    public final SpeedTestShowView f66764dc;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f66765e;
    @NonNull

    /* renamed from: ed  reason: collision with root package name */
    public final TextView f66766ed;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f66767f;
    @NonNull

    /* renamed from: fd  reason: collision with root package name */
    public final TPMaterialToolBar f66768fd;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f66769g;
    @NonNull

    /* renamed from: gd  reason: collision with root package name */
    public final TextView f66770gd;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f66771h;
    @NonNull

    /* renamed from: hd  reason: collision with root package name */
    public final ImageView f66772hd;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f66773i;
    @NonNull

    /* renamed from: i1  reason: collision with root package name */
    public final TextView f66774i1;
    @NonNull

    /* renamed from: i2  reason: collision with root package name */
    public final LinearLayout f66775i2;
    @NonNull

    /* renamed from: id  reason: collision with root package name */
    public final FrameLayout f66776id;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageButton f66777j;
    @NonNull

    /* renamed from: jd  reason: collision with root package name */
    public final TextView f66778jd;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final LottieAnimationView f66779k;
    @NonNull

    /* renamed from: kd  reason: collision with root package name */
    public final TextView f66780kd;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f66781l;
    @NonNull

    /* renamed from: ld  reason: collision with root package name */
    public final Layer f66782ld;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final MaterialButton f66783m;
    @NonNull

    /* renamed from: md  reason: collision with root package name */
    public final TextView f66784md;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f66785n;
    @NonNull

    /* renamed from: nd  reason: collision with root package name */
    public final View f66786nd;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f66787o;
    @NonNull

    /* renamed from: od  reason: collision with root package name */
    public final TextView f66788od;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Layer f66789p;
    @NonNull

    /* renamed from: pc  reason: collision with root package name */
    public final TextView f66790pc;
    @NonNull

    /* renamed from: pd  reason: collision with root package name */
    public final Layer f66791pd;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final LineChart f66792q;
    @NonNull

    /* renamed from: qd  reason: collision with root package name */
    public final TextView f66793qd;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f66794r;
    @NonNull

    /* renamed from: rd  reason: collision with root package name */
    public final TextView f66795rd;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ConstraintLayout f66796s;
    @NonNull

    /* renamed from: sa  reason: collision with root package name */
    public final TextView f66797sa;
    @NonNull

    /* renamed from: sd  reason: collision with root package name */
    public final Layer f66798sd;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f66799t;
    @NonNull

    /* renamed from: td  reason: collision with root package name */
    public final TextView f66800td;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final ConstraintLayout f66801u;
    @NonNull

    /* renamed from: ud  reason: collision with root package name */
    public final TextView f66802ud;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f66803v;
    @NonNull

    /* renamed from: v1  reason: collision with root package name */
    public final TextView f66804v1;
    @NonNull

    /* renamed from: v2  reason: collision with root package name */
    public final NestedScrollView f66805v2;
    @NonNull

    /* renamed from: vd  reason: collision with root package name */
    public final Layer f66806vd;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPTextView f66807w;
    @NonNull

    /* renamed from: w2  reason: collision with root package name */
    public final LottieAnimationView f66808w2;
    @NonNull

    /* renamed from: w3  reason: collision with root package name */
    public final TPTextView f66809w3;
    @NonNull

    /* renamed from: wd  reason: collision with root package name */
    public final TextView f66810wd;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPConstraintCardView f66811x;
    @NonNull

    /* renamed from: x1  reason: collision with root package name */
    public final TextView f66812x1;
    @NonNull

    /* renamed from: x2  reason: collision with root package name */
    public final TextView f66813x2;
    @NonNull

    /* renamed from: xd  reason: collision with root package name */
    public final ConstraintLayout f66814xd;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final LinearLayout f66815y;
    @NonNull

    /* renamed from: y1  reason: collision with root package name */
    public final ImageView f66816y1;
    @NonNull

    /* renamed from: y2  reason: collision with root package name */
    public final ImageView f66817y2;
    @NonNull

    /* renamed from: yd  reason: collision with root package name */
    public final TextView f66818yd;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f66819z;
    @NonNull

    /* renamed from: zd  reason: collision with root package name */
    public final Layer f66820zd;

    private t(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull ConstraintLayout constraintLayout, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageButton imageButton, @NonNull LottieAnimationView lottieAnimationView, @NonNull ImageView imageView2, @NonNull MaterialButton materialButton, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull Layer layer, @NonNull LineChart lineChart, @NonNull TextView textView6, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView7, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView8, @NonNull TPTextView tPTextView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull LinearLayout linearLayout, @NonNull TextView textView9, @NonNull LottieAnimationView lottieAnimationView2, @NonNull TextView textView10, @NonNull View view, @NonNull LottieAnimationView lottieAnimationView3, @NonNull TextView textView11, @NonNull Layer layer2, @NonNull TextView textView12, @NonNull ImageView imageView3, @NonNull ConstraintLayout constraintLayout4, @NonNull ConstraintLayout constraintLayout5, @NonNull TPTextView tPTextView2, @NonNull LottieAnimationView lottieAnimationView4, @NonNull TextView textView13, @NonNull Layer layer3, @NonNull TextView textView14, @NonNull ProgressView progressView, @NonNull LinearLayout linearLayout2, @NonNull ImageButton imageButton2, @NonNull LottieAnimationView lottieAnimationView5, @NonNull TextView textView15, @NonNull TextView textView16, @NonNull TextView textView17, @NonNull TextView textView18, @NonNull TextView textView19, @NonNull ImageView imageView4, @NonNull ConstraintLayout constraintLayout6, @NonNull TPTextView tPTextView3, @NonNull LinearLayout linearLayout3, @NonNull NestedScrollView nestedScrollView, @NonNull LottieAnimationView lottieAnimationView6, @NonNull TextView textView20, @NonNull ImageView imageView5, @NonNull ConstraintLayout constraintLayout7, @NonNull TextView textView21, @NonNull TPTextView tPTextView4, @NonNull SpeedTestShowView speedTestShowView, @NonNull TextView textView22, @NonNull TextView textView23, @NonNull TextView textView24, @NonNull DashboardView dashboardView, @NonNull MaterialDivider materialDivider, @NonNull SpeedTestShowView speedTestShowView2, @NonNull TextView textView25, @NonNull TextView textView26, @NonNull ImageView imageView6, @NonNull LinearLayout linearLayout4, @NonNull TextView textView27, @NonNull TextView textView28, @NonNull SpeedTestShowView speedTestShowView3, @NonNull TextView textView29, @NonNull TextView textView30, @NonNull TextView textView31, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TextView textView32, @NonNull ImageView imageView7, @NonNull FrameLayout frameLayout, @NonNull TextView textView33, @NonNull TextView textView34, @NonNull Layer layer4, @NonNull TextView textView35, @NonNull View view2, @NonNull TextView textView36, @NonNull Layer layer5, @NonNull TextView textView37, @NonNull TextView textView38, @NonNull Layer layer6, @NonNull TextView textView39, @NonNull TextView textView40, @NonNull Layer layer7, @NonNull TextView textView41, @NonNull ConstraintLayout constraintLayout8, @NonNull TextView textView42, @NonNull Layer layer8, @NonNull TextView textView43, @NonNull TPTextView tPTextView5, @NonNull TPRatingBar tPRatingBar) {
        this.f66756a = coordinatorLayout;
        this.f66758b = appBarLayout;
        this.f66761c = constraintLayout;
        this.f66763d = tPCollapsingToolbarLayout;
        this.f66765e = textView;
        this.f66767f = imageView;
        this.f66769g = textView2;
        this.f66771h = textView3;
        this.f66773i = tPConstraintCardView;
        this.f66777j = imageButton;
        this.f66779k = lottieAnimationView;
        this.f66781l = imageView2;
        this.f66783m = materialButton;
        this.f66785n = textView4;
        this.f66787o = textView5;
        this.f66789p = layer;
        this.f66792q = lineChart;
        this.f66794r = textView6;
        this.f66796s = constraintLayout2;
        this.f66799t = textView7;
        this.f66801u = constraintLayout3;
        this.f66803v = textView8;
        this.f66807w = tPTextView;
        this.f66811x = tPConstraintCardView2;
        this.f66815y = linearLayout;
        this.f66819z = textView9;
        this.A = lottieAnimationView2;
        this.B = textView10;
        this.C = view;
        this.D = lottieAnimationView3;
        this.E = textView11;
        this.F = layer2;
        this.G = textView12;
        this.H = imageView3;
        this.I = constraintLayout4;
        this.J = constraintLayout5;
        this.K = tPTextView2;
        this.L = lottieAnimationView4;
        this.M = textView13;
        this.P = layer3;
        this.Q = textView14;
        this.S = progressView;
        this.W = linearLayout2;
        this.X = imageButton2;
        this.Y = lottieAnimationView5;
        this.Z = textView15;
        this.f66759b1 = textView16;
        this.f66774i1 = textView17;
        this.f66804v1 = textView18;
        this.f66812x1 = textView19;
        this.f66816y1 = imageView4;
        this.V1 = constraintLayout6;
        this.f66760b2 = tPTextView3;
        this.f66775i2 = linearLayout3;
        this.f66805v2 = nestedScrollView;
        this.f66808w2 = lottieAnimationView6;
        this.f66813x2 = textView20;
        this.f66817y2 = imageView5;
        this.O2 = constraintLayout7;
        this.V2 = textView21;
        this.f66809w3 = tPTextView4;
        this.E3 = speedTestShowView;
        this.M3 = textView22;
        this.E4 = textView23;
        this.M4 = textView24;
        this.S4 = dashboardView;
        this.G5 = materialDivider;
        this.M5 = speedTestShowView2;
        this.G6 = textView25;
        this.P7 = textView26;
        this.S7 = imageView6;
        this.P9 = linearLayout4;
        this.f66797sa = textView27;
        this.f66762cc = textView28;
        this.f66764dc = speedTestShowView3;
        this.f66790pc = textView29;
        this.f66757ad = textView30;
        this.f66766ed = textView31;
        this.f66768fd = tPMaterialToolBar;
        this.f66770gd = textView32;
        this.f66772hd = imageView7;
        this.f66776id = frameLayout;
        this.f66778jd = textView33;
        this.f66780kd = textView34;
        this.f66782ld = layer4;
        this.f66784md = textView35;
        this.f66786nd = view2;
        this.f66788od = textView36;
        this.f66791pd = layer5;
        this.f66793qd = textView37;
        this.f66795rd = textView38;
        this.f66798sd = layer6;
        this.f66800td = textView39;
        this.f66802ud = textView40;
        this.f66806vd = layer7;
        this.f66810wd = textView41;
        this.f66814xd = constraintLayout8;
        this.f66818yd = textView42;
        this.f66820zd = layer8;
        this.Ad = textView43;
        this.Bd = tPTextView5;
        this.Cd = tPRatingBar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:170:0x03ef, code lost:
        r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_divider;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x013b, code lost:
        r1 = com.tplink.lib.networktoolsbox.c.i.ping_divider;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ic.t a(@androidx.annotation.NonNull android.view.View r106) {
        /*
            r0 = r106
            int r1 = com.tplink.lib.networktoolsbox.c.i.appbar
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.google.android.material.appbar.AppBarLayout r5 = (com.google.android.material.appbar.AppBarLayout) r5
            if (r5 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.content_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            if (r6 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ctl_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.layout.TPCollapsingToolbarLayout r7 = (com.tplink.design.layout.TPCollapsingToolbarLayout) r7
            if (r7 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.grade_tip_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.guide_launcher_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            if (r9 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.guide_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.guide_title
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.guide_vpn_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.card.TPConstraintCardView r12 = (com.tplink.design.card.TPConstraintCardView) r12
            if (r12 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.history_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.ImageButton r13 = (android.widget.ImageButton) r13
            if (r13 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.interfer_anim
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.airbnb.lottie.LottieAnimationView r14 = (com.airbnb.lottie.LottieAnimationView) r14
            if (r14 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.interfer_location_img
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.ImageView r15 = (android.widget.ImageView) r15
            if (r15 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.interfer_need_permission_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.google.android.material.button.MaterialButton r16 = (com.google.android.material.button.MaterialButton) r16
            if (r16 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.interfer_sub_content1_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.interfer_sub_content2_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.interfer_sub_content_layer
            android.view.View r2 = t1.d.a(r0, r1)
            r19 = r2
            androidx.constraintlayout.helper.widget.Layer r19 = (androidx.constraintlayout.helper.widget.Layer) r19
            if (r19 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.interfere_chart
            android.view.View r2 = t1.d.a(r0, r1)
            r20 = r2
            com.github.mikephil.charting.charts.LineChart r20 = (com.github.mikephil.charting.charts.LineChart) r20
            if (r20 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.interference_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r21 = r2
            android.widget.TextView r21 = (android.widget.TextView) r21
            if (r21 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.interference_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r22 = r2
            androidx.constraintlayout.widget.ConstraintLayout r22 = (androidx.constraintlayout.widget.ConstraintLayout) r22
            if (r22 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.interference_no_permission_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r23 = r2
            android.widget.TextView r23 = (android.widget.TextView) r23
            if (r23 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.interference_no_permission_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r24 = r2
            androidx.constraintlayout.widget.ConstraintLayout r24 = (androidx.constraintlayout.widget.ConstraintLayout) r24
            if (r24 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.interference_no_permission_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r25 = r2
            android.widget.TextView r25 = (android.widget.TextView) r25
            if (r25 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.interference_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r26 = r2
            com.tplink.design.text.TPTextView r26 = (com.tplink.design.text.TPTextView) r26
            if (r26 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.more_fature_card
            android.view.View r2 = t1.d.a(r0, r1)
            r27 = r2
            com.tplink.design.card.TPConstraintCardView r27 = (com.tplink.design.card.TPConstraintCardView) r27
            if (r27 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.no_wifi_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r28 = r2
            android.widget.LinearLayout r28 = (android.widget.LinearLayout) r28
            if (r28 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.percent_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r29 = r2
            android.widget.TextView r29 = (android.widget.TextView) r29
            if (r29 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_anim
            android.view.View r2 = t1.d.a(r0, r1)
            r30 = r2
            com.airbnb.lottie.LottieAnimationView r30 = (com.airbnb.lottie.LottieAnimationView) r30
            if (r30 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r31 = r2
            android.widget.TextView r31 = (android.widget.TextView) r31
            if (r31 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_divider
            android.view.View r32 = t1.d.a(r0, r1)
            if (r32 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_gateway_anim
            android.view.View r2 = t1.d.a(r0, r1)
            r33 = r2
            com.airbnb.lottie.LottieAnimationView r33 = (com.airbnb.lottie.LottieAnimationView) r33
            if (r33 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_gateway_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r34 = r2
            android.widget.TextView r34 = (android.widget.TextView) r34
            if (r34 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_gateway_layer
            android.view.View r2 = t1.d.a(r0, r1)
            r35 = r2
            androidx.constraintlayout.helper.widget.Layer r35 = (androidx.constraintlayout.helper.widget.Layer) r35
            if (r35 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_gateway_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r36 = r2
            android.widget.TextView r36 = (android.widget.TextView) r36
            if (r36 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_img
            android.view.View r2 = t1.d.a(r0, r1)
            r37 = r2
            android.widget.ImageView r37 = (android.widget.ImageView) r37
            if (r37 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r38 = r2
            androidx.constraintlayout.widget.ConstraintLayout r38 = (androidx.constraintlayout.widget.ConstraintLayout) r38
            if (r38 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_main_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r39 = r2
            androidx.constraintlayout.widget.ConstraintLayout r39 = (androidx.constraintlayout.widget.ConstraintLayout) r39
            if (r39 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r40 = r2
            com.tplink.design.text.TPTextView r40 = (com.tplink.design.text.TPTextView) r40
            if (r40 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_webpage_anim
            android.view.View r2 = t1.d.a(r0, r1)
            r41 = r2
            com.airbnb.lottie.LottieAnimationView r41 = (com.airbnb.lottie.LottieAnimationView) r41
            if (r41 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_webpage_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r42 = r2
            android.widget.TextView r42 = (android.widget.TextView) r42
            if (r42 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_webpage_layer
            android.view.View r2 = t1.d.a(r0, r1)
            r43 = r2
            androidx.constraintlayout.helper.widget.Layer r43 = (androidx.constraintlayout.helper.widget.Layer) r43
            if (r43 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.ping_webpage_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r44 = r2
            android.widget.TextView r44 = (android.widget.TextView) r44
            if (r44 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.progressView1
            android.view.View r2 = t1.d.a(r0, r1)
            r45 = r2
            com.skydoves.progressview.ProgressView r45 = (com.skydoves.progressview.ProgressView) r45
            if (r45 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.rating_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r46 = r2
            android.widget.LinearLayout r46 = (android.widget.LinearLayout) r46
            if (r46 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.retry_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r47 = r2
            android.widget.ImageButton r47 = (android.widget.ImageButton) r47
            if (r47 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.safe_anim
            android.view.View r2 = t1.d.a(r0, r1)
            r48 = r2
            com.airbnb.lottie.LottieAnimationView r48 = (com.airbnb.lottie.LottieAnimationView) r48
            if (r48 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.safe_content_sub_1
            android.view.View r2 = t1.d.a(r0, r1)
            r49 = r2
            android.widget.TextView r49 = (android.widget.TextView) r49
            if (r49 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.safe_content_sub_2
            android.view.View r2 = t1.d.a(r0, r1)
            r50 = r2
            android.widget.TextView r50 = (android.widget.TextView) r50
            if (r50 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.safe_content_sub_3
            android.view.View r2 = t1.d.a(r0, r1)
            r51 = r2
            android.widget.TextView r51 = (android.widget.TextView) r51
            if (r51 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.safe_content_sub_4
            android.view.View r2 = t1.d.a(r0, r1)
            r52 = r2
            android.widget.TextView r52 = (android.widget.TextView) r52
            if (r52 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.safe_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r53 = r2
            android.widget.TextView r53 = (android.widget.TextView) r53
            if (r53 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.safe_img
            android.view.View r2 = t1.d.a(r0, r1)
            r54 = r2
            android.widget.ImageView r54 = (android.widget.ImageView) r54
            if (r54 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.safe_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r55 = r2
            androidx.constraintlayout.widget.ConstraintLayout r55 = (androidx.constraintlayout.widget.ConstraintLayout) r55
            if (r55 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.safe_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r56 = r2
            com.tplink.design.text.TPTextView r56 = (com.tplink.design.text.TPTextView) r56
            if (r56 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.scroll_content_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r57 = r2
            android.widget.LinearLayout r57 = (android.widget.LinearLayout) r57
            if (r57 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.scrollview
            android.view.View r2 = t1.d.a(r0, r1)
            r58 = r2
            androidx.core.widget.NestedScrollView r58 = (androidx.core.widget.NestedScrollView) r58
            if (r58 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.signal_anim
            android.view.View r2 = t1.d.a(r0, r1)
            r59 = r2
            com.airbnb.lottie.LottieAnimationView r59 = (com.airbnb.lottie.LottieAnimationView) r59
            if (r59 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.signal_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r60 = r2
            android.widget.TextView r60 = (android.widget.TextView) r60
            if (r60 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.signal_img
            android.view.View r2 = t1.d.a(r0, r1)
            r61 = r2
            android.widget.ImageView r61 = (android.widget.ImageView) r61
            if (r61 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.signal_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r62 = r2
            androidx.constraintlayout.widget.ConstraintLayout r62 = (androidx.constraintlayout.widget.ConstraintLayout) r62
            if (r62 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.signal_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r63 = r2
            android.widget.TextView r63 = (android.widget.TextView) r63
            if (r63 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.signal_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r64 = r2
            com.tplink.design.text.TPTextView r64 = (com.tplink.design.text.TPTextView) r64
            if (r64 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_band_anim
            android.view.View r2 = t1.d.a(r0, r1)
            r65 = r2
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.SpeedTestShowView r65 = (com.tplink.lib.networktoolsbox.ui.wireless_examine.view.SpeedTestShowView) r65
            if (r65 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_band_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r66 = r2
            android.widget.TextView r66 = (android.widget.TextView) r66
            if (r66 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_band_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r67 = r2
            android.widget.TextView r67 = (android.widget.TextView) r67
            if (r67 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r68 = r2
            android.widget.TextView r68 = (android.widget.TextView) r68
            if (r68 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_dashview
            android.view.View r2 = t1.d.a(r0, r1)
            r69 = r2
            com.tplink.lib.networktoolsbox.common.utils.ui.dashboardview.view.DashboardView r69 = (com.tplink.lib.networktoolsbox.common.utils.ui.dashboardview.view.DashboardView) r69
            if (r69 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_divider
            android.view.View r2 = t1.d.a(r0, r1)
            r70 = r2
            com.tplink.design.divider.MaterialDivider r70 = (com.tplink.design.divider.MaterialDivider) r70
            if (r70 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_download_anim
            android.view.View r2 = t1.d.a(r0, r1)
            r71 = r2
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.SpeedTestShowView r71 = (com.tplink.lib.networktoolsbox.ui.wireless_examine.view.SpeedTestShowView) r71
            if (r71 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_download_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r72 = r2
            android.widget.TextView r72 = (android.widget.TextView) r72
            if (r72 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_download_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r73 = r2
            android.widget.TextView r73 = (android.widget.TextView) r73
            if (r73 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_img
            android.view.View r2 = t1.d.a(r0, r1)
            r74 = r2
            android.widget.ImageView r74 = (android.widget.ImageView) r74
            if (r74 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r75 = r2
            android.widget.LinearLayout r75 = (android.widget.LinearLayout) r75
            if (r75 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_sub_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r76 = r2
            android.widget.TextView r76 = (android.widget.TextView) r76
            if (r76 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r77 = r2
            android.widget.TextView r77 = (android.widget.TextView) r77
            if (r77 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_up_anim
            android.view.View r2 = t1.d.a(r0, r1)
            r78 = r2
            com.tplink.lib.networktoolsbox.ui.wireless_examine.view.SpeedTestShowView r78 = (com.tplink.lib.networktoolsbox.ui.wireless_examine.view.SpeedTestShowView) r78
            if (r78 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_upload_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r79 = r2
            android.widget.TextView r79 = (android.widget.TextView) r79
            if (r79 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.speed_upload_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r80 = r2
            android.widget.TextView r80 = (android.widget.TextView) r80
            if (r80 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.tip_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r81 = r2
            android.widget.TextView r81 = (android.widget.TextView) r81
            if (r81 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            r82 = r2
            com.tplink.design.topbar.TPMaterialToolBar r82 = (com.tplink.design.topbar.TPMaterialToolBar) r82
            if (r82 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.vpn_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r83 = r2
            android.widget.TextView r83 = (android.widget.TextView) r83
            if (r83 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.vpn_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r84 = r2
            android.widget.ImageView r84 = (android.widget.ImageView) r84
            if (r84 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.vpn_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r85 = r2
            android.widget.FrameLayout r85 = (android.widget.FrameLayout) r85
            if (r85 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.vpn_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r86 = r2
            android.widget.TextView r86 = (android.widget.TextView) r86
            if (r86 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_carrier_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r87 = r2
            android.widget.TextView r87 = (android.widget.TextView) r87
            if (r87 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_carrier_layer
            android.view.View r2 = t1.d.a(r0, r1)
            r88 = r2
            androidx.constraintlayout.helper.widget.Layer r88 = (androidx.constraintlayout.helper.widget.Layer) r88
            if (r88 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_carrier_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r89 = r2
            android.widget.TextView r89 = (android.widget.TextView) r89
            if (r89 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_divider
            android.view.View r90 = t1.d.a(r0, r1)
            if (r90 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_dns_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r91 = r2
            android.widget.TextView r91 = (android.widget.TextView) r91
            if (r91 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_dns_layer
            android.view.View r2 = t1.d.a(r0, r1)
            r92 = r2
            androidx.constraintlayout.helper.widget.Layer r92 = (androidx.constraintlayout.helper.widget.Layer) r92
            if (r92 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_dns_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r93 = r2
            android.widget.TextView r93 = (android.widget.TextView) r93
            if (r93 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_gateway_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r94 = r2
            android.widget.TextView r94 = (android.widget.TextView) r94
            if (r94 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_gateway_layer
            android.view.View r2 = t1.d.a(r0, r1)
            r95 = r2
            androidx.constraintlayout.helper.widget.Layer r95 = (androidx.constraintlayout.helper.widget.Layer) r95
            if (r95 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_gateway_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r96 = r2
            android.widget.TextView r96 = (android.widget.TextView) r96
            if (r96 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_ip_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r97 = r2
            android.widget.TextView r97 = (android.widget.TextView) r97
            if (r97 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_ip_layer
            android.view.View r2 = t1.d.a(r0, r1)
            r98 = r2
            androidx.constraintlayout.helper.widget.Layer r98 = (androidx.constraintlayout.helper.widget.Layer) r98
            if (r98 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_ip_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r99 = r2
            android.widget.TextView r99 = (android.widget.TextView) r99
            if (r99 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_ly
            android.view.View r2 = t1.d.a(r0, r1)
            r100 = r2
            androidx.constraintlayout.widget.ConstraintLayout r100 = (androidx.constraintlayout.widget.ConstraintLayout) r100
            if (r100 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_mac_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r101 = r2
            android.widget.TextView r101 = (android.widget.TextView) r101
            if (r101 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_mac_layer
            android.view.View r2 = t1.d.a(r0, r1)
            r102 = r2
            androidx.constraintlayout.helper.widget.Layer r102 = (androidx.constraintlayout.helper.widget.Layer) r102
            if (r102 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_mac_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r103 = r2
            android.widget.TextView r103 = (android.widget.TextView) r103
            if (r103 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_info_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r104 = r2
            com.tplink.design.text.TPTextView r104 = (com.tplink.design.text.TPTextView) r104
            if (r104 == 0) goto L_0x04b5
            int r1 = com.tplink.lib.networktoolsbox.c.i.wifi_ratingbar
            android.view.View r2 = t1.d.a(r0, r1)
            r105 = r2
            com.tplink.lib.networktoolsbox.common.widget.TPRatingBar r105 = (com.tplink.lib.networktoolsbox.common.widget.TPRatingBar) r105
            if (r105 == 0) goto L_0x04b5
            ic.t r1 = new ic.t
            r3 = r1
            r4 = r0
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105)
            return r1
        L_0x04b5:
            android.content.res.Resources r0 = r106.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ic.t.a(android.view.View):ic.t");
    }

    @NonNull
    public static t c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_wireless_examine, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f66756a;
    }
}
