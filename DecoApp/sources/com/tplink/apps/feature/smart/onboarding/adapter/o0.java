package com.tplink.apps.feature.smart.onboarding.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.design.list.e;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import z8.a;

public class o0 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<SpaceBean> f40867a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IotClientBean> f40868b;

    public o0(@NotNull List<IotClientBean> list, @NotNull List<SpaceBean> list2) {
        ArrayList arrayList = new ArrayList();
        this.f40867a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f40868b = arrayList2;
        arrayList.addAll(list2);
        arrayList2.addAll(list);
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        IotClientBean iotClientBean = this.f40868b.get(i10);
        eVar.T().setStartIcon(a.d(iotClientBean));
        eVar.T().setTitleText(iotClientBean.getName());
        eVar.T().K(false);
        eVar.T().setContentText(com.tplink.apps.feature.smart.onboarding.util.a.d(eVar.T().getContext(), iotClientBean.getSpace_id(), this.f40867a));
    }

    @NonNull
    /* renamed from: f */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public int getItemCount() {
        return this.f40868b.size();
    }
}
