package com.tplink.apps.feature.smart.management.space.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.management.space.bean.IotLocationBean;
import java.util.List;
import v8.u;

public class g extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private List<IotLocationBean> f40721a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f40722b;

    static class a extends RecyclerView.a0 {
        u I;

        a(u uVar) {
            super(uVar.getRoot());
            this.I = uVar;
        }
    }

    public g(List<IotLocationBean> list) {
        this.f40721a = list;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        IotLocationBean iotLocationBean = this.f40721a.get(i10);
        aVar.f13134a.setTag(iotLocationBean);
        aVar.f13134a.setOnClickListener(this.f40722b);
        aVar.I.f52503b.setVisibility(iotLocationBean.isLocationSelected() ? 0 : 4);
        aVar.I.f52504c.setImageResource(com.tplink.apps.feature.smart.management.space.bean.a.f(iotLocationBean.getLocationInfo()));
        com.tplink.design.util.accessibility.g.g(aVar.I.getRoot()).g().f(new b(iotLocationBean)).r(new f(aVar, iotLocationBean));
    }

    public int getItemCount() {
        List<IotLocationBean> list = this.f40721a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NonNull
    /* renamed from: h */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(u.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void i(View.OnClickListener onClickListener) {
        this.f40722b = onClickListener;
    }
}
