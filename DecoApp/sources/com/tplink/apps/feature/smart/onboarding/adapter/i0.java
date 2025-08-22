package com.tplink.apps.feature.smart.onboarding.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.List;

public class i0 extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f40843a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f40844b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f40845c = null;

    public i0(Context context, List<String> list) {
        this.f40844b = list;
        this.f40843a = context;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int e(java.lang.String r6) {
        /*
            r5 = this;
            int r0 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_light
            if (r6 == 0) goto L_0x0056
            int r1 = r6.hashCode()
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r1) {
                case -905948230: goto L_0x0037;
                case -889473228: goto L_0x002d;
                case 3327275: goto L_0x0023;
                case 3444110: goto L_0x0019;
                case 102970646: goto L_0x000f;
                default: goto L_0x000e;
            }
        L_0x000e:
            goto L_0x0041
        L_0x000f:
            java.lang.String r1 = "light"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x0041
            r6 = 4
            goto L_0x0042
        L_0x0019:
            java.lang.String r1 = "plug"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x0041
            r6 = r4
            goto L_0x0042
        L_0x0023:
            java.lang.String r1 = "lock"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x0041
            r6 = r3
            goto L_0x0042
        L_0x002d:
            java.lang.String r1 = "switch"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x0041
            r6 = 0
            goto L_0x0042
        L_0x0037:
            java.lang.String r1 = "sensor"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x0041
            r6 = r2
            goto L_0x0042
        L_0x0041:
            r6 = -1
        L_0x0042:
            if (r6 == 0) goto L_0x0054
            if (r6 == r4) goto L_0x0051
            if (r6 == r3) goto L_0x004e
            if (r6 == r2) goto L_0x004b
            goto L_0x0056
        L_0x004b:
            int r0 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_contact_sensor
            goto L_0x0056
        L_0x004e:
            int r0 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_lock
            goto L_0x0056
        L_0x0051:
            int r0 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_plug
            goto L_0x0056
        L_0x0054:
            int r0 = com.tplink.apps.feature.smart.iot.client.c.C0344c.mp_iot_svg_iot_smart_switch
        L_0x0056:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.adapter.i0.e(java.lang.String):int");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String f(java.lang.String r5) {
        /*
            r4 = this;
            int r0 = r5.hashCode()
            r1 = 3
            r2 = 2
            r3 = 1
            switch(r0) {
                case -905948230: goto L_0x0033;
                case -889473228: goto L_0x0029;
                case 3327275: goto L_0x001f;
                case 3444110: goto L_0x0015;
                case 102970646: goto L_0x000b;
                default: goto L_0x000a;
            }
        L_0x000a:
            goto L_0x003d
        L_0x000b:
            java.lang.String r0 = "light"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x003d
            r5 = 4
            goto L_0x003e
        L_0x0015:
            java.lang.String r0 = "plug"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x003d
            r5 = r3
            goto L_0x003e
        L_0x001f:
            java.lang.String r0 = "lock"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x003d
            r5 = r2
            goto L_0x003e
        L_0x0029:
            java.lang.String r0 = "switch"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x003d
            r5 = 0
            goto L_0x003e
        L_0x0033:
            java.lang.String r0 = "sensor"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x003d
            r5 = r1
            goto L_0x003e
        L_0x003d:
            r5 = -1
        L_0x003e:
            if (r5 == 0) goto L_0x005e
            if (r5 == r3) goto L_0x0059
            if (r5 == r2) goto L_0x0054
            if (r5 == r1) goto L_0x004f
            android.content.Context r5 = r4.f40843a
            int r0 = com.tplink.apps.feature.smart.onboarding.c.i.mp_iot_m6_automation_device_type_light
        L_0x004a:
            java.lang.String r5 = r5.getString(r0)
            return r5
        L_0x004f:
            android.content.Context r5 = r4.f40843a
            int r0 = com.tplink.apps.feature.smart.onboarding.c.i.mp_iot_iot_profile_sensors
            goto L_0x004a
        L_0x0054:
            android.content.Context r5 = r4.f40843a
            int r0 = com.tplink.apps.feature.smart.onboarding.c.i.mp_iot_m6_automation_device_type_lock
            goto L_0x004a
        L_0x0059:
            android.content.Context r5 = r4.f40843a
            int r0 = com.tplink.apps.feature.smart.onboarding.c.i.mp_iot_sub_page_iot_plug_title
            goto L_0x004a
        L_0x005e:
            android.content.Context r5 = r4.f40843a
            int r0 = com.tplink.apps.feature.smart.onboarding.c.i.mp_iot_iot_profile_switch
            goto L_0x004a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.adapter.i0.f(java.lang.String):java.lang.String");
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        String str = this.f40844b.get(i10);
        cVar.f13134a.setTag(str);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 + 1 == getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().setStartIcon(e(str));
        cVar.T().setTitleText(f(str));
        cVar.f13134a.setOnClickListener(this.f40845c);
    }

    public int getItemCount() {
        List<String> list = this.f40844b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @NonNull
    /* renamed from: h */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return c.S(viewGroup);
    }

    public void i(View.OnClickListener onClickListener) {
        this.f40845c = onClickListener;
    }
}
