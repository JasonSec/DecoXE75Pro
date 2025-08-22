package com.tplink.apps.feature.smart.onboarding.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import y8.e1;

public class t0 extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<DeviceIotTssBean> f40893a;

    public static class a extends RecyclerView.a0 {
        e1 I;

        public a(@NonNull View view) {
            super(view);
            this.I = e1.a(view);
        }
    }

    public t0(List<DeviceIotTssBean> list) {
        this.f40893a = list;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        DeviceIotTssBean deviceIotTssBean = this.f40893a.get(i10);
        aVar.I.f52839b.setImageResource(z8.a.b(deviceIotTssBean));
        aVar.I.f52841d.setText(com.tplink.apps.feature.smart.onboarding.view.utils.a.h(deviceIotTssBean.getDeviceModel(), z8.a.e(deviceIotTssBean)));
        aVar.I.f52840c.setText(deviceIotTssBean.getDeviceMac());
        g.g(aVar.I.getRoot()).r(new s0(aVar));
    }

    public int getItemCount() {
        return this.f40893a.size();
    }

    @NonNull
    /* renamed from: h */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.mp_iot_item_iot_tss_result, viewGroup, false));
    }
}
