package com.tplink.apps.feature.smart.onboarding.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import java.util.List;
import z8.a;
import z8.b;

public class z extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f40911a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DeviceIotTssBean> f40912b;

    /* renamed from: c  reason: collision with root package name */
    private final b f40913c;

    public z(boolean z10, List<DeviceIotTssBean> list, b bVar) {
        this.f40913c = bVar;
        this.f40911a = z10;
        this.f40912b = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        DeviceIotTssBean deviceIotTssBean = this.f40912b.get(i10);
        eVar.T().setTitleText(deviceIotTssBean.getDisplayName());
        eVar.T().setContentText(deviceIotTssBean.getDeviceMac());
        this.f40913c.a(eVar.T().getStartIcon(), a.a(deviceIotTssBean));
        boolean z10 = false;
        eVar.T().getStartIcon().setVisibility(0);
        eVar.T().setEndIcon(this.f40911a ? c.f.mp_svg_hook_circle_green : c.C0348c.mp_iot_svg_warning_fail);
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 < getItemCount()) {
            z10 = true;
        }
        T.K(z10);
    }

    @NonNull
    /* renamed from: f */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public int getItemCount() {
        return this.f40912b.size();
    }
}
