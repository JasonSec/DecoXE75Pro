package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.charts.LineChart;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView;
import com.tplink.design.divider.MaterialDivider;
import t1.c;

public final class d0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33300a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f33301b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LineChart f33302c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final View f33303d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialDivider f33304e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f33305f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final EcoModePowerSavedView f33306g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f33307h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f33308i;

    private d0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull LineChart lineChart, @NonNull View view, @NonNull MaterialDivider materialDivider, @NonNull RecyclerView recyclerView, @NonNull EcoModePowerSavedView ecoModePowerSavedView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f33300a = constraintLayout;
        this.f33301b = textView;
        this.f33302c = lineChart;
        this.f33303d = view;
        this.f33304e = materialDivider;
        this.f33305f = recyclerView;
        this.f33306g = ecoModePowerSavedView;
        this.f33307h = textView2;
        this.f33308i = textView3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0016, code lost:
        r0 = com.tplink.apps.feature.advanced.ecomode.c.e.bottom_blank;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static j7.d0 a(@androidx.annotation.NonNull android.view.View r12) {
        /*
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.auto_mode_description
            android.view.View r1 = t1.d.a(r12, r0)
            r4 = r1
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.auto_mode_line_chart
            android.view.View r1 = t1.d.a(r12, r0)
            r5 = r1
            com.github.mikephil.charting.charts.LineChart r5 = (com.github.mikephil.charting.charts.LineChart) r5
            if (r5 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.bottom_blank
            android.view.View r6 = t1.d.a(r12, r0)
            if (r6 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.divider
            android.view.View r1 = t1.d.a(r12, r0)
            r7 = r1
            com.tplink.design.divider.MaterialDivider r7 = (com.tplink.design.divider.MaterialDivider) r7
            if (r7 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_device_status_rv
            android.view.View r1 = t1.d.a(r12, r0)
            r8 = r1
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            if (r8 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.schedule_chart
            android.view.View r1 = t1.d.a(r12, r0)
            r9 = r1
            com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView r9 = (com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView) r9
            if (r9 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.status_chart_title
            android.view.View r1 = t1.d.a(r12, r0)
            r10 = r1
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x005f
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.status_title
            android.view.View r1 = t1.d.a(r12, r0)
            r11 = r1
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x005f
            j7.d0 r0 = new j7.d0
            r3 = r12
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        L_0x005f:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.d0.a(android.view.View):j7.d0");
    }

    @NonNull
    public static d0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_layout_schedule_status, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33300a;
    }
}
