package com.tplink.tpm5.component.network.device.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import gk.te;

public class g0 extends RecyclerView.Adapter<a> {

    public static class a extends RecyclerView.a0 {
        public a(te teVar) {
            super(teVar.getRoot());
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(te.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public int getItemCount() {
        return 1;
    }
}
