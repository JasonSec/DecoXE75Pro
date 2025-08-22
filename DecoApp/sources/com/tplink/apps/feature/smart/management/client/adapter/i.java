package com.tplink.apps.feature.smart.management.client.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.management.c;
import java.util.List;
import v8.v;

public class i extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<Integer> f40160a;

    /* renamed from: b  reason: collision with root package name */
    private final List<Integer> f40161b;

    static class a extends RecyclerView.a0 {
        v I;

        public a(@NonNull View view) {
            super(view);
            this.I = v.a(view);
        }
    }

    public i(List<Integer> list, List<Integer> list2) {
        this.f40160a = list;
        this.f40161b = list2;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        aVar.I.f52511b.setImageResource(this.f40160a.get(i10).intValue());
        aVar.I.f52512c.setText(this.f40161b.get(i10).intValue());
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.mp_iot_item_iot_placement_guide, viewGroup, false));
    }

    public int getItemCount() {
        List<Integer> list = this.f40160a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
