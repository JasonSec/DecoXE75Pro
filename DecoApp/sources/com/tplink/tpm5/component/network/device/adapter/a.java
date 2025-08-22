package com.tplink.tpm5.component.network.device.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.component.network.device.view.x4;
import java.util.List;
import ld.b;

public class a extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private List<GenericDevice> f73171a;

    public a(List<GenericDevice> list) {
        this.f73171a = list;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        GenericDevice genericDevice = this.f73171a.get(i10);
        if (genericDevice != null) {
            eVar.T().setTitleText(genericDevice.getDeviceNickname());
            eVar.T().setContentText(genericDevice.getDeviceMac());
            eVar.T().getStartIcon().setImageResource(x4.f(genericDevice.getDeviceModel(), b.d(genericDevice)));
        }
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 >= getItemCount() - 1) {
            z10 = false;
        }
        T.K(z10);
    }

    @NonNull
    /* renamed from: f */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        e S = e.S(viewGroup);
        S.T().setActionMode(1);
        return S;
    }

    public void g(List<GenericDevice> list) {
        this.f73171a = list;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        List<GenericDevice> list = this.f73171a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
