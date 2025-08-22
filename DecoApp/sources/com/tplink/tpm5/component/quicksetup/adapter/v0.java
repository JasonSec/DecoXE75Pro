package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import java.util.List;

public class v0 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<DiscoveredDeviceAliasBean> f76440a;

    /* renamed from: b  reason: collision with root package name */
    private final View.OnClickListener f76441b;

    public v0(List<DiscoveredDeviceAliasBean> list, View.OnClickListener onClickListener) {
        this.f76440a = list;
        this.f76441b = onClickListener;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        DiscoveredDeviceAliasBean discoveredDeviceAliasBean = this.f76440a.get(i10);
        eVar.T().setTag(discoveredDeviceAliasBean);
        TPResUpdateUtils.d(eVar.T().getContext(), b.f(discoveredDeviceAliasBean), new u0(eVar));
        eVar.T().setTitleText(OnboardingDeviceModel.getDisplayDeviceModel(discoveredDeviceAliasBean.getDeviceModel()));
        eVar.T().setContentText(discoveredDeviceAliasBean.getMac());
        eVar.T().setEndIcon((int) R.drawable.mp_svg_arrow_end);
        eVar.T().setOnClickListener(this.f76441b);
        eVar.T().K(i10 + 1 < getItemCount());
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
    }

    public int getItemCount() {
        return this.f76440a.size();
    }

    @NonNull
    /* renamed from: h */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }
}
