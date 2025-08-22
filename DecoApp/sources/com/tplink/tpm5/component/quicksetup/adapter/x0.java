package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.design.list.d;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import java.util.List;

public class x0 extends RecyclerView.Adapter<d> {

    /* renamed from: a  reason: collision with root package name */
    private final List<TssNetworkBean> f76447a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f76448b;

    public x0(List<TssNetworkBean> list) {
        this.f76447a = list;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull d dVar, int i10) {
        TssNetworkBean tssNetworkBean = this.f76447a.get(i10);
        dVar.T().setTitleText(tssNetworkBean.getDeviceDisplayName());
        dVar.T().setContentText(tssNetworkBean.getDeviceDisplayMacAddress());
        dVar.T().getDetail().setText(tssNetworkBean.getSsid());
        TPResUpdateUtils.d(dVar.T().getContext(), b.c(tssNetworkBean), new w0(dVar));
        dVar.T().setEndIcon((int) R.drawable.mp_svg_arrow_end);
        dVar.T().setTag(tssNetworkBean.getDeviceMac());
        dVar.T().setOnClickListener(this.f76448b);
        dVar.T().K(i10 + 1 < getItemCount());
        ExtensionsKt.U(dVar, i10, getItemCount(), 0);
    }

    public int getItemCount() {
        return this.f76447a.size();
    }

    @NonNull
    /* renamed from: h */
    public d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return d.S(viewGroup);
    }

    public void i(View.OnClickListener onClickListener) {
        this.f76448b = onClickListener;
    }
}
