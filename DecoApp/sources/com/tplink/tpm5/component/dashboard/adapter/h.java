package com.tplink.tpm5.component.dashboard.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.ig;

public class h extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f60701a;

    public static class a extends RecyclerView.a0 {
        public a(ig igVar) {
            super(igVar.getRoot());
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        ExtensionsKt.g0(aVar, this.f60701a);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(ig.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void g(boolean z10) {
        this.f60701a = z10;
        notifyItemChanged(0);
    }

    public int getItemCount() {
        return 1;
    }
}
