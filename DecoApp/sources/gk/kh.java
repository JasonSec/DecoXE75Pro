package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.speedtest.view.FlowChart;
import t1.c;

public final class kh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FlowChart f83219a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FlowChart f83220b;

    private kh(@NonNull FlowChart flowChart, @NonNull FlowChart flowChart2) {
        this.f83219a = flowChart;
        this.f83220b = flowChart2;
    }

    @NonNull
    public static kh a(@NonNull View view) {
        if (view != null) {
            FlowChart flowChart = (FlowChart) view;
            return new kh(flowChart, flowChart);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static kh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static kh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_speed_test_flow_chart, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FlowChart getRoot() {
        return this.f83219a;
    }
}
