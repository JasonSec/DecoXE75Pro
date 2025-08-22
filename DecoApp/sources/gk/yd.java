package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.report.tm.view.TrafficLineChart;
import m8.q;
import t1.c;
import t1.d;

public final class yd implements c {
    @NonNull
    public final TPConstraintCardView A;
    @NonNull
    public final TextView B;
    @NonNull
    public final ViewPager2 C;
    @NonNull
    public final ViewPager2PageIndicator D;
    @NonNull
    public final TextView E;
    @NonNull
    public final TextView F;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f86675a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f86676b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86677c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86678d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final BarChart f86679e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f86680f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86681g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialDivider f86682h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TrafficLineChart f86683i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final q f86684j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f86685k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f86686l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f86687m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final RecyclerView f86688n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f86689o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f86690p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f86691q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f86692r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPBlankView f86693s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f86694t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f86695u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f86696v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPConstraintCardView f86697w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f86698x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPUnderlineButton f86699y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f86700z;

    private yd(@NonNull LinearLayout linearLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull BarChart barChart, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView3, @NonNull MaterialDivider materialDivider, @NonNull TrafficLineChart trafficLineChart, @NonNull q qVar, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView4, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull RecyclerView recyclerView, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TPBlankView tPBlankView, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TextView textView12, @NonNull TPUnderlineButton tPUnderlineButton2, @NonNull TextView textView13, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TextView textView14, @NonNull ViewPager2 viewPager2, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull TextView textView15, @NonNull TextView textView16) {
        this.f86675a = linearLayout;
        this.f86676b = tPUnderlineButton;
        this.f86677c = textView;
        this.f86678d = textView2;
        this.f86679e = barChart;
        this.f86680f = tPConstraintCardView;
        this.f86681g = textView3;
        this.f86682h = materialDivider;
        this.f86683i = trafficLineChart;
        this.f86684j = qVar;
        this.f86685k = tPConstraintCardView2;
        this.f86686l = textView4;
        this.f86687m = tPConstraintCardView3;
        this.f86688n = recyclerView;
        this.f86689o = textView5;
        this.f86690p = textView6;
        this.f86691q = textView7;
        this.f86692r = textView8;
        this.f86693s = tPBlankView;
        this.f86694t = textView9;
        this.f86695u = textView10;
        this.f86696v = textView11;
        this.f86697w = tPConstraintCardView4;
        this.f86698x = textView12;
        this.f86699y = tPUnderlineButton2;
        this.f86700z = textView13;
        this.A = tPConstraintCardView5;
        this.B = textView14;
        this.C = viewPager2;
        this.D = viewPager2PageIndicator;
        this.E = textView15;
        this.F = textView16;
    }

    @NonNull
    public static yd a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.btn_view_history;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.btn_view_history);
        if (tPUnderlineButton != null) {
            i10 = R.id.change_password_tip_content;
            TextView textView = (TextView) d.a(view2, R.id.change_password_tip_content);
            if (textView != null) {
                i10 = R.id.change_password_tip_title;
                TextView textView2 = (TextView) d.a(view2, R.id.change_password_tip_title);
                if (textView2 != null) {
                    i10 = R.id.connected_barchart;
                    BarChart barChart = (BarChart) d.a(view2, R.id.connected_barchart);
                    if (barChart != null) {
                        i10 = R.id.connected_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.connected_card);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.connected_title;
                            TextView textView3 = (TextView) d.a(view2, R.id.connected_title);
                            if (textView3 != null) {
                                i10 = R.id.divider;
                                MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.divider);
                                if (materialDivider != null) {
                                    i10 = R.id.flow_chart_view;
                                    TrafficLineChart trafficLineChart = (TrafficLineChart) d.a(view2, R.id.flow_chart_view);
                                    if (trafficLineChart != null) {
                                        i10 = R.id.network_optimization_card;
                                        View a10 = d.a(view2, R.id.network_optimization_card);
                                        if (a10 != null) {
                                            q a11 = q.a(a10);
                                            i10 = R.id.network_protection_card;
                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.network_protection_card);
                                            if (tPConstraintCardView2 != null) {
                                                i10 = R.id.network_protection_title;
                                                TextView textView4 = (TextView) d.a(view2, R.id.network_protection_title);
                                                if (textView4 != null) {
                                                    i10 = R.id.new_device_card;
                                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.new_device_card);
                                                    if (tPConstraintCardView3 != null) {
                                                        i10 = R.id.new_device_list_rv;
                                                        RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.new_device_list_rv);
                                                        if (recyclerView != null) {
                                                            i10 = R.id.new_device_tip;
                                                            TextView textView5 = (TextView) d.a(view2, R.id.new_device_tip);
                                                            if (textView5 != null) {
                                                                i10 = R.id.new_device_title;
                                                                TextView textView6 = (TextView) d.a(view2, R.id.new_device_title);
                                                                if (textView6 != null) {
                                                                    i10 = R.id.new_firmware_tip_content;
                                                                    TextView textView7 = (TextView) d.a(view2, R.id.new_firmware_tip_content);
                                                                    if (textView7 != null) {
                                                                        i10 = R.id.new_firmware_tip_title;
                                                                        TextView textView8 = (TextView) d.a(view2, R.id.new_firmware_tip_title);
                                                                        if (textView8 != null) {
                                                                            i10 = R.id.no_device_blank_view;
                                                                            TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.no_device_blank_view);
                                                                            if (tPBlankView != null) {
                                                                                i10 = R.id.password_not_strong_tip_content;
                                                                                TextView textView9 = (TextView) d.a(view2, R.id.password_not_strong_tip_content);
                                                                                if (textView9 != null) {
                                                                                    i10 = R.id.password_not_strong_tip_title;
                                                                                    TextView textView10 = (TextView) d.a(view2, R.id.password_not_strong_tip_title);
                                                                                    if (textView10 != null) {
                                                                                        i10 = R.id.protection_times_tip;
                                                                                        TextView textView11 = (TextView) d.a(view2, R.id.protection_times_tip);
                                                                                        if (textView11 != null) {
                                                                                            i10 = R.id.security_tips_card;
                                                                                            TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.security_tips_card);
                                                                                            if (tPConstraintCardView4 != null) {
                                                                                                i10 = R.id.security_tips_title;
                                                                                                TextView textView12 = (TextView) d.a(view2, R.id.security_tips_title);
                                                                                                if (textView12 != null) {
                                                                                                    i10 = R.id.show_all_device_btn;
                                                                                                    TPUnderlineButton tPUnderlineButton2 = (TPUnderlineButton) d.a(view2, R.id.show_all_device_btn);
                                                                                                    if (tPUnderlineButton2 != null) {
                                                                                                        i10 = R.id.total_traffic_tv;
                                                                                                        TextView textView13 = (TextView) d.a(view2, R.id.total_traffic_tv);
                                                                                                        if (textView13 != null) {
                                                                                                            i10 = R.id.traffic_consumption_card;
                                                                                                            TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.traffic_consumption_card);
                                                                                                            if (tPConstraintCardView5 != null) {
                                                                                                                i10 = R.id.traffic_consumption_title;
                                                                                                                TextView textView14 = (TextView) d.a(view2, R.id.traffic_consumption_title);
                                                                                                                if (textView14 != null) {
                                                                                                                    i10 = R.id.traffic_view_pager;
                                                                                                                    ViewPager2 viewPager2 = (ViewPager2) d.a(view2, R.id.traffic_view_pager);
                                                                                                                    if (viewPager2 != null) {
                                                                                                                        i10 = R.id.traffic_view_pager_indicator;
                                                                                                                        ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view2, R.id.traffic_view_pager_indicator);
                                                                                                                        if (viewPager2PageIndicator != null) {
                                                                                                                            i10 = R.id.wifi_not_secure_tip_content;
                                                                                                                            TextView textView15 = (TextView) d.a(view2, R.id.wifi_not_secure_tip_content);
                                                                                                                            if (textView15 != null) {
                                                                                                                                i10 = R.id.wifi_not_secure_tip_title;
                                                                                                                                TextView textView16 = (TextView) d.a(view2, R.id.wifi_not_secure_tip_title);
                                                                                                                                if (textView16 != null) {
                                                                                                                                    return new yd((LinearLayout) view2, tPUnderlineButton, textView, textView2, barChart, tPConstraintCardView, textView3, materialDivider, trafficLineChart, a11, tPConstraintCardView2, textView4, tPConstraintCardView3, recyclerView, textView5, textView6, textView7, textView8, tPBlankView, textView9, textView10, textView11, tPConstraintCardView4, textView12, tPUnderlineButton2, textView13, tPConstraintCardView5, textView14, viewPager2, viewPager2PageIndicator, textView15, textView16);
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
    public static yd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static yd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_tm_network, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f86675a;
    }
}
