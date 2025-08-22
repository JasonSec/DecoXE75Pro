package com.tplink.tpm5.component.network.scaffold.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.List;

public class c extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<DeviceTssBean> f74745a;

    /* renamed from: b  reason: collision with root package name */
    private final View.OnClickListener f74746b;

    public c(List<DeviceTssBean> list, View.OnClickListener onClickListener) {
        this.f74745a = list;
        this.f74746b = onClickListener;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        DeviceTssBean deviceTssBean = this.f74745a.get(i10);
        eVar.T().setTag(deviceTssBean);
        eVar.T().setStartIcon(OnboardingDeviceModel.fromModelOrDefault(deviceTssBean.getDeviceModel()).getDeviceLargeImageResource(deviceTssBean.getDeviceColor()));
        eVar.T().setTitleText(OnboardingDeviceModel.getDisplayDeviceModel(deviceTssBean.getDeviceModel()));
        eVar.T().setContentText(deviceTssBean.getDeviceMac());
        eVar.T().setEndIcon((int) R.drawable.mp_svg_arrow_end);
        eVar.T().setOnClickListener(this.f74746b);
        eVar.T().K(i10 + 1 < getItemCount());
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
        g.g(eVar.T()).r(new b(eVar, deviceTssBean));
    }

    public int getItemCount() {
        return this.f74745a.size();
    }

    @NonNull
    /* renamed from: h */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }
}
