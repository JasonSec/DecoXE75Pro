package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedClient;
import com.tplink.apps.feature.parentalcontrols.athome.bean.b;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.design.util.accessibility.g;
import g8.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pb.b;

public class o extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<b> f35939a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f35940b;

    public static class a extends RecyclerView.a0 {
        e0 I;

        public a(@NonNull View view) {
            super(view);
            this.I = e0.a(view);
        }
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        b bVar = this.f35939a.get(i10);
        ProfileInsightDpiUsedClient e10 = bVar.e();
        aVar.I.f47241b.setTitleText(d.l(e10.getClientName()));
        e0 e0Var = aVar.I;
        e0Var.f47241b.setContentText(b7.b.b0(e0Var.getRoot().getContext(), e10.getElapsedTime()));
        String c02 = b7.b.c0(aVar.I.getRoot().getContext(), e10.getElapsedTime());
        aVar.I.f47241b.setContentDescription(d.l(e10.getClientName()) + ", " + c02);
        aVar.I.f47241b.K(false);
        g.g(aVar.I.f47241b).h(new n(aVar));
        if (bVar.g()) {
            aVar.I.f47241b.getTitle().setCompoundDrawablePadding(aVar.f13134a.getContext().getResources().getDimensionPixelSize(b.f.tpds_all_dp_4));
            aVar.I.f47241b.getTitle().setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.C0330c.svg_network_online, 0);
        } else {
            aVar.I.f47241b.getTitle().setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        aVar.I.f47241b.setTag(e10.getClientId());
        aVar.I.f47241b.setOnClickListener(this.f35940b);
    }

    public int getItemCount() {
        return this.f35939a.size();
    }

    @NonNull
    /* renamed from: h */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_parent_control_dpi_client_usage, viewGroup, false));
    }

    public void i(View.OnClickListener onClickListener) {
        this.f35940b = onClickListener;
    }

    public void j(List<com.tplink.apps.feature.parentalcontrols.athome.bean.b> list) {
        this.f35939a.clear();
        if (list != null) {
            this.f35939a.addAll(list);
            Collections.sort(this.f35939a);
        }
        notifyDataSetChanged();
    }
}
