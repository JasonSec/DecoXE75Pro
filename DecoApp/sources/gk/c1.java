package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.github.mikephil.charting.charts.BarChart;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class c1 implements c {
    @NonNull
    public final TPSingleLineItemView A;
    @NonNull
    public final TPTwoLineItemView B;
    @NonNull
    public final ConstraintLayout C;
    @NonNull
    public final MaterialDivider D;
    @NonNull
    public final TextView E;
    @NonNull
    public final TextView F;
    @NonNull
    public final TPTwoLineItemView G;
    @NonNull
    public final TPTwoLineItemView H;
    @NonNull
    public final TPConstraintCardView I;
    @NonNull
    public final TPTwoLineItemView J;
    @NonNull
    public final ImageView K;
    @NonNull
    public final ek L;
    @NonNull
    public final TPConstraintCardView M;
    @NonNull
    public final MaterialDivider O2;
    @NonNull
    public final TPTwoLineItemView P;
    @NonNull
    public final ImageView Q;
    @NonNull
    public final ImageView S;
    @NonNull
    public final g V1;
    @NonNull
    public final TextView V2;
    @NonNull
    public final ImageButton W;
    @NonNull
    public final ImageView X;
    @NonNull
    public final TPConstraintCardView Y;
    @NonNull
    public final TextView Z;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80872a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f80873b;
    @NonNull

    /* renamed from: b1  reason: collision with root package name */
    public final TextView f80874b1;
    @NonNull

    /* renamed from: b2  reason: collision with root package name */
    public final ConstraintLayout f80875b2;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f80876c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f80877d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f80878e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f80879f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f80880g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f80881h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f80882i;
    @NonNull

    /* renamed from: i1  reason: collision with root package name */
    public final ConstraintLayout f80883i1;
    @NonNull

    /* renamed from: i2  reason: collision with root package name */
    public final ImageView f80884i2;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final NestedScrollView f80885j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f80886k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f80887l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f80888m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f80889n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f80890o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ImageView f80891p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ImageView f80892q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f80893r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f80894s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f80895t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final ConstraintLayout f80896u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPConstraintCardView f80897v;
    @NonNull

    /* renamed from: v1  reason: collision with root package name */
    public final TextView f80898v1;
    @NonNull

    /* renamed from: v2  reason: collision with root package name */
    public final TPLoadingIndicator f80899v2;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final BarChart f80900w;
    @NonNull

    /* renamed from: w2  reason: collision with root package name */
    public final TextView f80901w2;
    @NonNull

    /* renamed from: w3  reason: collision with root package name */
    public final TextView f80902w3;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f80903x;
    @NonNull

    /* renamed from: x1  reason: collision with root package name */
    public final TextView f80904x1;
    @NonNull

    /* renamed from: x2  reason: collision with root package name */
    public final TextView f80905x2;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f80906y;
    @NonNull

    /* renamed from: y1  reason: collision with root package name */
    public final TPTwoLineItemView f80907y1;
    @NonNull

    /* renamed from: y2  reason: collision with root package name */
    public final ConstraintLayout f80908y2;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TPSingleLineItemView f80909z;

    private c1(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout3, @NonNull NestedScrollView nestedScrollView, @NonNull ConstraintLayout constraintLayout4, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull ConstraintLayout constraintLayout5, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull BarChart barChart, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull ConstraintLayout constraintLayout6, @NonNull MaterialDivider materialDivider, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull ImageView imageView5, @NonNull ek ekVar, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull ImageView imageView6, @NonNull ImageView imageView7, @NonNull ImageButton imageButton, @NonNull ImageView imageView8, @NonNull TPConstraintCardView tPConstraintCardView6, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull ConstraintLayout constraintLayout7, @NonNull TextView textView15, @NonNull TextView textView16, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull g gVar, @NonNull ConstraintLayout constraintLayout8, @NonNull ImageView imageView9, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TextView textView17, @NonNull TextView textView18, @NonNull ConstraintLayout constraintLayout9, @NonNull MaterialDivider materialDivider2, @NonNull TextView textView19, @NonNull TextView textView20) {
        this.f80872a = constraintLayout;
        this.f80873b = tPConstraintCardView;
        this.f80876c = tPSingleLineItemView;
        this.f80877d = imageView;
        this.f80878e = imageView2;
        this.f80879f = textView;
        this.f80880g = constraintLayout2;
        this.f80881h = textView2;
        this.f80882i = constraintLayout3;
        this.f80885j = nestedScrollView;
        this.f80886k = constraintLayout4;
        this.f80887l = tPConstraintCardView2;
        this.f80888m = textView3;
        this.f80889n = textView4;
        this.f80890o = textView5;
        this.f80891p = imageView3;
        this.f80892q = imageView4;
        this.f80893r = textView6;
        this.f80894s = textView7;
        this.f80895t = textView8;
        this.f80896u = constraintLayout5;
        this.f80897v = tPConstraintCardView3;
        this.f80900w = barChart;
        this.f80903x = textView9;
        this.f80906y = textView10;
        this.f80909z = tPSingleLineItemView2;
        this.A = tPSingleLineItemView3;
        this.B = tPTwoLineItemView;
        this.C = constraintLayout6;
        this.D = materialDivider;
        this.E = textView11;
        this.F = textView12;
        this.G = tPTwoLineItemView2;
        this.H = tPTwoLineItemView3;
        this.I = tPConstraintCardView4;
        this.J = tPTwoLineItemView4;
        this.K = imageView5;
        this.L = ekVar;
        this.M = tPConstraintCardView5;
        this.P = tPTwoLineItemView5;
        this.Q = imageView6;
        this.S = imageView7;
        this.W = imageButton;
        this.X = imageView8;
        this.Y = tPConstraintCardView6;
        this.Z = textView13;
        this.f80874b1 = textView14;
        this.f80883i1 = constraintLayout7;
        this.f80898v1 = textView15;
        this.f80904x1 = textView16;
        this.f80907y1 = tPTwoLineItemView6;
        this.V1 = gVar;
        this.f80875b2 = constraintLayout8;
        this.f80884i2 = imageView9;
        this.f80899v2 = tPLoadingIndicator;
        this.f80901w2 = textView17;
        this.f80905x2 = textView18;
        this.f80908y2 = constraintLayout9;
        this.O2 = materialDivider2;
        this.V2 = textView19;
        this.f80902w3 = textView20;
    }

    @NonNull
    public static c1 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.access_control_ccv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.access_control_ccv);
        if (tPConstraintCardView != null) {
            i10 = R.id.access_control_lv;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.access_control_lv);
            if (tPSingleLineItemView != null) {
                i10 = R.id.block_warning_iv;
                ImageView imageView = (ImageView) d.a(view2, R.id.block_warning_iv);
                if (imageView != null) {
                    i10 = R.id.blocked_iv;
                    ImageView imageView2 = (ImageView) d.a(view2, R.id.blocked_iv);
                    if (imageView2 != null) {
                        i10 = R.id.blocked_tv;
                        TextView textView = (TextView) d.a(view2, R.id.blocked_tv);
                        if (textView != null) {
                            i10 = R.id.camera_blocked_cl;
                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.camera_blocked_cl);
                            if (constraintLayout != null) {
                                i10 = R.id.client_connection;
                                TextView textView2 = (TextView) d.a(view2, R.id.client_connection);
                                if (textView2 != null) {
                                    i10 = R.id.client_detail_cl;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.client_detail_cl);
                                    if (constraintLayout2 != null) {
                                        i10 = R.id.client_detail_nsv;
                                        NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.client_detail_nsv);
                                        if (nestedScrollView != null) {
                                            i10 = R.id.client_info_card;
                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) d.a(view2, R.id.client_info_card);
                                            if (constraintLayout3 != null) {
                                                i10 = R.id.client_info_setting_ccv;
                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.client_info_setting_ccv);
                                                if (tPConstraintCardView2 != null) {
                                                    i10 = R.id.client_ip;
                                                    TextView textView3 = (TextView) d.a(view2, R.id.client_ip);
                                                    if (textView3 != null) {
                                                        i10 = R.id.client_ipv6;
                                                        TextView textView4 = (TextView) d.a(view2, R.id.client_ipv6);
                                                        if (textView4 != null) {
                                                            i10 = R.id.client_mac;
                                                            TextView textView5 = (TextView) d.a(view2, R.id.client_mac);
                                                            if (textView5 != null) {
                                                                i10 = R.id.client_mac_info_iv;
                                                                ImageView imageView3 = (ImageView) d.a(view2, R.id.client_mac_info_iv);
                                                                if (imageView3 != null) {
                                                                    i10 = R.id.client_multiple_status_iv;
                                                                    ImageView imageView4 = (ImageView) d.a(view2, R.id.client_multiple_status_iv);
                                                                    if (imageView4 != null) {
                                                                        i10 = R.id.client_name;
                                                                        TextView textView6 = (TextView) d.a(view2, R.id.client_name);
                                                                        if (textView6 != null) {
                                                                            i10 = R.id.client_new_tv;
                                                                            TextView textView7 = (TextView) d.a(view2, R.id.client_new_tv);
                                                                            if (textView7 != null) {
                                                                                i10 = R.id.client_online_offline_time;
                                                                                TextView textView8 = (TextView) d.a(view2, R.id.client_online_offline_time);
                                                                                if (textView8 != null) {
                                                                                    i10 = R.id.client_speed_ccv;
                                                                                    ConstraintLayout constraintLayout4 = (ConstraintLayout) d.a(view2, R.id.client_speed_ccv);
                                                                                    if (constraintLayout4 != null) {
                                                                                        i10 = R.id.client_traffic_usage_ccv;
                                                                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.client_traffic_usage_ccv);
                                                                                        if (tPConstraintCardView3 != null) {
                                                                                            i10 = R.id.client_usage_barchart;
                                                                                            BarChart barChart = (BarChart) d.a(view2, R.id.client_usage_barchart);
                                                                                            if (barChart != null) {
                                                                                                i10 = R.id.client_usage_download_tv;
                                                                                                TextView textView9 = (TextView) d.a(view2, R.id.client_usage_download_tv);
                                                                                                if (textView9 != null) {
                                                                                                    i10 = R.id.client_usage_upload_tv;
                                                                                                    TextView textView10 = (TextView) d.a(view2, R.id.client_usage_upload_tv);
                                                                                                    if (textView10 != null) {
                                                                                                        i10 = R.id.connection_status_lv;
                                                                                                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.connection_status_lv);
                                                                                                        if (tPSingleLineItemView2 != null) {
                                                                                                            i10 = R.id.delete_lv;
                                                                                                            TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.delete_lv);
                                                                                                            if (tPSingleLineItemView3 != null) {
                                                                                                                i10 = R.id.device_isolation_lv;
                                                                                                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.device_isolation_lv);
                                                                                                                if (tPTwoLineItemView != null) {
                                                                                                                    i10 = R.id.download_cl;
                                                                                                                    ConstraintLayout constraintLayout5 = (ConstraintLayout) d.a(view2, R.id.download_cl);
                                                                                                                    if (constraintLayout5 != null) {
                                                                                                                        i10 = R.id.download_speed_divider;
                                                                                                                        MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.download_speed_divider);
                                                                                                                        if (materialDivider != null) {
                                                                                                                            i10 = R.id.download_speed_tv;
                                                                                                                            TextView textView11 = (TextView) d.a(view2, R.id.download_speed_tv);
                                                                                                                            if (textView11 != null) {
                                                                                                                                i10 = R.id.download_tv;
                                                                                                                                TextView textView12 = (TextView) d.a(view2, R.id.download_tv);
                                                                                                                                if (textView12 != null) {
                                                                                                                                    i10 = R.id.duration_setting;
                                                                                                                                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.duration_setting);
                                                                                                                                    if (tPTwoLineItemView2 != null) {
                                                                                                                                        i10 = R.id.family_member_lv;
                                                                                                                                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.family_member_lv);
                                                                                                                                        if (tPTwoLineItemView3 != null) {
                                                                                                                                            i10 = R.id.high_priority_ccv;
                                                                                                                                            TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.high_priority_ccv);
                                                                                                                                            if (tPConstraintCardView4 != null) {
                                                                                                                                                i10 = R.id.high_priority_lv;
                                                                                                                                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.high_priority_lv);
                                                                                                                                                if (tPTwoLineItemView4 != null) {
                                                                                                                                                    i10 = R.id.link_info_iv;
                                                                                                                                                    ImageView imageView5 = (ImageView) d.a(view2, R.id.link_info_iv);
                                                                                                                                                    if (imageView5 != null) {
                                                                                                                                                        i10 = R.id.manager_tip_layout;
                                                                                                                                                        View a10 = d.a(view2, R.id.manager_tip_layout);
                                                                                                                                                        if (a10 != null) {
                                                                                                                                                            ek a11 = ek.a(a10);
                                                                                                                                                            i10 = R.id.mesh_ccv;
                                                                                                                                                            TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.mesh_ccv);
                                                                                                                                                            if (tPConstraintCardView5 != null) {
                                                                                                                                                                i10 = R.id.mesh_lv;
                                                                                                                                                                TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, R.id.mesh_lv);
                                                                                                                                                                if (tPTwoLineItemView5 != null) {
                                                                                                                                                                    i10 = R.id.network_client_type_icon;
                                                                                                                                                                    ImageView imageView6 = (ImageView) d.a(view2, R.id.network_client_type_icon);
                                                                                                                                                                    if (imageView6 != null) {
                                                                                                                                                                        i10 = R.id.next_page_iv;
                                                                                                                                                                        ImageView imageView7 = (ImageView) d.a(view2, R.id.next_page_iv);
                                                                                                                                                                        if (imageView7 != null) {
                                                                                                                                                                            i10 = R.id.random_mac_address_cancel_ib;
                                                                                                                                                                            ImageButton imageButton = (ImageButton) d.a(view2, R.id.random_mac_address_cancel_ib);
                                                                                                                                                                            if (imageButton != null) {
                                                                                                                                                                                i10 = R.id.random_mac_address_iv;
                                                                                                                                                                                ImageView imageView8 = (ImageView) d.a(view2, R.id.random_mac_address_iv);
                                                                                                                                                                                if (imageView8 != null) {
                                                                                                                                                                                    i10 = R.id.random_mac_address_tip_ccv;
                                                                                                                                                                                    TPConstraintCardView tPConstraintCardView6 = (TPConstraintCardView) d.a(view2, R.id.random_mac_address_tip_ccv);
                                                                                                                                                                                    if (tPConstraintCardView6 != null) {
                                                                                                                                                                                        i10 = R.id.random_mac_address_tip_detail_tv;
                                                                                                                                                                                        TextView textView13 = (TextView) d.a(view2, R.id.random_mac_address_tip_detail_tv);
                                                                                                                                                                                        if (textView13 != null) {
                                                                                                                                                                                            i10 = R.id.random_mac_address_tip_tv;
                                                                                                                                                                                            TextView textView14 = (TextView) d.a(view2, R.id.random_mac_address_tip_tv);
                                                                                                                                                                                            if (textView14 != null) {
                                                                                                                                                                                                i10 = R.id.signal_group;
                                                                                                                                                                                                ConstraintLayout constraintLayout6 = (ConstraintLayout) d.a(view2, R.id.signal_group);
                                                                                                                                                                                                if (constraintLayout6 != null) {
                                                                                                                                                                                                    i10 = R.id.signal_level_tv;
                                                                                                                                                                                                    TextView textView15 = (TextView) d.a(view2, R.id.signal_level_tv);
                                                                                                                                                                                                    if (textView15 != null) {
                                                                                                                                                                                                        i10 = R.id.signal_tv;
                                                                                                                                                                                                        TextView textView16 = (TextView) d.a(view2, R.id.signal_tv);
                                                                                                                                                                                                        if (textView16 != null) {
                                                                                                                                                                                                            i10 = R.id.speed_limit_lv;
                                                                                                                                                                                                            TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, R.id.speed_limit_lv);
                                                                                                                                                                                                            if (tPTwoLineItemView6 != null) {
                                                                                                                                                                                                                i10 = R.id.toolbar;
                                                                                                                                                                                                                View a12 = d.a(view2, R.id.toolbar);
                                                                                                                                                                                                                if (a12 != null) {
                                                                                                                                                                                                                    g a13 = g.a(a12);
                                                                                                                                                                                                                    i10 = R.id.top_tips;
                                                                                                                                                                                                                    ConstraintLayout constraintLayout7 = (ConstraintLayout) d.a(view2, R.id.top_tips);
                                                                                                                                                                                                                    if (constraintLayout7 != null) {
                                                                                                                                                                                                                        i10 = R.id.traffic_usage_fail_iv;
                                                                                                                                                                                                                        ImageView imageView9 = (ImageView) d.a(view2, R.id.traffic_usage_fail_iv);
                                                                                                                                                                                                                        if (imageView9 != null) {
                                                                                                                                                                                                                            i10 = R.id.traffic_usage_loading;
                                                                                                                                                                                                                            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, R.id.traffic_usage_loading);
                                                                                                                                                                                                                            if (tPLoadingIndicator != null) {
                                                                                                                                                                                                                                i10 = R.id.traffic_usage_time_tv;
                                                                                                                                                                                                                                TextView textView17 = (TextView) d.a(view2, R.id.traffic_usage_time_tv);
                                                                                                                                                                                                                                if (textView17 != null) {
                                                                                                                                                                                                                                    i10 = R.id.traffic_usage_title_tv;
                                                                                                                                                                                                                                    TextView textView18 = (TextView) d.a(view2, R.id.traffic_usage_title_tv);
                                                                                                                                                                                                                                    if (textView18 != null) {
                                                                                                                                                                                                                                        i10 = R.id.upload_cl;
                                                                                                                                                                                                                                        ConstraintLayout constraintLayout8 = (ConstraintLayout) d.a(view2, R.id.upload_cl);
                                                                                                                                                                                                                                        if (constraintLayout8 != null) {
                                                                                                                                                                                                                                            i10 = R.id.upload_speed_divider;
                                                                                                                                                                                                                                            MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, R.id.upload_speed_divider);
                                                                                                                                                                                                                                            if (materialDivider2 != null) {
                                                                                                                                                                                                                                                i10 = R.id.upload_speed_tv;
                                                                                                                                                                                                                                                TextView textView19 = (TextView) d.a(view2, R.id.upload_speed_tv);
                                                                                                                                                                                                                                                if (textView19 != null) {
                                                                                                                                                                                                                                                    i10 = R.id.upload_tv;
                                                                                                                                                                                                                                                    TextView textView20 = (TextView) d.a(view2, R.id.upload_tv);
                                                                                                                                                                                                                                                    if (textView20 != null) {
                                                                                                                                                                                                                                                        return new c1((ConstraintLayout) view2, tPConstraintCardView, tPSingleLineItemView, imageView, imageView2, textView, constraintLayout, textView2, constraintLayout2, nestedScrollView, constraintLayout3, tPConstraintCardView2, textView3, textView4, textView5, imageView3, imageView4, textView6, textView7, textView8, constraintLayout4, tPConstraintCardView3, barChart, textView9, textView10, tPSingleLineItemView2, tPSingleLineItemView3, tPTwoLineItemView, constraintLayout5, materialDivider, textView11, textView12, tPTwoLineItemView2, tPTwoLineItemView3, tPConstraintCardView4, tPTwoLineItemView4, imageView5, a11, tPConstraintCardView5, tPTwoLineItemView5, imageView6, imageView7, imageButton, imageView8, tPConstraintCardView6, textView13, textView14, constraintLayout6, textView15, textView16, tPTwoLineItemView6, a13, constraintLayout7, imageView9, tPLoadingIndicator, textView17, textView18, constraintLayout8, materialDivider2, textView19, textView20);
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
    public static c1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80872a;
    }
}
