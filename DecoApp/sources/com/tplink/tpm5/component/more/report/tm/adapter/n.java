package com.tplink.tpm5.component.more.report.tm.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.more.report.tm.repository.bo.ClientFlowBean;
import java.util.List;
import m8.h;

public class n extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<ClientFlowBean> f64495a;

    /* renamed from: b  reason: collision with root package name */
    private final int f64496b;

    static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final h I;

        public a(@NonNull View view) {
            super(view);
            this.I = h.a(view);
        }
    }

    public n(List<ClientFlowBean> list, int i10) {
        this.f64495a = list;
        this.f64496b = i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String f(a aVar, int i10, ClientFlowBean clientFlowBean) {
        return g.s(aVar.I.getRoot().getContext().getString(R.string.mp_report_ranked_number, new Object[]{Integer.valueOf((this.f64496b * 5) + i10 + 1)}), clientFlowBean.getName(), aVar.I.getRoot().getContext().getString(R.string.easy_mesh_device_mac, new Object[]{clientFlowBean.getMac().replace("-", "")}), FlowUnitUtils.a(aVar.f13134a.getContext(), Double.valueOf((double) clientFlowBean.getFlow())));
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        ClientFlowBean clientFlowBean = this.f64495a.get(i10);
        aVar.I.f48717g.setText(String.valueOf((this.f64496b * 5) + i10 + 1));
        aVar.I.f48718h.setText(clientFlowBean.getName());
        aVar.I.f48716f.setText(clientFlowBean.getMac());
        aVar.I.f48715e.setVisibility(0);
        aVar.I.f48715e.setText(FlowUnitUtils.h(aVar.f13134a.getContext(), Double.valueOf((double) clientFlowBean.getFlow())));
        g.g(aVar.I.getRoot()).r(new m(this, aVar, i10, clientFlowBean));
    }

    public int getItemCount() {
        List<ClientFlowBean> list = this.f64495a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @NonNull
    /* renamed from: h */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_family_care_insight_website, viewGroup, false));
    }
}
