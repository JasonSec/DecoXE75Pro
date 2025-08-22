package com.tplink.apps.feature.smart.onboarding.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.bean.IotLocationBean;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import y8.x0;

public class f extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private List<IotLocationBean> f40829a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f40830b;

    static class a extends RecyclerView.a0 {
        x0 I;

        a(x0 x0Var) {
            super(x0Var.getRoot());
            this.I = x0Var;
        }
    }

    public f(List<IotLocationBean> list) {
        this.f40829a = list;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        IotLocationBean iotLocationBean = this.f40829a.get(i10);
        aVar.f13134a.setTag(iotLocationBean);
        aVar.f13134a.setOnClickListener(this.f40830b);
        aVar.I.f53313b.setVisibility(iotLocationBean.isLocationSelected() ? 0 : 4);
        aVar.I.f53314c.setImageResource(com.tplink.apps.feature.smart.onboarding.util.a.f(iotLocationBean.getLocationInfo()));
        g.g(aVar.I.getRoot()).g().f(new a(iotLocationBean)).r(new e(aVar, iotLocationBean));
    }

    public int getItemCount() {
        List<IotLocationBean> list = this.f40829a;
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
        return new a(x0.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void i(View.OnClickListener onClickListener) {
        this.f40830b = onClickListener;
    }
}
