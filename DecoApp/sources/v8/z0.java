package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.iot.client.widget.ColorTemperatureView;
import com.tplink.apps.feature.smart.management.c;
import t1.c;

public final class z0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52585a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f52586b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52587c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final View f52588d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52589e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ColorTemperatureView f52590f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final View f52591g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52592h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f52593i;

    private z0(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull TextView textView, @NonNull View view2, @NonNull TextView textView2, @NonNull ColorTemperatureView colorTemperatureView, @NonNull View view3, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f52585a = constraintLayout;
        this.f52586b = view;
        this.f52587c = textView;
        this.f52588d = view2;
        this.f52589e = textView2;
        this.f52590f = colorTemperatureView;
        this.f52591g = view3;
        this.f52592h = textView3;
        this.f52593i = textView4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0031, code lost:
        r0 = com.tplink.apps.feature.smart.management.c.e.light_color_temp_warm_divide_line;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0013, code lost:
        r0 = com.tplink.apps.feature.smart.management.c.e.light_color_temp_recommended_divide_line;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static v8.z0 a(@androidx.annotation.NonNull android.view.View r11) {
        /*
            int r0 = com.tplink.apps.feature.smart.management.c.e.light_color_temp_cool_divide_line
            android.view.View r3 = t1.d.a(r11, r0)
            if (r3 == 0) goto L_0x0059
            int r0 = com.tplink.apps.feature.smart.management.c.e.light_color_temp_cool_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r4 = r1
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L_0x0059
            int r0 = com.tplink.apps.feature.smart.management.c.e.light_color_temp_recommended_divide_line
            android.view.View r5 = t1.d.a(r11, r0)
            if (r5 == 0) goto L_0x0059
            int r0 = com.tplink.apps.feature.smart.management.c.e.light_color_temp_recommended_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0059
            int r0 = com.tplink.apps.feature.smart.management.c.e.light_color_temp_view
            android.view.View r1 = t1.d.a(r11, r0)
            r7 = r1
            com.tplink.apps.feature.smart.iot.client.widget.ColorTemperatureView r7 = (com.tplink.apps.feature.smart.iot.client.widget.ColorTemperatureView) r7
            if (r7 == 0) goto L_0x0059
            int r0 = com.tplink.apps.feature.smart.management.c.e.light_color_temp_warm_divide_line
            android.view.View r8 = t1.d.a(r11, r0)
            if (r8 == 0) goto L_0x0059
            int r0 = com.tplink.apps.feature.smart.management.c.e.light_color_temp_warm_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0059
            int r0 = com.tplink.apps.feature.smart.management.c.e.light_color_temperature_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r10 = r1
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x0059
            v8.z0 r0 = new v8.z0
            r2 = r11
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        L_0x0059:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v8.z0.a(android.view.View):v8.z0");
    }

    @NonNull
    public static z0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_light_color_temperature, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52585a;
    }
}
