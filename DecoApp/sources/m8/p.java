package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.Group;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.feature.report.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class p implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f48755a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f48756b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Layer f48757c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialDivider f48758d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48759e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48760f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ProgressBar f48761g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ProgressBar f48762h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final BarChart f48763i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f48764j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f48765k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f48766l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f48767m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f48768n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f48769o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Group f48770p;

    private p(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull Barrier barrier, @NonNull Layer layer, @NonNull MaterialDivider materialDivider, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ProgressBar progressBar, @NonNull ProgressBar progressBar2, @NonNull BarChart barChart, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull Group group) {
        this.f48755a = tPConstraintCardView;
        this.f48756b = barrier;
        this.f48757c = layer;
        this.f48758d = materialDivider;
        this.f48759e = textView;
        this.f48760f = textView2;
        this.f48761g = progressBar;
        this.f48762h = progressBar2;
        this.f48763i = barChart;
        this.f48764j = textView3;
        this.f48765k = textView4;
        this.f48766l = textView5;
        this.f48767m = textView6;
        this.f48768n = textView7;
        this.f48769o = textView8;
        this.f48770p = group;
    }

    @NonNull
    public static p a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.barrier;
        Barrier barrier = (Barrier) d.a(view2, i10);
        if (barrier != null) {
            i10 = c.e.cl_protection_period;
            Layer layer = (Layer) d.a(view2, i10);
            if (layer != null) {
                i10 = c.e.divider;
                MaterialDivider materialDivider = (MaterialDivider) d.a(view2, i10);
                if (materialDivider != null) {
                    i10 = c.e.network_protection_title;
                    TextView textView = (TextView) d.a(view2, i10);
                    if (textView != null) {
                        i10 = c.e.no_threats_this_week_tip;
                        TextView textView2 = (TextView) d.a(view2, i10);
                        if (textView2 != null) {
                            i10 = c.e.progress_antivirus_time_last_period;
                            ProgressBar progressBar = (ProgressBar) d.a(view2, i10);
                            if (progressBar != null) {
                                i10 = c.e.progress_antivirus_time_this_period;
                                ProgressBar progressBar2 = (ProgressBar) d.a(view2, i10);
                                if (progressBar2 != null) {
                                    i10 = c.e.protection_bar_chart;
                                    BarChart barChart = (BarChart) d.a(view2, i10);
                                    if (barChart != null) {
                                        i10 = c.e.protection_last_period;
                                        TextView textView3 = (TextView) d.a(view2, i10);
                                        if (textView3 != null) {
                                            i10 = c.e.protection_last_period_times_tv;
                                            TextView textView4 = (TextView) d.a(view2, i10);
                                            if (textView4 != null) {
                                                i10 = c.e.protection_this_period;
                                                TextView textView5 = (TextView) d.a(view2, i10);
                                                if (textView5 != null) {
                                                    i10 = c.e.protection_this_period_times_tv;
                                                    TextView textView6 = (TextView) d.a(view2, i10);
                                                    if (textView6 != null) {
                                                        i10 = c.e.protection_times_tip;
                                                        TextView textView7 = (TextView) d.a(view2, i10);
                                                        if (textView7 != null) {
                                                            i10 = c.e.tv_example_tag_device;
                                                            TextView textView8 = (TextView) d.a(view2, i10);
                                                            if (textView8 != null) {
                                                                i10 = c.e.two_period_group;
                                                                Group group = (Group) d.a(view2, i10);
                                                                if (group != null) {
                                                                    return new p((TPConstraintCardView) view2, barrier, layer, materialDivider, textView, textView2, progressBar, progressBar2, barChart, textView3, textView4, textView5, textView6, textView7, textView8, group);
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
        View inflate = layoutInflater.inflate(c.f.layout_home_care_avira_report_network_protection, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f48755a;
    }
}
