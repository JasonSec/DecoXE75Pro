package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class f1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47257a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f47258b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Layer f47259c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f47260d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f47261e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f47262f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f47263g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f47264h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f47265i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final BarChart f47266j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final MaterialDivider f47267k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f47268l;

    private f1(@NonNull LinearLayout linearLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull Layer layer, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPListSectionView tPListSectionView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull BarChart barChart, @NonNull MaterialDivider materialDivider, @NonNull TextView textView2) {
        this.f47257a = linearLayout;
        this.f47258b = tPSingleLineItemView;
        this.f47259c = layer;
        this.f47260d = textView;
        this.f47261e = tPSingleLineItemView2;
        this.f47262f = tPTwoLineItemView;
        this.f47263g = tPListSectionView;
        this.f47264h = tPTwoLineItemView2;
        this.f47265i = tPTwoLineItemView3;
        this.f47266j = barChart;
        this.f47267k = materialDivider;
        this.f47268l = textView2;
    }

    @NonNull
    public static f1 a(@NonNull View view) {
        int i10 = c.d.block_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
        if (tPSingleLineItemView != null) {
            i10 = c.d.daily_average_cl;
            Layer layer = (Layer) d.a(view, i10);
            if (layer != null) {
                i10 = c.d.daily_average_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.d.limit_item;
                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
                    if (tPSingleLineItemView2 != null) {
                        i10 = c.d.online_time_item;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                        if (tPTwoLineItemView != null) {
                            i10 = c.d.section_item;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
                            if (tPListSectionView != null) {
                                i10 = c.d.traffic_usage_item;
                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
                                if (tPTwoLineItemView2 != null) {
                                    i10 = c.d.type_item;
                                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, i10);
                                    if (tPTwoLineItemView3 != null) {
                                        i10 = c.d.usage_bar_chart;
                                        BarChart barChart = (BarChart) d.a(view, i10);
                                        if (barChart != null) {
                                            i10 = c.d.usage_divider;
                                            MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
                                            if (materialDivider != null) {
                                                i10 = c.d.usage_time_tv;
                                                TextView textView2 = (TextView) d.a(view, i10);
                                                if (textView2 != null) {
                                                    return new f1((LinearLayout) view, tPSingleLineItemView, layer, textView, tPSingleLineItemView2, tPTwoLineItemView, tPListSectionView, tPTwoLineItemView2, tPTwoLineItemView3, barChart, materialDivider, textView2);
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
    public static f1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.layout_parent_control_usage_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47257a;
    }
}
