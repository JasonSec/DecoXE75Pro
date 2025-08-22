package com.tplink.tpm5.component.network.device.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import gk.ef;

public class h extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private String f73227a;

    /* renamed from: b  reason: collision with root package name */
    private String f73228b;

    public static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public ef I;

        public a(ef efVar) {
            super(efVar.getRoot());
            this.I = efVar;
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        if (this.f73227a == null) {
            aVar.I.f81654b.setVisibility(8);
        } else {
            aVar.I.f81654b.setVisibility(0);
            aVar.I.f81654b.setText(this.f73227a);
        }
        if (this.f73228b == null) {
            aVar.I.f81655c.setVisibility(8);
            return;
        }
        aVar.I.f81655c.setVisibility(0);
        aVar.I.f81655c.setText(this.f73228b);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(ef.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void g(String str) {
        this.f73227a = str;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return 1;
    }

    public void h(String str) {
        this.f73228b = str;
        notifyDataSetChanged();
    }
}
