package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedClient;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import g8.f0;
import g8.r0;
import g8.t0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pb.b;
import sb.d;

public class r extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final List<com.tplink.apps.feature.parentalcontrols.athome.bean.b> f36005a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f36006b;

    /* renamed from: c  reason: collision with root package name */
    private String f36007c = "";

    /* renamed from: d  reason: collision with root package name */
    private sb.c f36008d;

    public static class a extends RecyclerView.a0 {
        f0 I;

        public a(@NonNull View view) {
            super(view);
            this.I = f0.a(view);
        }
    }

    public static class b extends RecyclerView.a0 {
        t0 I;

        public b(@NonNull View view) {
            super(view);
            this.I = t0.a(view);
        }
    }

    public static class c extends RecyclerView.a0 {
        r0 I;

        public c(@NonNull View view) {
            super(view);
            this.I = r0.a(view);
        }
    }

    private void g(b bVar) {
        Context context = bVar.I.f47625b.getContext();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(b.f.tpds_blank_view_label_padding);
        ((TextView) bVar.I.f47625b.findViewById(b.h.tv_label)).setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_30));
        bVar.I.f47625b.setBlankLabel(c.k.home_care_no_data);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(ProfileInsightDpiUsedClient profileInsightDpiUsedClient, View view) {
        if (this.f36008d == null) {
            this.f36008d = new sb.c();
        }
        if (!this.f36008d.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/adapter/DpiClientUsageDetailAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f36007c = profileInsightDpiUsedClient.getClientId();
            notifyDataSetChanged();
            View.OnClickListener onClickListener = this.f36006b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public int getItemCount() {
        return this.f36005a.size() + 1;
    }

    public int getItemViewType(int i10) {
        if (this.f36005a.isEmpty()) {
            return 0;
        }
        return i10 < this.f36005a.size() ? 1 : 2;
    }

    public void j(View.OnClickListener onClickListener) {
        this.f36006b = onClickListener;
    }

    public void k(String str) {
        this.f36007c = str;
        notifyDataSetChanged();
    }

    public void l(List<com.tplink.apps.feature.parentalcontrols.athome.bean.b> list, String str) {
        this.f36005a.clear();
        this.f36007c = str;
        if (list != null) {
            this.f36005a.addAll(list);
            Collections.sort(this.f36005a);
        }
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        boolean z10 = true;
        if (a0Var.o() == 1) {
            a aVar = (a) a0Var;
            com.tplink.apps.feature.parentalcontrols.athome.bean.b bVar = this.f36005a.get(i10);
            ProfileInsightDpiUsedClient e10 = bVar.e();
            aVar.I.f47256b.setTitleText(e10.getClientName());
            aVar.I.f47256b.setContentText(b7.b.b0(a0Var.f13134a.getContext(), e10.getElapsedTime()));
            aVar.I.f47256b.setContentDescription(com.tplink.apps.feature.parentalcontrols.athome.utils.d.l(e10.getClientName()) + ", " + b7.b.c0(a0Var.f13134a.getContext(), e10.getElapsedTime()));
            aVar.I.f47256b.K(false);
            aVar.I.f47256b.setSelected(this.f36007c.equals(e10.getClientId()));
            TPTwoLineItemView tPTwoLineItemView = aVar.I.f47256b;
            String c02 = bVar.c() == null ? "" : bVar.c().c0();
            if (bVar.c() == null || !bVar.c().X()) {
                z10 = false;
            }
            tPTwoLineItemView.setStartIcon(b7.a.d(c02, z10));
            aVar.f13134a.setTag(e10.getClientId());
            aVar.f13134a.setOnClickListener(new p(this, e10));
            g.g(aVar.I.f47256b).h(new q(aVar));
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        if (i10 == 1) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_parent_control_dpi_client_usage_detail, viewGroup, false));
        }
        if (i10 == 0) {
            b bVar = new b(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.layout_family_care_empty, viewGroup, false));
            g(bVar);
            return bVar;
        }
        c cVar = new c(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_text_tips, viewGroup, false));
        cVar.I.f47557b.setText(c.h.parent_control_insights_client_traffic_tips);
        return cVar;
    }
}
