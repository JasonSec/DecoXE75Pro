package com.tplink.tpm5.component.more.camerasecurity.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.qe;

public class a extends RecyclerView.Adapter<C0476a> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f61447a = true;

    /* renamed from: com.tplink.tpm5.component.more.camerasecurity.adapter.a$a  reason: collision with other inner class name */
    static class C0476a extends RecyclerView.a0 {
        qe I;

        C0476a(qe qeVar) {
            super(qeVar.getRoot());
            this.I = qeVar;
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull C0476a aVar, int i10) {
        ExtensionsKt.g0(aVar, !this.f61447a);
    }

    @NonNull
    /* renamed from: f */
    public C0476a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new C0476a(qe.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void g(boolean z10) {
        if (this.f61447a != z10) {
            this.f61447a = z10;
            notifyItemChanged(0);
        }
    }

    public int getItemCount() {
        return 1;
    }
}
