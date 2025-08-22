package com.tplink.tpm5.component.network.qos.adpater;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.tg;

public class c0 extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f74283a = true;

    static class b extends RecyclerView.a0 {
        private b(tg tgVar) {
            super(tgVar.getRoot());
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        ExtensionsKt.g0(bVar, !this.f74283a);
    }

    @NonNull
    /* renamed from: f */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(tg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void g(boolean z10) {
        if (this.f74283a != z10) {
            this.f74283a = z10;
            notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        return 1;
    }
}
