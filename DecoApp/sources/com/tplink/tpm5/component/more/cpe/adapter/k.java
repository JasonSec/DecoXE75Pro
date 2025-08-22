package com.tplink.tpm5.component.more.cpe.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import gk.vg;
import gk.wg;
import java.util.List;

public class k extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private List<String> f61988a;

    static class a extends RecyclerView.a0 {
        public a(wg wgVar) {
            super(wgVar.getRoot());
        }
    }

    static class b extends RecyclerView.a0 {
        vg I;

        public b(vg vgVar) {
            super(vgVar.getRoot());
            this.I = vgVar;
        }
    }

    private interface c {

        /* renamed from: a  reason: collision with root package name */
        public static final int f61989a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f61990b = 1;
    }

    public void e(List<String> list) {
        this.f61988a = list;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        List<String> list = this.f61988a;
        if (list == null || list.isEmpty()) {
            return 1;
        }
        return this.f61988a.size();
    }

    public int getItemViewType(int i10) {
        List<String> list = this.f61988a;
        return (list == null || list.isEmpty()) ? 0 : 1;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (a0Var.o() == 1) {
            b bVar = (b) a0Var;
            bVar.I.f85968c.setText(xd.a.a(this.f61988a.get(i10)));
            bVar.I.f85967b.setVisibility(i10 == 0 ? 8 : 0);
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 0 ? new a(wg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : new b(vg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }
}
