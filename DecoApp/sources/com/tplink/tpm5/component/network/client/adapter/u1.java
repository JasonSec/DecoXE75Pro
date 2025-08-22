package com.tplink.tpm5.component.network.client.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.list.e;
import com.tplink.tpm5.component.smart.space.bean.a;
import com.tplink.tpm5.component.smart.space.repository.bo.SpaceBean;
import com.tplink.tpm5.util.extensions.b;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class u1 extends RecyclerView.Adapter<e> {

    /* renamed from: a  reason: collision with root package name */
    private final List<SpaceBean> f72380a;

    /* renamed from: b  reason: collision with root package name */
    private final List<IotClientBean> f72381b;

    public u1(@NotNull List<IotClientBean> list, @NotNull List<SpaceBean> list2) {
        ArrayList arrayList = new ArrayList();
        this.f72380a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f72381b = arrayList2;
        arrayList.addAll(list2);
        arrayList2.addAll(list);
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull e eVar, int i10) {
        IotClientBean iotClientBean = this.f72381b.get(i10);
        eVar.T().setStartIcon(b.z(iotClientBean));
        eVar.T().setTitleText(iotClientBean.getName());
        eVar.T().K(false);
        eVar.T().setContentText(a.d(eVar.T().getContext(), iotClientBean.getSpace_id(), this.f72380a));
    }

    @NonNull
    /* renamed from: f */
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return e.S(viewGroup);
    }

    public int getItemCount() {
        return this.f72381b.size();
    }
}
