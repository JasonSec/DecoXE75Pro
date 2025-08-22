package com.tplink.tpm5.component.network.scaffold.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import java.util.ArrayList;
import java.util.List;
import ld.b;

public class a extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<GenericDevice> f74741a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f74742b;

    /* renamed from: e */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        GenericDevice genericDevice = this.f74741a.get(i10);
        eVar.T().setTag(genericDevice);
        eVar.T().setStartIcon(OnboardingDeviceModel.fromModelOrDefault(genericDevice.getDeviceModel()).getCategoryImageResource(b.d(genericDevice)));
        eVar.T().setTitleText(genericDevice.getDeviceNickname());
        eVar.T().setContentText(genericDevice.getDeviceMac());
        eVar.T().setEndIcon((int) R.drawable.mp_svg_edit_highlight);
        eVar.T().getEndIcon().setTag(genericDevice);
        eVar.T().getEndIcon().setOnClickListener(this.f74742b);
        TPTwoLineItemView T = eVar.T();
        boolean z10 = true;
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
    }

    @NonNull
    /* renamed from: f */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void g(View.OnClickListener onClickListener) {
        this.f74742b = onClickListener;
    }

    public int getItemCount() {
        return this.f74741a.size();
    }

    public void h(List<GenericDevice> list) {
        this.f74741a.clear();
        if (list != null) {
            this.f74741a.addAll(list);
            notifyDataSetChanged();
        }
    }
}
