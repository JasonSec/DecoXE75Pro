package com.tplink.tpm5.component.more.speedtest.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.util.n;
import androidx.recyclerview.widget.RecyclerView;
import gk.kh;
import java.util.ArrayList;
import java.util.List;

public class a extends RecyclerView.Adapter<C0485a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<n<Long, n<Long, Long>>> f65230a = new ArrayList();

    /* renamed from: com.tplink.tpm5.component.more.speedtest.adapter.a$a  reason: collision with other inner class name */
    static class C0485a extends RecyclerView.a0 {
        kh I;

        C0485a(kh khVar) {
            super(khVar.getRoot());
            this.I = khVar;
        }
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull C0485a aVar, int i10) {
        aVar.I.f83220b.e0(this.f65230a);
    }

    @NonNull
    /* renamed from: f */
    public C0485a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new C0485a(kh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void g(List<n<Long, n<Long, Long>>> list) {
        this.f65230a.clear();
        this.f65230a.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return 1;
    }
}
