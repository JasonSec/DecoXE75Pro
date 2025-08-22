package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import java.util.List;

public class r0 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<TssDeviceBean> f76425a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f76426b;

    public r0(List<TssDeviceBean> list) {
        this.f76425a = list;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        TssDeviceBean tssDeviceBean = this.f76425a.get(i10);
        OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(tssDeviceBean.getDeviceModel());
        eVar.T().setTitleText(fromModelOrDefault.getFullModelDisplay());
        eVar.T().setContentText(tssDeviceBean.getDeviceDisplayMacAddress());
        if ("Deco".equalsIgnoreCase(tssDeviceBean.getBrandType())) {
            eVar.T().setStartIcon(fromModelOrDefault.getCategoryImageResource());
        } else {
            TPResUpdateUtils.d(eVar.T().getContext(), b.b(tssDeviceBean), new q0(eVar));
        }
        eVar.T().setEndIcon((int) R.drawable.mp_svg_arrow_end);
        eVar.T().setTag(tssDeviceBean);
        eVar.T().setOnClickListener(this.f76426b);
        eVar.T().K(i10 + 1 < getItemCount());
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
    }

    public int getItemCount() {
        List<TssDeviceBean> list = this.f76425a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @NonNull
    /* renamed from: h */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void i(View.OnClickListener onClickListener) {
        this.f76426b = onClickListener;
    }
}
