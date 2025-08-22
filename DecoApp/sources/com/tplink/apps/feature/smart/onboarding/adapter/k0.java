package com.tplink.apps.feature.smart.onboarding.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.apps.feature.smart.onboarding.bean.IotProfileBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import y8.g1;

public class k0 extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final List<IotProfileBean> f40852a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f40853b;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f40854a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f40854a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f40854a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f40854a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.adapter.k0.a.<clinit>():void");
        }
    }

    static class b extends RecyclerView.a0 {
        g1 I;

        public b(g1 g1Var) {
            super(g1Var.getRoot());
            this.I = g1Var;
        }
    }

    public k0(List<IotProfileBean> list) {
        this.f40852a = list;
    }

    private int f(IotProfileBean iotProfileBean) {
        if (iotProfileBean == null || iotProfileBean.getIotDeviceBean() == null || iotProfileBean.getIotDeviceBean().getCategory() == null) {
            return c.h.mp_iot_ill_iotdevice_smart_device;
        }
        int i10 = a.f40854a[iotProfileBean.getIotDeviceBean().getCategory().ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? i10 != 3 ? c.h.mp_iot_ill_iotdevice_smart_device : c.C0344c.mp_iot_svg_iot_smart_light_strip : c.C0344c.mp_iot_svg_iot_smart_light;
        }
        return ((iotProfileBean.getIotDeviceBean().getSubcategory() == null ? 0 : iotProfileBean.getIotDeviceBean().getSubcategory().intValue()) & 4) > 0 ? c.C0344c.mp_iot_svg_iot_smart_plug : c.C0344c.mp_iot_svg_iot_smart_switch;
    }

    public int getItemCount() {
        List<IotProfileBean> list = this.f40852a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        IotProfileBean iotProfileBean = this.f40852a.get(i10);
        bVar.I.f52902f.setText(iotProfileBean.getName());
        bVar.I.f52898b.setVisibility(i10 + 1 != getItemCount() ? 0 : 4);
        bVar.I.f52901e.setImageResource(f(iotProfileBean));
        bVar.f13134a.setTag(iotProfileBean);
        bVar.f13134a.setOnClickListener(this.f40853b);
        g.g(bVar.I.getRoot()).g().r(new j0(bVar));
    }

    @NonNull
    /* renamed from: i */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(g1.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void j(View.OnClickListener onClickListener) {
        this.f40853b = onClickListener;
    }
}
