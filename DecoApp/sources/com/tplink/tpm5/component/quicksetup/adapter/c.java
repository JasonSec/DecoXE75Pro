package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import java.util.List;
import ld.b;
import td.a;

public class c extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private List<GenericDevice> f76327a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f76328b;

    /* renamed from: e */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        boolean z10 = false;
        ExtensionsKt.U(eVar, i10, getItemCount(), 0);
        GenericDevice genericDevice = this.f76327a.get(i10);
        eVar.T().setTag(genericDevice);
        eVar.T().setStartIcon(OnboardingDeviceModel.fromModelOrDefault(genericDevice.getDeviceModel()).getCategoryImageResource(b.d(genericDevice)));
        eVar.T().setEndIcon((int) R.drawable.mp_svg_arrow_end);
        eVar.T().setTitleText(genericDevice.getDeviceNickname());
        eVar.T().setContentText(genericDevice.getDeviceMac());
        TPTwoLineItemView T = eVar.T();
        if (i10 + 1 < getItemCount()) {
            z10 = true;
        }
        T.K(z10);
        eVar.T().setOnClickListener(this.f76328b);
    }

    @NonNull
    /* renamed from: f */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public void g(View.OnClickListener onClickListener) {
        this.f76328b = onClickListener;
    }

    public int getItemCount() {
        List<GenericDevice> list = this.f76327a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void h(List<GenericDevice> list) {
        String str;
        if (list == null || list.isEmpty()) {
            str = "## EasyMeshController select linked device list size: 0";
        } else {
            this.f76327a = list;
            notifyDataSetChanged();
            str = "## EasyMeshController select linked device list size: " + list.size();
        }
        a.c(str);
    }
}
