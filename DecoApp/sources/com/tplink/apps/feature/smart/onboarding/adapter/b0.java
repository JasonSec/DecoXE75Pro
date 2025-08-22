package com.tplink.apps.feature.smart.onboarding.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import z8.a;
import z8.b;

public class b0 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<DeviceIotTssBean> f40813a;

    /* renamed from: b  reason: collision with root package name */
    private final List<DeviceIotTssBean> f40814b;

    /* renamed from: c  reason: collision with root package name */
    private final b f40815c;

    /* renamed from: d  reason: collision with root package name */
    private c f40816d;

    public b0(List<DeviceIotTssBean> list, b bVar) {
        this.f40813a = list;
        this.f40814b = new ArrayList(list);
        this.f40815c = bVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(DeviceIotTssBean deviceIotTssBean, int i10, View view) {
        if (this.f40816d == null) {
            this.f40816d = new c();
        }
        if (!this.f40816d.b(d.b("com/tplink/apps/feature/smart/onboarding/adapter/IoTDeviceTssSelectAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            if (this.f40814b.contains(deviceIotTssBean)) {
                this.f40814b.remove(deviceIotTssBean);
            } else {
                this.f40814b.add(deviceIotTssBean);
            }
            notifyItemChanged(i10);
        }
    }

    public List<DeviceIotTssBean> f() {
        return this.f40814b;
    }

    public int getItemCount() {
        return this.f40813a.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        DeviceIotTssBean deviceIotTssBean = this.f40813a.get(i10);
        this.f40815c.a(eVar.T().getStartIcon(), a.a(deviceIotTssBean));
        boolean z10 = false;
        eVar.T().getStartIcon().setVisibility(0);
        eVar.T().setTitleText(com.tplink.apps.feature.smart.onboarding.view.utils.a.h(deviceIotTssBean.getDeviceModel(), EnumIotModuleType.TAPO));
        eVar.T().setContentText(deviceIotTssBean.getDeviceMac());
        eVar.T().setActionMode(2);
        eVar.T().getActionCheckbox().setClickable(false);
        eVar.T().setOnClickListener(new a0(this, deviceIotTssBean, i10));
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 < getItemCount()) {
            z10 = true;
        }
        T.K(z10);
        eVar.T().setActionChecked(this.f40814b.contains(deviceIotTssBean));
    }

    @NonNull
    /* renamed from: i */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }
}
