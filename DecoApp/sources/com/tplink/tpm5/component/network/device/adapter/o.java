package com.tplink.tpm5.component.network.device.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceEthPortInfo;
import gk.hf;
import java.util.ArrayList;
import java.util.List;

public class o extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<DeviceEthPortInfo.EthPortInfoBean> f73253a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private p f73254b = null;

    static class a extends RecyclerView.a0 {
        hf I;

        public a(hf hfVar) {
            super(hfVar.getRoot());
            this.I = hfVar;
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        p pVar = this.f73254b;
        if (pVar == null) {
            p pVar2 = new p(aVar.f13134a.getContext(), this.f73253a);
            this.f73254b = pVar2;
            aVar.I.f82438d.setAdapter(pVar2);
            return;
        }
        pVar.i(this.f73253a);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(hf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void g(List<DeviceEthPortInfo.EthPortInfoBean> list) {
        this.f73253a.clear();
        this.f73253a.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f73253a.isEmpty() ? 0 : 1;
    }
}
