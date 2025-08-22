package com.tplink.tpm5.component.more.routestatic.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;
import gk.zg;
import java.util.ArrayList;
import java.util.List;

public class f extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<RouteStaticBean> f64640a = new ArrayList();

    public static class a extends RecyclerView.a0 {
        zg I;

        public a(@NonNull View view) {
            super(view);
            this.I = zg.a(view);
        }
    }

    private String f(TextView textView) {
        String str;
        String charSequence = textView.getText().toString();
        StringBuilder sb2 = new StringBuilder();
        if (charSequence.isEmpty()) {
            return "";
        }
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (i10 > 0) {
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
            if (charSequence.charAt(i10) == '.') {
                str = textView.getContext().getString(R.string.account_about_point);
            } else {
                str = String.format("%c", new Object[]{Character.valueOf(charSequence.charAt(i10))});
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g(Context context, a aVar, int i10) {
        return g.s(context.getString(R.string.route_static_network_destination_title), f(aVar.I.f86905b.getContent()), context.getString(R.string.advanced_subnet_mask), f(aVar.I.f86908e.getContent()), context.getString(R.string.m6_dashboard_deco_master_device_gateway_tag), f(aVar.I.f86906c.getContent()), context.getString(R.string.route_static_interface_title), context.getString(i10));
    }

    public int getItemCount() {
        return this.f64640a.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        RouteStaticBean routeStaticBean = this.f64640a.get(i10);
        aVar.I.f86905b.setContentText(routeStaticBean.getIp());
        aVar.I.f86908e.setContentText(routeStaticBean.getMask());
        aVar.I.f86906c.setContentText(routeStaticBean.getGateway());
        int a10 = di.a.a(routeStaticBean.getInterfaceType());
        aVar.I.f86907d.setContentText(a10);
        g.g(aVar.f13134a).r(new e(this, aVar.f13134a.getContext(), aVar, a10));
    }

    @NonNull
    /* renamed from: i */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_route_static_system_details, viewGroup, false));
    }

    public void j(List<RouteStaticBean> list) {
        this.f64640a.clear();
        this.f64640a.addAll(list);
        notifyDataSetChanged();
    }
}
