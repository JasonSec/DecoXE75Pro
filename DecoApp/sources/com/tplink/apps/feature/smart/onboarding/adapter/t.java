package com.tplink.apps.feature.smart.onboarding.adapter;

import android.net.wifi.WifiManager;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.bean.IotDeviceScanInfoBean;
import com.tplink.design.list.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class t extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final List<IotDeviceScanInfoBean> f40891a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f40892b;

    public t(List<IotDeviceScanInfoBean> list) {
        ArrayList arrayList = new ArrayList();
        this.f40891a = arrayList;
        arrayList.addAll(list);
    }

    public static int f(int i10) {
        return i10 >= 3 ? c.f.mp_svg_network_wifi_strong : i10 == 2 ? c.f.mp_svg_network_wifi_medium : c.f.mp_svg_network_wifi_weak;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int g(IotDeviceScanInfoBean iotDeviceScanInfoBean, IotDeviceScanInfoBean iotDeviceScanInfoBean2) {
        return iotDeviceScanInfoBean2.getLevel() - iotDeviceScanInfoBean.getLevel();
    }

    private void k(List<IotDeviceScanInfoBean> list) {
        Collections.sort(list, new s());
    }

    public int getItemCount() {
        return this.f40891a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull com.tplink.design.list.c cVar, int i10) {
        IotDeviceScanInfoBean iotDeviceScanInfoBean = this.f40891a.get(i10);
        cVar.f13134a.setTag(iotDeviceScanInfoBean);
        cVar.T().setTitleText(iotDeviceScanInfoBean.getSsid());
        cVar.T().setEndIcon(f(WifiManager.calculateSignalLevel(iotDeviceScanInfoBean.getLevel(), 4)));
        cVar.f13134a.setOnClickListener(this.f40892b);
    }

    @NonNull
    /* renamed from: i */
    public com.tplink.design.list.c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return com.tplink.design.list.c.S(viewGroup);
    }

    public void j(View.OnClickListener onClickListener) {
        this.f40892b = onClickListener;
    }

    public void l(List<IotDeviceScanInfoBean> list) {
        k(list);
        this.f40891a.clear();
        this.f40891a.addAll(list);
        notifyDataSetChanged();
    }
}
