package com.tplink.tpm5.component.more.camerasecurity.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.se;

public class j extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private String f61475a = "";

    /* renamed from: b  reason: collision with root package name */
    private boolean f61476b;

    static class a extends RecyclerView.a0 {
        se I;

        a(se seVar) {
            super(seVar.getRoot());
            this.I = seVar;
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        aVar.I.f85290b.getTitle().setText(this.f61475a);
        g.g(aVar.I.f85290b).t();
        ExtensionsKt.g0(aVar, !this.f61476b);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(se.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void g(boolean z10) {
        if (this.f61476b != z10) {
            this.f61476b = z10;
            notifyItemChanged(0);
        }
    }

    public int getItemCount() {
        return 1;
    }

    public void h(String str) {
        this.f61475a = str;
        notifyItemChanged(0);
    }
}
