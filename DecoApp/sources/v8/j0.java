package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.iot.client.widget.TpTemperatureView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;

public final class j0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52304a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f52305b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f52306c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52307d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f52308e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52309f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52310g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f52311h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f52312i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f52313j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f52314k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final View f52315l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f52316m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final FrameLayout f52317n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f52318o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ImageView f52319p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final LinearLayout f52320q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f52321r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f52322s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f52323t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f52324u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TpTemperatureView f52325v;

    private j0(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull ConstraintLayout constraintLayout2, @NonNull View view, @NonNull TextView textView6, @NonNull FrameLayout frameLayout, @NonNull ImageView imageView4, @NonNull ImageView imageView5, @NonNull LinearLayout linearLayout, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TpTemperatureView tpTemperatureView) {
        this.f52304a = constraintLayout;
        this.f52305b = tPConstraintCardView;
        this.f52306c = imageView;
        this.f52307d = textView;
        this.f52308e = imageView2;
        this.f52309f = textView2;
        this.f52310g = textView3;
        this.f52311h = imageView3;
        this.f52312i = textView4;
        this.f52313j = textView5;
        this.f52314k = constraintLayout2;
        this.f52315l = view;
        this.f52316m = textView6;
        this.f52317n = frameLayout;
        this.f52318o = imageView4;
        this.f52319p = imageView5;
        this.f52320q = linearLayout;
        this.f52321r = textView7;
        this.f52322s = textView8;
        this.f52323t = textView9;
        this.f52324u = textView10;
        this.f52325v = tpTemperatureView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0070, code lost:
        r1 = com.tplink.apps.feature.smart.management.c.e.special_sensor_device_bg;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static v8.j0 a(@androidx.annotation.NonNull android.view.View r26) {
        /*
            r0 = r26
            int r1 = com.tplink.apps.feature.smart.management.c.e.automation_card
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.card.TPConstraintCardView r5 = (com.tplink.design.card.TPConstraintCardView) r5
            if (r5 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.contact_sensor_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            if (r6 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.contact_sensor_status_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.montion_sensor_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            if (r8 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.montion_sensor_no_event_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.montion_sensor_trigger_event_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.offline_sensor_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            if (r11 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.offline_sensor_status_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.sensor_automation_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.sensor_main_ll
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            androidx.constraintlayout.widget.ConstraintLayout r14 = (androidx.constraintlayout.widget.ConstraintLayout) r14
            if (r14 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.special_sensor_device_bg
            android.view.View r15 = t1.d.a(r0, r1)
            if (r15 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.special_sensor_emergency_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.special_sensor_fl
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.FrameLayout r17 = (android.widget.FrameLayout) r17
            if (r17 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.special_sensor_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            android.widget.ImageView r18 = (android.widget.ImageView) r18
            if (r18 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.special_sensor_normal_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r19 = r2
            android.widget.ImageView r19 = (android.widget.ImageView) r19
            if (r19 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.special_sensor_status_ll
            android.view.View r2 = t1.d.a(r0, r1)
            r20 = r2
            android.widget.LinearLayout r20 = (android.widget.LinearLayout) r20
            if (r20 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.special_sensor_status_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r21 = r2
            android.widget.TextView r21 = (android.widget.TextView) r21
            if (r21 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.special_sensor_warning_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r22 = r2
            android.widget.TextView r22 = (android.widget.TextView) r22
            if (r22 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.temperature_sensor_centigrade_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r23 = r2
            android.widget.TextView r23 = (android.widget.TextView) r23
            if (r23 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.temperature_sensor_fahrenheit_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r24 = r2
            android.widget.TextView r24 = (android.widget.TextView) r24
            if (r24 == 0) goto L_0x00fa
            int r1 = com.tplink.apps.feature.smart.management.c.e.temperature_sensor_view
            android.view.View r2 = t1.d.a(r0, r1)
            r25 = r2
            com.tplink.apps.feature.smart.iot.client.widget.TpTemperatureView r25 = (com.tplink.apps.feature.smart.iot.client.widget.TpTemperatureView) r25
            if (r25 == 0) goto L_0x00fa
            v8.j0 r1 = new v8.j0
            r3 = r1
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return r1
        L_0x00fa:
            android.content.res.Resources r0 = r26.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v8.j0.a(android.view.View):v8.j0");
    }

    @NonNull
    public static j0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_detail_sensor, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52304a;
    }
}
