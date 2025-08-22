package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.charts.PieChart;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.feature.report.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f48746a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f48747b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f48748c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final BarChart f48749d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialDivider f48750e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48751f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final PieChart f48752g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f48753h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f48754i;

    private o(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull Barrier barrier, @NonNull TPBlankView tPBlankView, @NonNull BarChart barChart, @NonNull MaterialDivider materialDivider, @NonNull TextView textView, @NonNull PieChart pieChart, @NonNull RecyclerView recyclerView, @NonNull TextView textView2) {
        this.f48746a = tPConstraintCardView;
        this.f48747b = barrier;
        this.f48748c = tPBlankView;
        this.f48749d = barChart;
        this.f48750e = materialDivider;
        this.f48751f = textView;
        this.f48752g = pieChart;
        this.f48753h = recyclerView;
        this.f48754i = textView2;
    }

    @NonNull
    public static o a(@NonNull View view) {
        int i10 = c.e.barrier;
        Barrier barrier = (Barrier) d.a(view, i10);
        if (barrier != null) {
            i10 = c.e.blank_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
            if (tPBlankView != null) {
                i10 = c.e.connected_device_per_day_bar_chart;
                BarChart barChart = (BarChart) d.a(view, i10);
                if (barChart != null) {
                    i10 = c.e.divider;
                    MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
                    if (materialDivider != null) {
                        i10 = c.e.network_connected_device_title;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            i10 = c.e.pie_chart_connected_devices;
                            PieChart pieChart = (PieChart) d.a(view, i10);
                            if (pieChart != null) {
                                i10 = c.e.rv_connected_devices;
                                RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                                if (recyclerView != null) {
                                    i10 = c.e.tv_example_tag_device;
                                    TextView textView2 = (TextView) d.a(view, i10);
                                    if (textView2 != null) {
                                        return new o((TPConstraintCardView) view, barrier, tPBlankView, barChart, materialDivider, textView, pieChart, recyclerView, textView2);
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
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.layout_home_care_avira_report_connected_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f48746a;
    }
}
