package com.tplink.tpm5.component.more.usb.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbDeviceBean;
import gk.ci;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class j extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<GenericDevice, List<UsbDeviceBean>> f65633a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final List<GenericDevice> f65634b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f65635c = null;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f65636d = null;

    static class a extends RecyclerView.a0 {
        ci I;

        public a(@NonNull View view) {
            super(view);
            this.I = ci.a(view);
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        GenericDevice genericDevice = this.f65634b.get(i10);
        aVar.I.f81065b.setTitleText(genericDevice.getDeviceNickname());
        aVar.I.f81067d.setOnClickListener(this.f65635c);
        aVar.I.f81067d.setTag(genericDevice.getDeviceId());
        i iVar = new i(this.f65633a.get(genericDevice));
        iVar.k(this.f65636d);
        aVar.I.f81066c.setVisibility(0);
        aVar.I.f81066c.setAdapter(iVar);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(ci.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot());
    }

    public void g(View.OnClickListener onClickListener) {
        this.f65636d = onClickListener;
    }

    public int getItemCount() {
        return this.f65634b.size();
    }

    public void h(View.OnClickListener onClickListener) {
        this.f65635c = onClickListener;
    }

    public void i(Map<GenericDevice, List<UsbDeviceBean>> map) {
        this.f65633a.clear();
        this.f65633a.putAll(map);
        this.f65634b.clear();
        this.f65634b.addAll(map.keySet());
        Collections.sort(this.f65634b);
        notifyDataSetChanged();
    }
}
