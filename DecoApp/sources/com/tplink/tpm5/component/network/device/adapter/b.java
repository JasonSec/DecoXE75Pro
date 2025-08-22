package com.tplink.tpm5.component.network.device.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.df;

public class b extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private String f73176a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f73177b;

    static class a extends RecyclerView.a0 {
        df I;

        a(@NonNull df dfVar) {
            super(dfVar.getRoot());
            this.I = dfVar;
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        if (this.f73176a != null) {
            aVar.I.getRoot().setBlankLabel((CharSequence) this.f73176a);
        }
        ExtensionsKt.g0(aVar, !this.f73177b);
        ExtensionsKt.U(aVar, i10, getItemCount(), 0);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(df.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void g(String str) {
        this.f73176a = str;
        notifyItemChanged(0);
    }

    public int getItemCount() {
        return 1;
    }

    public void h(boolean z10) {
        if (this.f73177b != z10) {
            this.f73177b = z10;
            notifyItemChanged(0);
        }
    }
}
