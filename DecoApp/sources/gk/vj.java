package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.github.mikephil.charting.charts.LineChart;
import com.google.android.material.tabs.TabLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f85981a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LineChart f85982b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TabLayout f85983c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85984d;

    private vj(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull LineChart lineChart, @NonNull TabLayout tabLayout, @NonNull TextView textView) {
        this.f85981a = tPConstraintCardView;
        this.f85982b = lineChart;
        this.f85983c = tabLayout;
        this.f85984d = textView;
    }

    @NonNull
    public static vj a(@NonNull View view) {
        int i10 = R.id.line_chart;
        LineChart lineChart = (LineChart) d.a(view, R.id.line_chart);
        if (lineChart != null) {
            i10 = R.id.tab_layout;
            TabLayout tabLayout = (TabLayout) d.a(view, R.id.tab_layout);
            if (tabLayout != null) {
                i10 = R.id.unit_tv;
                TextView textView = (TextView) d.a(view, R.id.unit_tv);
                if (textView != null) {
                    return new vj((TPConstraintCardView) view, lineChart, tabLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static vj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_flow_chart, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f85981a;
    }
}
